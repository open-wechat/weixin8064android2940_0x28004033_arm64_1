package com.tencent.mm.plugin.finder.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.view.TouchableLayout;
import wq4.gx0;

/* loaded from: classes.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderBlackListUI f121709d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(FinderBlackListUI finderBlackListUI) {
        super(2);
        this.f121709d = finderBlackListUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(view, "view");
        FinderBlackListUI finderBlackListUI = this.f121709d;
        gx0 item = finderBlackListUI.f120819s.getItem(iIntValue);
        o55.r rVar = finderBlackListUI.f120822v;
        if (rVar == null) {
            kotlin.jvm.internal.o.o("popupMenu");
            throw null;
        }
        rVar.a();
        o55.r rVar2 = finderBlackListUI.f120822v;
        if (rVar2 != null) {
            rVar2.h(view, new m1(finderBlackListUI), new n1(item, finderBlackListUI), TouchableLayout.f200170d, TouchableLayout.f200171e);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("popupMenu");
        throw null;
    }
}
