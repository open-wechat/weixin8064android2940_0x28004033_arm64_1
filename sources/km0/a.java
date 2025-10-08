package km0;

import android.media.MediaFormat;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import fo.c;
import fo.d;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a */
    public final String f291466a;

    /* renamed from: b */
    public final c f291467b;

    /* renamed from: c */
    public final int f291468c;

    /* renamed from: d */
    public final int f291469d;

    /* renamed from: e */
    public final MediaFormat f291470e;

    /* renamed from: f */
    public final MediaFormat f291471f;

    /* renamed from: g */
    public final int f291472g;

    /* renamed from: h */
    public boolean f291473h;

    /* renamed from: i */
    public int f291474i;

    /* renamed from: j */
    public long f291475j;

    /* renamed from: k */
    public final boolean f291476k;

    /* renamed from: l */
    public boolean f291477l;

    public a(String filePath) throws IOException {
        int integer;
        o.g(filePath, "filePath");
        this.f291466a = filePath;
        c cVar = new c();
        this.f291467b = cVar;
        this.f291468c = -1;
        this.f291469d = -1;
        try {
            cVar.k(filePath);
            int iD = cVar.d();
            m2.j("MicroMsg.MediaExtractorWrapper", "trackCount :" + iD + " filePath :" + filePath, null);
            SparseArray sparseArray = new SparseArray();
            SparseArray sparseArray2 = new SparseArray();
            for (int i16 = 0; i16 < iD; i16++) {
                MediaFormat mediaFormatE = this.f291467b.e(i16);
                o.f(mediaFormatE, "getTrackFormat(...)");
                String string = mediaFormatE.getString("mime");
                o.d(string);
                if (n0.y(string, "video", false)) {
                    sparseArray.put(i16, mediaFormatE);
                } else if (n0.y(string, "audio", false)) {
                    sparseArray2.put(i16, mediaFormatE);
                }
            }
            m2.j("MicroMsg.MediaExtractorWrapper", "video track count:" + sparseArray.size() + ", audio track count:" + sparseArray2.size(), null);
            if (sparseArray2.size() > 0) {
                int iKeyAt = sparseArray2.keyAt(0);
                this.f291469d = iKeyAt;
                this.f291471f = (MediaFormat) sparseArray2.get(iKeyAt);
            }
            if (sparseArray.size() > 0) {
                int size = sparseArray.size();
                int i17 = Integer.MAX_VALUE;
                for (int i18 = 0; i18 < size; i18++) {
                    int iKeyAt2 = sparseArray.keyAt(i18);
                    MediaFormat mediaFormat = (MediaFormat) sparseArray.get(iKeyAt2);
                    if (mediaFormat.containsKey("frame-rate") && (integer = mediaFormat.getInteger("frame-rate")) < i17) {
                        this.f291468c = iKeyAt2;
                        this.f291470e = mediaFormat;
                        i17 = integer;
                    }
                }
                if (this.f291468c < 0) {
                    int iKeyAt3 = sparseArray.keyAt(0);
                    this.f291468c = iKeyAt3;
                    this.f291470e = (MediaFormat) sparseArray.get(iKeyAt3);
                }
            }
            m2.j("MicroMsg.MediaExtractorWrapper", "audio track index:" + this.f291469d + ", format:" + this.f291471f, null);
            m2.j("MicroMsg.MediaExtractorWrapper", "video track index: " + this.f291468c + ", format:" + this.f291470e, null);
            int i19 = this.f291468c;
            if (i19 >= 0) {
                this.f291467b.i(i19);
                this.f291473h = true;
            }
            d dVar = new d();
            dVar.setDataSource(this.f291466a);
            this.f291472g = Integer.parseInt(dVar.extractMetadata(20));
            dVar.release();
            toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaExtractorWrapper", e16, "", new Object[0]);
            this.f291476k = true;
        }
    }

    public static boolean c(a aVar, ByteBuffer byteBuffer, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        c cVar = aVar.f291467b;
        o.g(byteBuffer, "byteBuffer");
        try {
            if (aVar.f291477l) {
                m2.e("MicroMsg.MediaExtractorWrapper", "readNextSampleData already release", null);
                return false;
            }
            aVar.f291474i = cVar.f(byteBuffer, i16);
            aVar.f291475j = cVar.b();
            cVar.a();
            return cVar.c() == (aVar.f291473h ? aVar.f291468c : aVar.f291469d);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaExtractorWrapper", e16, "readNextSampleData", new Object[0]);
            return false;
        }
    }

    public final long a() {
        try {
            return this.f291475j;
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaExtractorWrapper", e16, "getSampleTime error", new Object[0]);
            return -1L;
        }
    }

    public final String b() {
        MediaFormat mediaFormat = this.f291470e;
        if (mediaFormat != null) {
            return mediaFormat.getString("mime");
        }
        return null;
    }

    public final void d() {
        this.f291467b.g();
        this.f291477l = true;
    }

    public final void e(long j16) {
        if (this.f291477l) {
            m2.e("MicroMsg.MediaExtractorWrapper", "seek error, mediaExtractor already release!", null);
        } else {
            this.f291467b.h(j16, 0);
        }
    }

    public final void f() {
        try {
            int i16 = this.f291468c;
            c cVar = this.f291467b;
            if (i16 >= 0) {
                cVar.f232252a.unselectTrack(i16);
            }
            int i17 = this.f291469d;
            if (i17 >= 0) {
                this.f291473h = false;
                cVar.i(i17);
                this.f291474i = 0;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaExtractorWrapper", e16, "selectAudio error", new Object[0]);
        }
    }

    public final void g() {
        try {
            int i16 = this.f291469d;
            c cVar = this.f291467b;
            if (i16 >= 0) {
                cVar.f232252a.unselectTrack(i16);
            }
            int i17 = this.f291468c;
            if (i17 >= 0) {
                this.f291473h = true;
                cVar.i(i17);
                this.f291474i = 0;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaExtractorWrapper", e16, "selectVideo error", new Object[0]);
        }
    }

    public String toString() {
        return "MediaExtractorWrapper(filePath='" + this.f291466a + "', mediaExtractor=" + this.f291467b + ", videoTrackIndex=" + this.f291468c + ", audioTrackIndex=" + this.f291469d + ", videoTrackFormat=" + this.f291470e + ", audioTrackForamt=" + this.f291471f + ", videoBitrate=" + this.f291472g + ", selectVideo=" + this.f291473h + ", sampleSize=" + this.f291474i + ", hasError=" + this.f291476k + ", isRelease=" + this.f291477l + ')';
    }
}
