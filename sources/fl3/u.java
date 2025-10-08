package fl3;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class u implements oq4.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f231488a;

    public u(String str) {
        this.f231488a = str;
    }

    @Override // oq4.j
    public final boolean a(Context context, Activity activity, Intent intent, int i16, Bundle bundle) {
        ComponentName component;
        String className;
        return (intent == null || (component = intent.getComponent()) == null || (className = component.getClassName()) == null || !wk5.n0.y(className, this.f231488a, false)) ? false : true;
    }
}
