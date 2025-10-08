package wk;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class x0 implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y0 f392702a;

    public x0(y0 y0Var) {
        this.f392702a = y0Var;
    }

    @Override // wk.a
    public void a() {
        y0 y0Var = this.f392702a;
        y0Var.f392713a.a();
        jt.w0 w0Var = y0Var.f392716d;
        if (w0Var != null) {
            w0Var.a();
        }
        try {
            y0Var.f392714b.d();
            y0Var.f392717e = -1;
        } catch (Exception e16) {
            m2.e("MicroMsg.SimpleVoiceRecorder", "setErrorListener File[" + y0Var.f392715c + "] ErrMsg[" + e16.getStackTrace() + "]", null);
        }
    }
}
