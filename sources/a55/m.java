package a55;

import android.os.Handler;
import android.os.Message;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class m extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f1321a;

    public m(n nVar) {
        this.f1321a = nVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        o.g(msg, "msg");
        this.f1321a.a(false);
        super.handleMessage(msg);
    }
}
