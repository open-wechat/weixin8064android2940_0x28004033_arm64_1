package d05;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.ui.component.UIComponentActivity;

/* loaded from: classes9.dex */
public final class e0 implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UIComponentActivity f207355a;

    public e0(UIComponentActivity uIComponentActivity) {
        this.f207355a = uIComponentActivity;
    }

    @Override // d05.a
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        UIComponentActivity uIComponentActivity = this.f207355a;
        if (kotlin.jvm.internal.o.b(activity, uIComponentActivity)) {
            UIComponentActivity.access$onPostCreated(uIComponentActivity, bundle);
        }
    }

    @Override // d05.a
    public void onActivityPostDestroyed(Activity activity) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(activity, "activity");
        UIComponentActivity uIComponentActivity = this.f207355a;
        if (kotlin.jvm.internal.o.b(activity, uIComponentActivity)) {
            uIComponentActivity.onPostDestroyed();
        }
    }

    @Override // d05.a
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // d05.a
    public void onActivityPreDestroyed(Activity activity) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(activity, "activity");
        UIComponentActivity uIComponentActivity = this.f207355a;
        if (kotlin.jvm.internal.o.b(activity, uIComponentActivity)) {
            uIComponentActivity.onPreDestroyed();
        }
    }
}
