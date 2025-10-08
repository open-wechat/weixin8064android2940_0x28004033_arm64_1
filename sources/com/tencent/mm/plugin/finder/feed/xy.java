package com.tencent.mm.plugin.finder.feed;

import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class xy extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gz f105243d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy(gz gzVar) {
        super(1);
        this.f105243d = gzVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ViewGroup viewGroup;
        float fFloatValue = ((Number) obj).floatValue();
        com.tencent.mm.plugin.finder.viewmodel.component.l1 l1Var = (com.tencent.mm.plugin.finder.viewmodel.component.l1) ((oh5.n) this.f105243d.f101000o).getValue();
        if (l1Var != null && l1Var.f126961h != null && (viewGroup = (ViewGroup) ((oh5.n) l1Var.f126958e).getValue()) != null) {
            viewGroup.setTranslationY(fFloatValue);
        }
        return oh5.f0.f319900a;
    }
}
