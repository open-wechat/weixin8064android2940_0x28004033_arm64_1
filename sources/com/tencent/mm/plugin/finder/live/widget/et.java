package com.tencent.mm.plugin.finder.live.widget;

import android.widget.CompoundButton;

/* loaded from: classes9.dex */
public final class et implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ ft f111719a;

    public et(ft ftVar) {
        this.f111719a = ftVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton checkbox, boolean z16) {
        kotlin.jvm.internal.o.g(checkbox, "checkbox");
        if (z16) {
            Object tag = checkbox.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.model.FinderLiveQcPollResponseOption");
            qb2.y9 y9Var = (qb2.y9) tag;
            ft ftVar = this.f111719a;
            if (kotlin.jvm.internal.o.b(ftVar.f111831f, y9Var.f335162a)) {
                return;
            }
            ftVar.f111831f = y9Var.f335162a;
            ftVar.notifyItemRangeChanged(0, ftVar.getItemCount());
            ftVar.f111487e.invoke(y9Var);
        }
    }
}
