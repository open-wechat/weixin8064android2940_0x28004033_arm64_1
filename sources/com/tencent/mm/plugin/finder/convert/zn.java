package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class zn implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Cdo f99414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f99415e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99416f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gl.dd f99417g;

    public zn(Cdo cdo, View view, c75.s0 s0Var, gl.dd ddVar) {
        this.f99414d = cdo;
        this.f99415e = view;
        this.f99416f = s0Var;
        this.f99417g = ddVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderMsgConvert$refreshFollowBtnLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View followBtnLayout = this.f99415e;
        kotlin.jvm.internal.o.f(followBtnLayout, "$followBtnLayout");
        Cdo.p(this.f99414d, followBtnLayout, this.f99416f, this.f99417g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderMsgConvert$refreshFollowBtnLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
