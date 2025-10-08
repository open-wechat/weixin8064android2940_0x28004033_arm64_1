package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;
import wq4.it1;
import wq4.jp1;
import wq4.ms0;

/* loaded from: classes.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l3 f106313d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(l3 l3Var) {
        super(0);
        this.f106313d = l3Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        jp1 jp1Var;
        jp1 jp1Var2;
        l3 l3Var = this.f106313d;
        xd2.b bVar = l3Var.S;
        if ((bVar != null ? bVar.f422629t : null) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveAnchorAfterPlugin", "showReplayCancelWidget:finishInfo.liveInfo is null", null);
        } else {
            Integer numValueOf = (bVar == null || (jp1Var2 = bVar.f422629t) == null) ? null : Integer.valueOf(jp1Var2.getInteger(31));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "Current replay status: " + numValueOf, null);
            if (numValueOf != null && numValueOf.intValue() == 3) {
                m1 m1Var = new m1(l3Var);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "[cancelLongFeedGen]", null);
                ms0 ms0Var = new ms0();
                ms0Var.set(0, 0);
                it1 it1Var = new it1();
                it1Var.set(0, 0);
                it1Var.set(1, 0);
                it1Var.set(2, 0);
                it1Var.set(3, 0);
                it1Var.set(4, 0);
                it1Var.set(5, 1);
                it1Var.set(6, 0);
                ms0Var.set(1, com.tencent.mm.protobuf.g.b(it1Var.toByteArray()));
                l3Var.s1(ms0Var, m1Var);
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                ViewGroup viewGroup = l3Var.f3734d;
                String string = viewGroup.getContext().getResources().getString(R.string.nn8);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                Context context = viewGroup.getContext();
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var.f198353c = string;
                b4Var.c();
            } else {
                StringBuilder sb6 = new StringBuilder("showReplayCancelWidget Unexpected replay status: ");
                xd2.b bVar2 = l3Var.S;
                sb6.append((bVar2 == null || (jp1Var = bVar2.f422629t) == null) ? null : Integer.valueOf(jp1Var.getInteger(31)));
                com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveAnchorAfterPlugin", sb6.toString(), null);
            }
        }
        return oh5.f0.f319900a;
    }
}
