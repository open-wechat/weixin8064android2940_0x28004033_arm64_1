package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.util.ArrayList;
import wq4.hd2;

/* loaded from: classes.dex */
public final class c2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f123903d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f123904e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hd2 f123905f;

    public c2(Context context, String str, hd2 hd2Var) {
        this.f123903d = context;
        this.f123904e = str;
        this.f123905f = hd2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderAuthorCopyIDDialog$Companion$copyIDAndShowOK$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d2 d2Var = e2.f124097a;
        Context context = this.f123903d;
        d2Var.a(context, this.f123904e, "learn_more_copy_videoid", "view_clk");
        com.tencent.mm.sdk.platformtools.m2.j("FinderAuthorCopyIDDialog", "Click more info link", null);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.f123905f.getString(1)));
        intent.putExtra("vertical_scroll", false);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderAuthorCopyIDDialog$Companion$copyIDAndShowOK$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
