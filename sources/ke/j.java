package ke;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.res.Resources;

/* loaded from: classes11.dex */
public final class j extends MutableContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public Resources f288635a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f288635a == null) {
            this.f288635a = new j1(super.getResources());
        }
        Resources resources = this.f288635a;
        if (resources != null) {
            return resources;
        }
        kotlin.jvm.internal.o.o("mResources");
        throw null;
    }

    @Override // android.content.MutableContextWrapper
    public void setBaseContext(Context context) {
        boolean z16 = !kotlin.jvm.internal.o.b(context, getBaseContext());
        super.setBaseContext(context);
        if (!z16 || this.f288635a == null) {
            return;
        }
        this.f288635a = new j1(super.getResources());
    }
}
