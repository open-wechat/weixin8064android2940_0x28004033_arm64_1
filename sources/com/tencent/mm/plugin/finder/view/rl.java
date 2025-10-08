package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI31;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class rl implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f124944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f124945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f124946f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f124947g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f124948h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f124949i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f124950m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f124951n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ View f124952o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ View f124953p;

    public rl(String str, int i16, int i17, int i18, String str2, int i19, int i26, di5.l lVar, View view, View view2) {
        this.f124944d = str;
        this.f124945e = i16;
        this.f124946f = i17;
        this.f124947g = i18;
        this.f124948h = str2;
        this.f124949i = i19;
        this.f124950m = i26;
        this.f124951n = lVar;
        this.f124952o = view;
        this.f124953p = view2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfile$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Bundle bundle = new Bundle();
        String username = this.f124944d;
        kotlin.jvm.internal.o.f(username, "$username");
        qx2.e.d(bundle, "Username", username);
        qx2.e.c(bundle, "isShieldHisLike", this.f124945e);
        qx2.e.c(bundle, "isShieldMyLike", this.f124946f);
        qx2.e.c(bundle, "FromScene_WXPROFILE", this.f124947g);
        String sessionId = this.f124948h;
        kotlin.jvm.internal.o.f(sessionId, "$sessionId");
        qx2.e.d(bundle, "SessionId", sessionId);
        qx2.e.c(bundle, "isNotRec", this.f124949i);
        qx2.e.c(bundle, "isBlackList", this.f124950m);
        View view2 = this.f124952o;
        di5.l lVar = this.f124951n;
        if (lVar != null) {
            if (view2 != null) {
                view2.callOnClick();
            }
            Intent intent = new Intent();
            intent.replaceExtras(bundle);
            lVar.invoke(intent);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfile$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view2 != null) {
            view2.callOnClick();
        }
        Intent intent2 = new Intent();
        intent2.replaceExtras(bundle);
        View view3 = this.f124953p;
        intent2.setClass(view3.getContext(), OccupyFinderUI31.class);
        Context context = view3.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfile$1$6", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfile$1$6", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfile$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
