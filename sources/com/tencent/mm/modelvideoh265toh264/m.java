package com.tencent.mm.modelvideoh265toh264;

import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.segment.MP4MuxerJNI;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes13.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public fo.c f67582a;

    /* renamed from: b, reason: collision with root package name */
    public l f67583b;

    /* renamed from: c, reason: collision with root package name */
    public l f67584c;

    /* renamed from: f, reason: collision with root package name */
    public String f67587f;

    /* renamed from: g, reason: collision with root package name */
    public String f67588g;

    /* renamed from: h, reason: collision with root package name */
    public String f67589h;

    /* renamed from: i, reason: collision with root package name */
    public VideoTransPara f67590i;

    /* renamed from: j, reason: collision with root package name */
    public long f67591j;

    /* renamed from: k, reason: collision with root package name */
    public long f67592k;

    /* renamed from: n, reason: collision with root package name */
    public int f67595n;

    /* renamed from: d, reason: collision with root package name */
    public final List f67585d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final List f67586e = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public int f67593l = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f67594m = -1;

    /* renamed from: o, reason: collision with root package name */
    public boolean f67596o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f67597p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f67598q = false;

    public String a() {
        if (this.f67589h == null) {
            this.f67589h = this.f67588g + "video_temp.mp4";
        }
        return this.f67589h;
    }

    public void b(String str, String str2, VideoTransPara videoTransPara) throws Throwable {
        List list;
        List list2;
        fo.d dVar;
        String strExtractMetadata;
        Objects.toString(videoTransPara);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (x8.K0(str) || x8.K0(str2) || videoTransPara == null) {
            throw new IllegalArgumentException(String.format(Locale.CHINA, "Argument's null or nil. src = %s; dst = %s; param = %s", str, str2, videoTransPara));
        }
        r6 r6Var = new r6(z7.a(str));
        z7 z7VarA = z7.a(str2);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        if (!r6Var.m() || !r6Var.h() || r6Var.z() == 0) {
            throw new IllegalArgumentException(String.format(Locale.CHINA, "Argument src video file can not be read or empty %s", str));
        }
        this.f67587f = str;
        this.f67588g = str2;
        this.f67590i = videoTransPara;
        fo.c cVar = new fo.c();
        this.f67582a = cVar;
        cVar.k(str);
        fo.c cVar2 = this.f67582a;
        int iD = cVar2.d();
        int i16 = 0;
        while (true) {
            list = this.f67585d;
            list2 = this.f67586e;
            if (i16 >= iD) {
                break;
            }
            MediaFormat mediaFormatE = cVar2.e(i16);
            if (mediaFormatE.containsKey("mime") && !x8.K0(mediaFormatE.getString("mime"))) {
                String string = mediaFormatE.getString("mime");
                m2.j("MicroMsg.VideoTranferH265toH264", "mime: %s", string);
                if (string.startsWith("audio/")) {
                    ((ArrayList) list2).add(new l(this, mediaFormatE, i16));
                } else if (string.startsWith("video/")) {
                    ((ArrayList) list).add(new l(this, mediaFormatE, i16));
                }
            }
            i16++;
        }
        m2.j("MicroMsg.VideoTranferH265toH264", "findMediaFormat mAudioSelectedTrackList.size() = %d, mVideoSelectedTrackList.size() = %d", Integer.valueOf(((ArrayList) list2).size()), Integer.valueOf(((ArrayList) list).size()));
        if (list == null || ((ArrayList) list).size() == 0) {
            throw new k("Can not find video or audio track in this video file.");
        }
        int iMax = -1;
        if (list2 != null) {
            ArrayList arrayList = (ArrayList) list2;
            if (arrayList.size() != 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    l lVar = (l) it.next();
                    if (lVar.f67580a.containsKey("max-input-size")) {
                        iMax = Math.max(lVar.f67580a.getInteger("max-input-size"), iMax);
                    }
                }
            }
        }
        if (list != null) {
            ArrayList arrayList2 = (ArrayList) list;
            if (arrayList2.size() != 0) {
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    l lVar2 = (l) it5.next();
                    if (lVar2.f67580a.containsKey("max-input-size")) {
                        iMax = Math.max(lVar2.f67580a.getInteger("max-input-size"), iMax);
                    }
                }
            }
        }
        this.f67593l = iMax;
        try {
            dVar = new fo.d();
        } catch (Throwable th6) {
            th = th6;
            dVar = null;
        }
        try {
            dVar.setDataSource(str);
            if (eo.h.c(17)) {
                strExtractMetadata = dVar.extractMetadata(24);
            } else {
                strExtractMetadata = SightVideoJNI.getMp4RotateVFS(str) + "";
            }
            dVar.extractMetadata(19);
            dVar.extractMetadata(18);
            int iO = x8.O(strExtractMetadata, 0);
            try {
                dVar.release();
            } catch (IOException unused) {
            }
            this.f67594m = iO;
            this.f67596o = true;
            m2.e("MicroMsg.VideoTranferH265toH264", "init cost time %dms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        } catch (Throwable th7) {
            th = th7;
            if (dVar != null) {
                try {
                    dVar.release();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    public final boolean c(fo.c cVar, int i16, int i17) {
        l lVar = this.f67584c;
        if (lVar == null) {
            return false;
        }
        cVar.i(lVar.f67581b);
        cVar.h(this.f67591j * 1000, 0);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
        try {
            this.f67584c.f67580a.getInteger("channel-count");
        } catch (Exception unused) {
            m2.e("MicroMsg.VideoTranferH265toH264", "get channel count error: %s", 1);
        }
        m2.j("MicroMsg.VideoTranferH265toH264", "audio channel count", null);
        while (true) {
            byteBufferAllocateDirect.clear();
            int iF = cVar.f(byteBufferAllocateDirect, 0);
            if (iF > 0) {
                if (cVar.b() >= this.f67592k * 1000) {
                    break;
                }
                if (cVar.c() != this.f67584c.f67581b) {
                    m2.e("MicroMsg.VideoTranferH265toH264", "track index not match! break", null);
                    break;
                }
                byteBufferAllocateDirect.position(0);
                MP4MuxerJNI.writeAACDataLock(i17, byteBufferAllocateDirect, iF);
                cVar.a();
            } else {
                m2.j("MicroMsg.VideoTranferH265toH264", "VideoClipperAPI18.muxAudio size = %d. Saw eos.", Integer.valueOf(iF));
                break;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0138 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int d(long r12, long r14) throws com.tencent.mm.modelvideoh265toh264.k {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelvideoh265toh264.m.d(long, long):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x011f A[Catch: all -> 0x01b4, Exception -> 0x01b6, TryCatch #5 {Exception -> 0x01b6, blocks: (B:3:0x001f, B:7:0x0028, B:10:0x0053, B:12:0x0069, B:13:0x008a, B:22:0x00de, B:24:0x011f, B:26:0x0154, B:28:0x015c, B:29:0x0169, B:31:0x016d, B:33:0x0182, B:32:0x0179, B:25:0x0141, B:21:0x00d1), top: B:53:0x001f, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0141 A[Catch: all -> 0x01b4, Exception -> 0x01b6, TryCatch #5 {Exception -> 0x01b6, blocks: (B:3:0x001f, B:7:0x0028, B:10:0x0053, B:12:0x0069, B:13:0x008a, B:22:0x00de, B:24:0x011f, B:26:0x0154, B:28:0x015c, B:29:0x0169, B:31:0x016d, B:33:0x0182, B:32:0x0179, B:25:0x0141, B:21:0x00d1), top: B:53:0x001f, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x015c A[Catch: all -> 0x01b4, Exception -> 0x01b6, TryCatch #5 {Exception -> 0x01b6, blocks: (B:3:0x001f, B:7:0x0028, B:10:0x0053, B:12:0x0069, B:13:0x008a, B:22:0x00de, B:24:0x011f, B:26:0x0154, B:28:0x015c, B:29:0x0169, B:31:0x016d, B:33:0x0182, B:32:0x0179, B:25:0x0141, B:21:0x00d1), top: B:53:0x001f, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x016d A[Catch: all -> 0x01b4, Exception -> 0x01b6, TryCatch #5 {Exception -> 0x01b6, blocks: (B:3:0x001f, B:7:0x0028, B:10:0x0053, B:12:0x0069, B:13:0x008a, B:22:0x00de, B:24:0x011f, B:26:0x0154, B:28:0x015c, B:29:0x0169, B:31:0x016d, B:33:0x0182, B:32:0x0179, B:25:0x0141, B:21:0x00d1), top: B:53:0x001f, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0179 A[Catch: all -> 0x01b4, Exception -> 0x01b6, TryCatch #5 {Exception -> 0x01b6, blocks: (B:3:0x001f, B:7:0x0028, B:10:0x0053, B:12:0x0069, B:13:0x008a, B:22:0x00de, B:24:0x011f, B:26:0x0154, B:28:0x015c, B:29:0x0169, B:31:0x016d, B:33:0x0182, B:32:0x0179, B:25:0x0141, B:21:0x00d1), top: B:53:0x001f, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(com.tencent.mm.modelvideoh265toh264.r r25, fo.c r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelvideoh265toh264.m.e(com.tencent.mm.modelvideoh265toh264.r, fo.c, int, int):void");
    }
}
