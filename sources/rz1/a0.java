package rz1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ byte[][] f351064d;

    /* renamed from: e */
    public final /* synthetic */ d0 f351065e;

    public a0(d0 d0Var, byte[][] bArr) {
        this.f351065e = d0Var;
        this.f351064d = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            oz1.s.e().k();
            for (byte[] bArr : this.f351064d) {
                oz1.s sVarE = oz1.s.e();
                sVarE.f323248c.postToWorker(new oz1.p(sVarE, bArr));
            }
            oz1.s.e().l(new z(this));
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceCheckVideoRecordMgr", e16, "recordFrameImpl error", new Object[0]);
            b0 b0Var = this.f351065e.f351078f;
            if (b0Var != null) {
                ((r) b0Var).a();
            }
        }
    }
}
