package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ll implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f124584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f124585e;

    public ll(String str, View view) {
        this.f124584d = str;
        this.f124585e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfile$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        oe2.w wVar = new oe2.w(this.f124584d, f40.V);
        Intent intent = new Intent();
        String string = wVar.f319135e;
        if (string == null) {
            string = "";
        } else if (!wk5.i0.l(string, "/0", false)) {
            oh5.g gVar = wVar.f319137g;
            String str = (String) ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(str, "<get-smallSizeUrl>(...)");
            boolean zL = wk5.i0.l(string, str, false);
            oh5.g gVar2 = wVar.f319138h;
            if (zL) {
                int length = string.length() - ((String) ((oh5.n) gVar).getValue()).length();
                int length2 = string.length();
                String str2 = (String) ((oh5.n) gVar2).getValue();
                kotlin.jvm.internal.o.f(str2, "<get-originSizeUrl>(...)");
                string = wk5.n0.X(string, length, length2, str2).toString();
            } else {
                oh5.g gVar3 = wVar.f319136f;
                String str3 = (String) ((oh5.n) gVar3).getValue();
                kotlin.jvm.internal.o.f(str3, "<get-mediumSizeUrl>(...)");
                if (wk5.i0.l(string, str3, false)) {
                    int length3 = string.length() - ((String) ((oh5.n) gVar3).getValue()).length();
                    int length4 = string.length();
                    String str4 = (String) ((oh5.n) gVar2).getValue();
                    kotlin.jvm.internal.o.f(str4, "<get-originSizeUrl>(...)");
                    string = wk5.n0.X(string, length3, length4, str4).toString();
                }
            }
        }
        intent.putStringArrayListExtra("key_url_list", new ArrayList<>(ph5.b0.c(string)));
        intent.putExtra("key_preview_avatar", true);
        View view2 = this.f124585e;
        Context context = view2.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        np2.c.c(context, intent);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context2 = view2.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        j0Var.gc(context2, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfile$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
