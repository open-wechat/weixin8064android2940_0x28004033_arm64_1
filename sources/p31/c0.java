package p31;

import com.hilive.mediasdk.LogDelegate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class c0 implements LogDelegate.ILog {
    public c0(q0 q0Var) {
    }

    @Override // com.hilive.mediasdk.LogDelegate.ILog
    public void d(String str, String str2, Object... objArr) {
    }

    @Override // com.hilive.mediasdk.LogDelegate.ILog
    public void e(String str, String str2, Object... objArr) {
        m2.e(str, str2, objArr);
    }

    @Override // com.hilive.mediasdk.LogDelegate.ILog
    public void i(String str, String str2, Object... objArr) {
        m2.j(str, str2, objArr);
    }

    @Override // com.hilive.mediasdk.LogDelegate.ILog
    public void printStackTrace(String str, Throwable th6, String str2, Object... objArr) {
        m2.n(str, th6, str2, objArr);
    }

    @Override // com.hilive.mediasdk.LogDelegate.ILog
    public void v(String str, String str2, Object... objArr) {
    }

    @Override // com.hilive.mediasdk.LogDelegate.ILog
    public void w(String str, String str2, Object... objArr) {
        m2.s(str, str2, objArr);
    }
}
