package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class uk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f99018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99019e;

    public uk(String str, c75.s0 s0Var) {
        this.f99018d = str;
        this.f99019e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderLiveLikeConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        String str = this.f99018d;
        intent.putExtra("Username", str);
        intent.putExtra("WxUserName", str);
        intent.putExtra("FromWxMsg", true);
        intent.putExtra("Action", 1);
        com.tencent.mm.plugin.finder.view.xl xlVar = com.tencent.mm.plugin.finder.view.xl.f125343a;
        c75.s0 s0Var = this.f99019e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xlVar.f(context, intent, 2, new tk(s0Var));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderLiveLikeConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
