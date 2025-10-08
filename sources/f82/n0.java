package f82;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderAffinityUI2;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI2;
import com.tencent.mm.plugin.finder.service.l3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.fluent.ViewFluentTransparentActivity;
import com.tencent.mm.ui.o7;
import com.tencent.mm.ui.uc;
import java.util.ArrayList;
import java.util.Collections;
import pp2.b8;

/* loaded from: classes3.dex */
public final class n0 implements uc, oq4.k {
    static {
        new m0(null);
    }

    @Override // com.tencent.mm.ui.sc, oq4.i
    public boolean b(Context context, String activity, Intent intent, int i16, o7 o7Var) {
        if (context != null) {
            if (!(activity == null || activity.length() == 0) && intent != null) {
                try {
                    y00.n0 n0Var = (y00.n0) bv4.n0.c(y00.n0.class);
                    if (n0Var == null) {
                        return false;
                    }
                    kotlin.jvm.internal.o.g(activity, "activity");
                    if ((wk5.i0.l(activity, "FinderLiveVisitorWithoutAffinityUI", false) || wk5.i0.l(activity, "FinderLiveVisitorAffinityUI", false) || wk5.i0.l(activity, "FinderLiveVisitorTopStoryAffinityUI", false)) && ((j0) n0Var).q9() && !intent.getBooleanExtra("key_handle_insert", false) && !intent.getBooleanExtra("intent_key_support_performer", false) && !(context instanceof ViewFluentTransparentActivity)) {
                        m2.j("FinderLiveVisitorUIStartInterceptor", "insert start ViewFluentTransparentActivity from $" + context.getClass().getSimpleName() + '@' + context.hashCode() + " to " + activity, null);
                        intent.putExtra("key_handle_insert", true);
                        up2.e eVar = up2.g.f374700a;
                        if (eVar != null) {
                            eVar.c();
                        }
                        boolean z16 = context instanceof Activity;
                        Intent intent2 = new Intent(context, (Class<?>) ((z16 || !((l3) ((b8) bv4.n0.c(b8.class))).Ca(context)) ? OccupyFinderUI2.class : OccupyFinderAffinityUI2.class));
                        if (!z16) {
                            intent2.addFlags(268435456);
                        }
                        intent2.addFlags(536870912);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent2);
                        Collections.reverse(arrayList);
                        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveVisitorUIStartInterceptor", "intercept", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;ILcom/tencent/mm/ui/IActInterceptExtension;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        context.startActivity((Intent) arrayList.get(0));
                        ie0.a.f(context, "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveVisitorUIStartInterceptor", "intercept", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;ILcom/tencent/mm/ui/IActInterceptExtension;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    }
                    return false;
                } catch (Exception unused) {
                    m2.s("FinderLiveVisitorUIStartInterceptor", "IFinderLiveSurfaceViewService not registered in process (like appbrand, it's ok)", null);
                }
            }
        }
        return false;
    }
}
