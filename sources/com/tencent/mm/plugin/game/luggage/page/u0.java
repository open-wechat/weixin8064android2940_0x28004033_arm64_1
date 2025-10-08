package com.tencent.mm.plugin.game.luggage.page;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f131525d;

    public u0(x0 x0Var) {
        this.f131525d = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f131525d.f131534x1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/luggage/page/GameWebPage$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/luggage/page/GameWebPage$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
