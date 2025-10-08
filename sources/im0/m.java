package im0;

import android.media.MediaCodec;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import vn.i1;
import wk5.i0;

/* loaded from: classes13.dex */
public final class m extends g {

    /* renamed from: x, reason: collision with root package name */
    public final MediaCodec.BufferInfo f270909x;

    /* renamed from: y, reason: collision with root package name */
    public final String f270910y;

    /* renamed from: z, reason: collision with root package name */
    public volatile boolean f270911z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(long j16, long j17, km0.a mediaExtractorWrapper, Surface surface, int i16, boolean z16, di5.l lVar) {
        super(j16, j17, mediaExtractorWrapper, surface, i16, z16);
        kotlin.jvm.internal.o.g(mediaExtractorWrapper, "mediaExtractorWrapper");
        this.f270909x = new MediaCodec.BufferInfo();
        this.f270910y = "MicroMsg.MediaCodecTransDecoder";
        try {
            this.f270880g = mediaExtractorWrapper.f291470e;
            String strB = mediaExtractorWrapper.b();
            if (i0.n("video/dolby-vision", strB, true) && !h63.e.f()) {
                strB = "video/hevc";
            }
            i1 i1VarC = i1.c(strB);
            this.f270879f = i1VarC;
            i1VarC.a(this.f270880g, surface, null, 0);
            i1 i1Var = this.f270879f;
            kotlin.jvm.internal.o.d(i1Var);
            i1Var.x();
            if (lVar != null) {
                lVar.invoke(this);
            }
        } catch (Exception e16) {
            m2.n(this.f270910y, e16, "create decoder error:" + e16.getMessage(), new Object[0]);
            throw new IllegalStateException("init decoder error");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
    @Override // im0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e() {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: im0.m.e():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0135, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f() {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: im0.m.f():boolean");
    }
}
