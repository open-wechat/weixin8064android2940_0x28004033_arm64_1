package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class dq implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ eq f97651d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f97652e;

    public dq(eq eqVar, kotlin.jvm.internal.h0 h0Var) {
        this.f97651d = eqVar;
        this.f97652e = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderPoiManageItemConvert$onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String str = (String) this.f97652e.f292782d;
        this.f97651d.getClass();
        if (!(str == null || str.length() == 0)) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderPoiManageItemConvert$onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
