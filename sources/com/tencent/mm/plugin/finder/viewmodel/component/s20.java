package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class s20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f127721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f127722e;

    public s20(t40 t40Var, String str) {
        this.f127721d = t40Var;
        this.f127722e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initPosterEntrance$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t40 t40Var = this.f127721d;
        t40Var.getClass();
        StringBuilder sb6 = new StringBuilder("openH5CreatorCenter url:");
        String str = this.f127722e;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", sb6.toString(), null);
        t40Var.D3();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", t40Var.a(str));
        oq4.l.j(t40Var.getActivity(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initPosterEntrance$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
