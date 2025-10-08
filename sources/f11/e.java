package f11;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.m2;
import t63.l;
import v63.w;
import w63.k0;
import w63.m;
import w63.w0;

/* loaded from: classes13.dex */
public class e extends l {

    /* renamed from: b, reason: collision with root package name */
    public m f225453b;

    /* renamed from: c, reason: collision with root package name */
    public VideoTransPara f225454c;

    @Override // t63.l
    public m a() {
        m k0Var;
        m mVar;
        VideoTransPara videoTransPara = this.f225454c;
        if (videoTransPara != null) {
            int i16 = w.f379439d.f379369a;
            if (i16 == 1) {
                k0Var = new k0(videoTransPara);
            } else if (i16 != 2) {
                mVar = null;
                this.f225453b = mVar;
            } else {
                k0Var = new w0(videoTransPara);
            }
            mVar = k0Var;
            this.f225453b = mVar;
        }
        m mVar2 = this.f225453b;
        if (mVar2 instanceof k0) {
            k0 k0Var2 = (k0) mVar2;
            k0Var2.getClass();
            m2.j("MicroMsg.MMSightFFMpegRecorder", "setStopOnCameraDataThread: %s", Boolean.TRUE);
            k0Var2.f389268J = true;
        }
        return this.f225453b;
    }
}
