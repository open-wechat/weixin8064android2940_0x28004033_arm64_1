package i61;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class i1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j1 f267220d;

    public i1(j1 j1Var) {
        this.f267220d = j1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j1 j1Var = this.f267220d;
        j1Var.getClass();
        m2.j("MicroMsg.OpenVoice.OpenVoiceCapsuleBarBlinkManager", "_hide", null);
        j1Var.f267228d = false;
        cb1.w0 w0Var = j1Var.f267227c;
        if (w0Var != null) {
            w0Var.dismiss();
            j1Var.f267227c = null;
        }
        j1Var.f267225a = null;
        j1Var.f267226b = 2;
    }
}
