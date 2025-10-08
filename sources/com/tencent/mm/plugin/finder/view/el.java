package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI31;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class el extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f124130d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el(Context context) {
        super(1);
        this.f124130d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Intent it = (Intent) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.setClass(this.f124130d, OccupyFinderUI31.class);
        Context context = this.f124130d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(it);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$showWxProfileDialog$1", "invoke", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$showWxProfileDialog$1", "invoke", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return oh5.f0.f319900a;
    }
}
