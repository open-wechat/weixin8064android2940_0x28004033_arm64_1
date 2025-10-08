package com.tencent.mm.plugin.offline.ui;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f143809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nd3.x f143810e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.h2 f143811f;

    public f0(Activity activity, nd3.x xVar, com.tencent.mm.ui.widget.dialog.h2 h2Var) {
        this.f143809d = activity;
        this.f143810e = xVar;
        this.f143811f = h2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/offline/ui/OfflineErrorHelper$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.wallet_core.ui.r1.Y(this.f143809d, this.f143810e.f310356h, true);
        com.tencent.mm.wallet_core.ui.r1.s0(3, 1);
        this.f143811f.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/offline/ui/OfflineErrorHelper$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
