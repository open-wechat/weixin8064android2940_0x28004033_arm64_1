package t42;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes2.dex */
public final class i7 implements oq4.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j7 f360992a;

    public i7(j7 j7Var) {
        this.f360992a = j7Var;
    }

    @Override // oq4.j
    public final boolean a(Context context, Activity activity, Intent intent, int i16, Bundle bundle) {
        c75.s0 s0Var;
        ComponentName component;
        j7 j7Var = this.f360992a;
        j7Var.D = true;
        String className = (intent == null || (component = intent.getComponent()) == null) ? null : component.getClassName();
        if (className == null || (s0Var = j7Var.B) == null) {
            return false;
        }
        j7Var.G3(s0Var, new g7(className));
        return false;
    }
}
