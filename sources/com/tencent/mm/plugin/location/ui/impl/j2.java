package com.tencent.mm.plugin.location.ui.impl;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.x2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class j2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f136157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x1 f136158e;

    public j2(x1 x1Var, String str) {
        this.f136158e = x1Var;
        this.f136157d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/TrackMapUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        x1 x1Var = this.f136158e;
        intent.setClass(x1Var.f136058d, x2.class);
        intent.putExtra("rawUrl", this.f136157d);
        intent.putExtra("showShare", false);
        oq4.l.u(x1Var.f136058d, "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/TrackMapUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
