package hu0;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class u2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f265101d;

    /* renamed from: e */
    public final /* synthetic */ CdnLogic.VideoInfo f265102e;

    /* renamed from: f */
    public final /* synthetic */ int f265103f;

    /* renamed from: g */
    public final /* synthetic */ int f265104g;

    /* renamed from: h */
    public final /* synthetic */ w2 f265105h;

    public u2(w2 w2Var, String str, CdnLogic.VideoInfo videoInfo, int i16, int i17) {
        this.f265105h = w2Var;
        this.f265101d = str;
        this.f265102e = videoInfo;
        this.f265103f = i16;
        this.f265104g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        CdnLogic.VideoInfo videoInfo = this.f265102e;
        String str = this.f265101d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "onMoovReady mediaId[%s] info:%s", str, videoInfo);
        if (x8.K0(str)) {
            return;
        }
        bo.e.b("OnlineVideoService", new t2(this));
    }
}
