package vm2;

import android.app.Activity;
import bv4.n0;

/* loaded from: classes2.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Activity activity, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(activity, "activity");
        String strYa = ((by1.g) ((iw1.f0) n0.c(iw1.f0.class))).ya();
        String stringExtra = activity.getIntent().getStringExtra("key_context_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21875, strYa, stringExtra, 74, Integer.valueOf(z16 ? 1 : 0), String.valueOf(System.currentTimeMillis()), "post_good_icon", z17 ? "{\"if_have_good\":1}" : "{\"if_have_good\":2}");
    }
}
