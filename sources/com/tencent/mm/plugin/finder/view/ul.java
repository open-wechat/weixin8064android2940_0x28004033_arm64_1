package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.finder.ui.FinderWxProfileJumpDetailUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class ul implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f125140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f125141e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f125142f;

    public ul(ArrayList arrayList, Bundle bundle, String str) {
        this.f125140d = arrayList;
        this.f125141e = bundle;
        this.f125142f = str;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f125140d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        so2.b bVar = (so2.b) obj;
        if (bVar.f357722d.getInteger(5) == 1 && bVar.f357722d.getInteger(0) == 5) {
            Bundle bundle = this.f125141e;
            Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("FromWxMsg", false)) : null;
            String string = bundle != null ? bundle.getString("Username") : null;
            String string2 = bundle != null ? bundle.getString("V5UserName") : null;
            if (!(string2 == null || string2.length() == 0)) {
                string = string2;
            }
            Intent intent = new Intent();
            intent.putExtra("InteractionScene", kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE) ? 2 : 1);
            intent.putExtra("InteractionRequestScene", 18);
            intent.putExtra("InteractionNickname", this.f125142f);
            intent.putExtra("InteractionUsername", string);
            intent.setClass(holder.f20431e, FinderWxProfileJumpDetailUI.class);
            Context context = holder.f20431e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfileFinderCommunication$1$5$1", "onItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;ILcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfileFinderCommunication$1$5$1", "onItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;ILcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
