package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class f10 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw4.g4 f126282d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f10(tw4.g4 g4Var) {
        super(1);
        this.f126282d = g4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.assist.h4 actionMenuInfo = (com.tencent.mm.plugin.finder.assist.h4) obj;
        kotlin.jvm.internal.o.g(actionMenuInfo, "actionMenuInfo");
        if (!actionMenuInfo.f96725l && this.f126282d.findItem(208) == null) {
            this.f126282d.j(208, actionMenuInfo.f96721h, R.raw.bottomsheet_icon_wework, 0, actionMenuInfo.f96717d);
        }
        return oh5.f0.f319900a;
    }
}
