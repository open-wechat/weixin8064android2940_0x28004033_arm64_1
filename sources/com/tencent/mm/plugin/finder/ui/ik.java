package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public final class ik implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f121705d;

    /* renamed from: e */
    public final /* synthetic */ lk f121706e;

    public ik(c75.s0 s0Var, lk lkVar) {
        this.f121705d = s0Var;
        this.f121706e = lkVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/SettingItemConvert$onCreateViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        c75.s0 s0Var = this.f121705d;
        o32.g gVar = (o32.g) s0Var.f20435i;
        Set stringSet = com.tencent.mm.sdk.platformtools.r4.M("finder_debug_settings_fav").getStringSet("fav_1", ph5.r0.f327433d);
        kotlin.jvm.internal.o.d(stringSet);
        HashSet hashSet = new HashSet(stringSet);
        lk lkVar = this.f121706e;
        String str = (lkVar.f121795e.f121580p == 2 || hashSet.contains(gVar.f316324d)) ? "\u53d6\u6d88\u6536\u85cf" : "\u6536\u85cf";
        Context context = s0Var.f20431e;
        List listI = ph5.c0.i(str, "\u5173\u95ed");
        Integer[] numArr = new Integer[2];
        numArr[0] = Integer.valueOf((lkVar.f121795e.f121580p == 2 || hashSet.contains(gVar.f316324d)) ? -1 : 1);
        numArr[1] = 0;
        tw4.e1.c(context, "", listI, ph5.c0.i(numArr), "", new hk(hashSet, gVar, s0Var));
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/ui/SettingItemConvert$onCreateViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
