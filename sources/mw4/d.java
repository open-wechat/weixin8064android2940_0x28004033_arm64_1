package mw4;

import android.app.Activity;
import android.app.Instrumentation;
import android.app.SharedElementCallback;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.o;
import mw4.d;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f307406a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f307407b = new WeakHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final SharedElementCallback f307408c = new c();

    public final b a(Activity activity) {
        o.g(activity, "<this>");
        WeakHashMap weakHashMap = f307407b;
        b bVar = (b) weakHashMap.get(activity);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(false, false, null, null, null, false, 63, null);
        weakHashMap.put(activity, bVar2);
        return bVar2;
    }

    public final void b(Activity activity, boolean z16, a aVar) {
        String str;
        if (aVar == null) {
            aVar = new a();
        }
        if (z16) {
            str = "MM.Transition.callback." + activity.getClass().getSimpleName() + ", enter";
        } else {
            str = "MM.Transition.callback." + activity.getClass().getSimpleName() + ", exit";
        }
        o.g(str, "<set-?>");
        aVar.f307399a = str;
        if (z16) {
            activity.setEnterSharedElementCallback(aVar);
        } else {
            activity.setExitSharedElementCallback(aVar);
        }
    }

    public final void c(final Activity activity) {
        androidx.lifecycle.o lifecycle;
        final b bVarA = a(activity);
        if (bVarA.f307400a) {
            return;
        }
        bVarA.f307400a = true;
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity == null || (lifecycle = appCompatActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(new x() { // from class: com.tencent.mm.ui.anim.transition.MMTransitionHelper$tryRegisterObserver$1
            @l0(m.ON_DESTROY)
            public final void onDestroy() {
                Activity activity2 = activity;
                activity2.getClass();
                d dVar = d.f307406a;
                SharedElementCallback sharedElementCallback = d.f307408c;
                activity2.setEnterSharedElementCallback(sharedElementCallback);
                activity2.setExitSharedElementCallback(sharedElementCallback);
                StringBuilder sb6 = new StringBuilder();
                Iterator it = dVar.a(activity2).f307402c.iterator();
                while (it.hasNext()) {
                    ResultReceiver resultReceiver = (ResultReceiver) ((WeakReference) it.next()).get();
                    if (resultReceiver != null) {
                        resultReceiver.send(106, null);
                        sb6.append("c:" + resultReceiver + ' ');
                    }
                }
                if (!(sb6.length() > 0)) {
                    m2.j("MM.Transition", "onDestroy() act:" + activity2 + " coordinator is null", null);
                    return;
                }
                m2.j("MM.Transition", "onDestroy() act:" + activity2 + " coordinator is not null " + ((Object) sb6), null);
            }

            @l0(m.ON_STOP)
            public final void onStop() {
                if (!bVarA.f307401b || Build.VERSION.SDK_INT < 29) {
                    return;
                }
                Activity activity2 = activity;
                if (((AppCompatActivity) activity2).isFinishing()) {
                    return;
                }
                new Instrumentation().callActivityOnSaveInstanceState(activity2, new Bundle());
            }
        });
    }
}
