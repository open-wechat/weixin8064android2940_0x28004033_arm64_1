package com.tencent.mm.plugin.finder.live.widget;

import android.widget.CompoundButton;
import java.util.HashSet;

/* loaded from: classes9.dex */
public final class at implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ bt f111276a;

    public at(bt btVar) {
        this.f111276a = btVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton checkbox, boolean z16) {
        kotlin.jvm.internal.o.g(checkbox, "checkbox");
        Object tag = checkbox.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.model.FinderLiveQcPollResponseOption");
        qb2.y9 y9Var = (qb2.y9) tag;
        bt btVar = this.f111276a;
        String str = y9Var.f335162a;
        if (!z16) {
            ((HashSet) btVar.f111360f).remove(str);
        } else {
            ((HashSet) btVar.f111360f).add(str);
            btVar.f111487e.invoke(y9Var);
        }
    }
}
