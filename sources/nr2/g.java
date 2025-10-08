package nr2;

import android.content.Context;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.io.ByteArrayOutputStream;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final class g implements dm.m, dm.j, dm.k {

    /* renamed from: d */
    public final String f313449d;

    /* renamed from: e */
    public final String f313450e;

    /* renamed from: f */
    public String f313451f;

    /* renamed from: g */
    public final HashMap f313452g;

    /* renamed from: h */
    public String f313453h;

    public g(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f313449d = "MicroMsg.FlutterVideoPlayerMgr";
        this.f313452g = new HashMap();
        this.f313450e = context.getCacheDir() + "/flutter/FTVideo/";
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        return 0;
    }

    public final f a(String str) {
        HashMap map = this.f313452g;
        if (map.get(str) == null) {
            return new f();
        }
        Object obj = map.get(str);
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.flutter.video.FlutterCdnDownloadMgr.FTVideoTaskInfo");
        return (f) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(java.lang.String r12, int r13) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nr2.g.b(java.lang.String, int):int");
    }

    public final void c(boolean z16, String str, String str2, Long l16) throws NoSuchAlgorithmException {
        f fVarA = a(str2);
        if (z16) {
            Boolean boolValueOf = Boolean.valueOf(fVarA.f313444f);
            kotlin.jvm.internal.o.d(boolValueOf);
            if (boolValueOf.booleanValue()) {
                Boolean boolValueOf2 = Boolean.valueOf(fVarA.f313445g);
                kotlin.jvm.internal.o.d(boolValueOf2);
                if (boolValueOf2.booleanValue()) {
                    return;
                }
            }
            d(str, str2);
            return;
        }
        Boolean boolValueOf3 = Boolean.valueOf(fVarA.f313444f);
        kotlin.jvm.internal.o.d(boolValueOf3);
        if (boolValueOf3.booleanValue()) {
            return;
        }
        if ((fVarA.f313446h && (l16 == null || l16.longValue() == 0 || fVarA.f313440b >= l16.longValue())) || l16 == null) {
            return;
        }
        b(str, (int) (((l16.longValue() * 1.0d) / fVarA.f313441c) * 100));
    }

    public final void d(String str, String str2) throws NoSuchAlgorithmException {
        byte[] bytes;
        f fVar;
        boolean zTaskExist = CdnLogic.taskExist(str2);
        String str3 = this.f313449d;
        HashMap map = this.f313452g;
        if (!zTaskExist) {
            boolean z16 = map.get(str2) == null;
            f fVar2 = (f) map.get(str2);
            m2.e(str3, "testtest task not in preload, in info cache:" + z16 + ", completed:" + (fVar2 != null ? Boolean.valueOf(fVar2.f313442d) : null), null);
        }
        if (str != null) {
            bytes = str.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        String strG = rj.k.g(bytes);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f313450e);
        sb6.append('-');
        sb6.append(str != null ? str.hashCode() : 0);
        sb6.append(".mp4");
        String strO = new r6(sb6.toString()).o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        if (map.get(strG) == null) {
            fVar = new f();
        } else {
            Object obj = map.get(strG);
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.flutter.video.FlutterCdnDownloadMgr.FTVideoTaskInfo");
            fVar = (f) obj;
        }
        if (wk5.i0.o(this.f313451f, strG, false, 2, null) && fVar.f313444f && fVar.f313445g) {
            m2.j(str3, "playmode is downloading:" + strG, null);
            return;
        }
        if (!fVar.f313442d) {
            dm.n nVar = new dm.n();
            nVar.f214947d = "task_FlutterCdnDownloadMgr_2";
            nVar.field_mediaId = strG;
            nVar.D1 = str;
            nVar.A = 60;
            nVar.B = 60;
            nVar.V = 1;
            nVar.f214980y1 = 1;
            nVar.W = 3;
            nVar.field_requestVideoFormat = 0;
            nVar.field_fullpath = strO;
            nVar.Z = 8;
            nVar.T1 = this;
            String str4 = this.f313451f;
            w wVar = y.f313530d;
            if (str4 != null && !wk5.i0.o(str4, strG, false, 2, null) && CdnLogic.taskExist(this.f313451f)) {
                wVar.a().f313534c.b(this.f313451f);
                fVar.f313444f = false;
            }
            if (CdnLogic.taskExist(strG) && !fVar.f313445g) {
                wVar.a().f313534c.b(strG);
                fVar.f313444f = false;
            }
            wVar.a().f313534c.a(nVar);
            fVar.f313444f = true;
            fVar.f313445g = true;
        }
        this.f313451f = strG;
        fVar.f313443e = strO;
        kotlin.jvm.internal.o.d(strG);
        map.put(strG, fVar);
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        f fVar;
        HashMap map = this.f313452g;
        if (str == null || gVar == null) {
            m2.e(this.f313449d, "onfinish but id not found:" + str, null);
        } else {
            if (map.get(str) == null) {
                fVar = new f();
            } else {
                Object obj = map.get(str);
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.flutter.video.FlutterCdnDownloadMgr.FTVideoTaskInfo");
                fVar = (f) obj;
            }
            long j16 = gVar.field_fileLength;
            fVar.f313439a = j16;
            fVar.f313441c = j16;
            fVar.f313442d = true;
            map.put(str, fVar);
            this.f313451f = null;
        }
        f fVar2 = (f) map.get(str);
        if (fVar2 == null) {
            return;
        }
        fVar2.f313444f = false;
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
        f fVar;
        if (str != null) {
            HashMap map = this.f313452g;
            if (map.get(str) == null) {
                fVar = new f();
            } else {
                Object obj = map.get(str);
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.flutter.video.FlutterCdnDownloadMgr.FTVideoTaskInfo");
                fVar = (f) obj;
            }
            fVar.f313439a = j16;
            fVar.f313441c = j17;
            map.put(str, fVar);
            if (j16 == j17) {
                m2.j(this.f313449d, "onprogress cdntask end id:".concat(str), null);
                fVar.f313442d = true;
            }
        }
    }

    public final int g(String str, boolean z16) {
        int iB = y.f313530d.a().f313534c.b(str);
        HashMap map = this.f313452g;
        f fVar = (f) map.get(str);
        if (fVar != null) {
            fVar.f313444f = false;
        }
        if (z16 && map.containsKey(str)) {
            kotlin.jvm.internal.m0.c(map).remove(str);
        }
        if (wk5.i0.n(this.f313451f, str, true)) {
            this.f313451f = null;
        }
        return iB;
    }

    @Override // dm.m
    public void onDataAvailable(String str, long j16, long j17) {
    }

    @Override // dm.m
    public void onM3U8Ready(String mediaId, String str) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }

    @Override // dm.k
    public void y(String str, dm.g gVar) {
        if (str == null || gVar == null) {
            return;
        }
        HashMap map = this.f313452g;
        Object obj = map.get(str);
        String str2 = this.f313449d;
        if (obj == null) {
            m2.e(str2, "preload completed, but task not found, mediaId:".concat(str), null);
            return;
        }
        Object obj2 = map.get(str);
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.flutter.video.FlutterCdnDownloadMgr.FTVideoTaskInfo");
        f fVar = (f) obj2;
        fVar.f313441c = gVar.field_fileLength;
        fVar.f313440b = gVar.field_recvedBytes;
        fVar.f313446h = true;
        fVar.f313444f = false;
        map.put(str, fVar);
        m2.j(str2, "preload completed mediaId:".concat(str), null);
    }
}
