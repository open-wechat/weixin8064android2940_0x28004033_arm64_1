package com.tencent.mm.plugin.finder.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.view.TouchableLayout;
import wq4.gx0;

/* loaded from: classes.dex */
public final class l5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderFansListUI f121776d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(FinderFansListUI finderFansListUI) {
        super(2);
        this.f121776d = finderFansListUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(view, "view");
        FinderFansListUI finderFansListUI = this.f121776d;
        if (!finderFansListUI.f120884s.getItem(iIntValue).getBoolean(3)) {
            gx0 item = finderFansListUI.f120884s.getItem(iIntValue);
            o55.r rVar = finderFansListUI.f120887v;
            if (rVar == null) {
                kotlin.jvm.internal.o.o("popupMenu");
                throw null;
            }
            rVar.a();
            o55.r rVar2 = finderFansListUI.f120887v;
            if (rVar2 == null) {
                kotlin.jvm.internal.o.o("popupMenu");
                throw null;
            }
            rVar2.h(view, new r5(finderFansListUI), new t5(item, finderFansListUI), TouchableLayout.f200170d, TouchableLayout.f200171e);
        }
        return oh5.f0.f319900a;
    }
}
