package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw4.g4 f103097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f103098e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f103099f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(tw4.g4 g4Var, com.tencent.mm.ui.widget.dialog.i1 i1Var, l0 l0Var) {
        super(1);
        this.f103097d = g4Var;
        this.f103098e = i1Var;
        this.f103099f = l0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.assist.h4 actionMenuInfo = (com.tencent.mm.plugin.finder.assist.h4) obj;
        kotlin.jvm.internal.o.g(actionMenuInfo, "actionMenuInfo");
        if (!actionMenuInfo.f96725l && this.f103097d.findItem(208) == null) {
            this.f103097d.j(208, actionMenuInfo.f96721h, R.raw.bottomsheet_icon_wework, 0, actionMenuInfo.f96717d);
            j42.a1.y(this.f103098e, this.f103099f.f101370d);
        }
        return oh5.f0.f319900a;
    }
}
