package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import wq4.a81;

/* loaded from: classes.dex */
public final class r7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a81 f98731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98732e;

    public r7(a81 a81Var, c75.s0 s0Var) {
        this.f98731d = a81Var;
        this.f98732e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFriendLikeConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        a81 a81Var = this.f98731d;
        intent.putExtra("Username", a81Var.getString(5));
        intent.putExtra("WxUserName", a81Var.getString(5));
        intent.putExtra("FromWxMsg", true);
        intent.putExtra("Action", 1);
        com.tencent.mm.plugin.finder.view.xl xlVar = com.tencent.mm.plugin.finder.view.xl.f125343a;
        c75.s0 s0Var = this.f98732e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xlVar.f(context, intent, 2, new q7(s0Var));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFriendLikeConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
