package dw0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class e1 implements wk.a {

    /* renamed from: a */
    public final /* synthetic */ f1 f216604a;

    public e1(f1 f1Var) {
        this.f216604a = f1Var;
    }

    @Override // wk.a
    public void a() {
        f1 f1Var = this.f216604a;
        com.tencent.mm.modelbase.e1 e1Var = f1Var.f216609c;
        if (e1Var != null) {
            e1Var.a();
        }
        try {
            f1Var.f216607a.d();
            f1Var.f216610d = -1;
        } catch (Exception e16) {
            m2.e("VoiceRecorder", "setErrorListener File[" + f1Var.f216608b + "] ErrMsg[" + e16.getStackTrace() + "]", null);
        }
    }
}
