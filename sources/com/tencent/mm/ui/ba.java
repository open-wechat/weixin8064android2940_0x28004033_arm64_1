package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class ba implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wa f185620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y9 f185621e;

    public ba(y9 y9Var, wa waVar) {
        this.f185621e = y9Var;
        this.f185620d = waVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        boolean zOnLongClick;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MMActivityController$12", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (this.f185621e.f199239i) {
            View.OnLongClickListener onLongClickListener = this.f185620d.f197822o;
            zOnLongClick = onLongClickListener != null ? onLongClickListener.onLongClick(view) : false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMActivityController", "callMenuCallback screen not enable.", null);
            zOnLongClick = true;
        }
        ie0.a.i(zOnLongClick, this, "com/tencent/mm/ui/MMActivityController$12", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zOnLongClick;
    }
}
