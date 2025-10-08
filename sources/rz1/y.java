package rz1;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f351138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VideoTransPara f351139e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[][] f351140f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d0 f351141g;

    public y(d0 d0Var, int i16, VideoTransPara videoTransPara, byte[][] bArr) {
        this.f351141g = d0Var;
        this.f351138d = i16;
        this.f351139e = videoTransPara;
        this.f351140f = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        oz1.s sVarE = oz1.s.e();
        sVarE.f323248c.postToWorker(new oz1.i(sVarE, this.f351138d));
        oz1.s sVarE2 = oz1.s.e();
        sVarE2.f323248c.postToWorker(new oz1.j(sVarE2, this.f351139e.f66755f));
        d0 d0Var = this.f351141g;
        d0Var.getClass();
        u uVar = u.B;
        a0 a0Var = new a0(d0Var, this.f351140f);
        q3 q3Var = uVar.f351124t;
        if (q3Var != null) {
            q3Var.post(a0Var);
        }
    }
}
