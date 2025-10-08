package com.tencent.mm.plugin.game.luggage;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;
import nt0.w1;

/* loaded from: classes.dex */
public class y implements i90.t0 {

    /* renamed from: a */
    public final /* synthetic */ Context f131606a;

    /* renamed from: b */
    public final /* synthetic */ Intent f131607b;

    public y(a0 a0Var, Context context, Intent intent) {
        this.f131606a = context;
        this.f131607b = intent;
    }

    @Override // i90.t0
    public void a() {
    }

    @Override // i90.t0
    public void onSuccess() {
        rg0.j1.u().d().w(147457, Long.valueOf(w1.k() & (-8388609)));
        Context context = this.f131606a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f131607b);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/game/luggage/LuggageGameInterceptor$1", "onSuccess", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/game/luggage/LuggageGameInterceptor$1", "onSuccess", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
