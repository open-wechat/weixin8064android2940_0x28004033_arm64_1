package rx1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f350590a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Looper looper) {
        super(looper);
        this.f350590a = cVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        c cVar;
        e eVar;
        o.g(msg, "msg");
        super.handleMessage(msg);
        if (msg.what != 100 || (eVar = (cVar = this.f350590a).f350591a) == null) {
            return;
        }
        WeakReference weakReference = cVar.f350594d;
        eVar.b(weakReference != null ? (View) weakReference.get() : null, msg.arg1, msg.arg2);
    }
}
