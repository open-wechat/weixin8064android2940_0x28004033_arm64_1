package com.tencent.mm.minigame;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.shadow.core.common.IWVAComponentDelegateV2;
import java.util.ArrayList;
import java.util.Collections;
import s65.a1;

/* loaded from: classes8.dex */
public final class b0 implements IWVAComponentDelegateV2, jd.y {

    /* renamed from: a, reason: collision with root package name */
    public static final b0 f64982a = new b0();

    /* renamed from: b, reason: collision with root package name */
    public static volatile k6 f64983b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile Intent f64984c;

    public static final void a(b0 b0Var, Context context, Intent intent, boolean z16) {
        l31.t tVarB = b0Var.b();
        if (tVarB == null) {
            return;
        }
        a1.f(new y(b0Var));
        r.f65076i = true;
        tVarB.W(z16);
        j45.t.e(intent, true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/minigame/WVAActivityDelegate", "startActivityImpl", "(Landroid/content/Context;Landroid/content/Intent;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/minigame/WVAActivityDelegate", "startActivityImpl", "(Landroid/content/Context;Landroid/content/Intent;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final l31.t b() {
        k6 k6Var = f64983b;
        if (k6Var == null || k6Var.q0() || k6Var.R) {
            m2.s("WVA.WVAActivityDelegate", "getRenderer but runtime is finishing", null);
            return null;
        }
        h7 h7VarG2 = k6Var.g2();
        kotlin.jvm.internal.o.e(h7VarG2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.game.page.WAGamePageView");
        return (l31.t) ((l31.o) h7VarG2).Y0();
    }

    @Override // com.tencent.shadow.core.common.IWVAComponentDelegateV2
    public void moveToForeground() {
        l31.t tVarB = b();
        if (tVarB != null) {
            tVarB.W(false);
        }
    }

    @Override // com.tencent.shadow.core.common.IWVAComponentDelegateV2
    public void startActivity(Intent intent, boolean z16) {
        kotlin.jvm.internal.o.g(intent, "intent");
        m2.j("WVA.WVAActivityDelegate", "WVA.startActivity() called with: intent = [" + intent + "], runInBackground=[" + z16 + ']', null);
        a1.f(new a0(intent, z16));
    }

    @Override // com.tencent.shadow.core.common.IWVAComponentDelegateV2
    public boolean supportRunInBackground() {
        return true;
    }
}
