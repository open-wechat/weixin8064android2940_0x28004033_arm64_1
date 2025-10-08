package dz0;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class a6 implements oq4.j {

    /* renamed from: a, reason: collision with root package name */
    public static final a6 f217059a = new a6();

    @Override // oq4.j
    public final boolean a(Context context, Activity activity, Intent intent, int i16, Bundle bundle) throws JSONException {
        ComponentName component;
        String className;
        Bundle extras;
        if ((intent == null || (extras = intent.getExtras()) == null || !extras.containsKey("key_context_id")) ? false : true) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[onStartActivity] has set contextId, context=" + context.getClass().getName() + " intent=" + intent, null);
        } else {
            if ((intent == null || (component = intent.getComponent()) == null || (className = component.getClassName()) == null || !wk5.n0.y(className, "Finder", true)) ? false : true) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[onStartActivity] auto initIntentParams. context=" + context.getClass().getName() + " intent=" + intent, null);
                fz fzVar = jz.f126821y1;
                kotlin.jvm.internal.o.d(intent);
                fz.e(fzVar, context, intent, 0L, null, 0, 0, false, 0, 252, null);
            }
        }
        return false;
    }
}
