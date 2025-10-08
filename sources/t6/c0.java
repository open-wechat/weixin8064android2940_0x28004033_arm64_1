package t6;

import android.os.Looper;
import android.view.View;
import coil.memory.ViewTargetRequestDelegate;
import java.util.UUID;
import kotlinx.coroutines.q2;

/* loaded from: classes12.dex */
public final class c0 implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public ViewTargetRequestDelegate f361680d;

    /* renamed from: e */
    public volatile UUID f361681e;

    /* renamed from: f */
    public boolean f361682f;

    /* renamed from: g */
    public boolean f361683g = true;

    /* renamed from: h */
    public final t0.n f361684h = new t0.n();

    public final UUID a(q2 job) {
        kotlin.jvm.internal.o.g(job, "job");
        UUID uuidRandomUUID = this.f361681e;
        if (uuidRandomUUID == null || !this.f361682f || !kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
            uuidRandomUUID = UUID.randomUUID();
            kotlin.jvm.internal.o.f(uuidRandomUUID, "randomUUID()");
        }
        this.f361681e = uuidRandomUUID;
        return uuidRandomUUID;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        if (this.f361683g) {
            this.f361683g = false;
            return;
        }
        ViewTargetRequestDelegate viewTargetRequestDelegate = this.f361680d;
        if (viewTargetRequestDelegate == null) {
            return;
        }
        this.f361682f = true;
        ((k6.p) viewTargetRequestDelegate.f25609d).b(viewTargetRequestDelegate.f25610e);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        this.f361683g = false;
        ViewTargetRequestDelegate viewTargetRequestDelegate = this.f361680d;
        if (viewTargetRequestDelegate == null) {
            return;
        }
        viewTargetRequestDelegate.b();
    }
}
