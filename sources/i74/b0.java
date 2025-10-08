package i74;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes9.dex */
public final class b0 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f268079a;

    public b0(c0 c0Var) {
        this.f268079a = c0Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f268079a.a(true);
        super.handleMessage(msg);
    }
}
