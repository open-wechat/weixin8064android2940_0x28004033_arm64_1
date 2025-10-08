package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class un extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw4.g4 f104982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f104983e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gp f104984f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(tw4.g4 g4Var, com.tencent.mm.ui.widget.dialog.i1 i1Var, gp gpVar) {
        super(1);
        this.f104982d = g4Var;
        this.f104983e = i1Var;
        this.f104984f = gpVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.assist.h4 actionMenuInfo = (com.tencent.mm.plugin.finder.assist.h4) obj;
        kotlin.jvm.internal.o.g(actionMenuInfo, "actionMenuInfo");
        if (!actionMenuInfo.f96725l && this.f104982d.findItem(208) == null) {
            this.f104982d.j(208, actionMenuInfo.f96721h, R.raw.bottomsheet_icon_wework, 0, actionMenuInfo.f96717d);
            j42.a1.y(this.f104983e, this.f104984f.f100963d);
        }
        return oh5.f0.f319900a;
    }
}
