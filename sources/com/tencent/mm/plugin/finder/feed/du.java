package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.events.FinderTagClickEvent;
import java.util.ArrayList;
import java.util.Objects;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class du extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTagClickEvent f100739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ju f100740e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du(FinderTagClickEvent finderTagClickEvent, ju juVar) {
        super(0);
        this.f100739d = finderTagClickEvent;
        this.f100740e = juVar;
    }

    @Override // di5.a
    public Object invoke() throws CloneNotSupportedException {
        FinderTagClickEvent finderTagClickEvent = this.f100739d;
        Objects.toString(finderTagClickEvent.f51676g.f213269a);
        dl.jd jdVar = finderTagClickEvent.f51676g;
        jdVar.getClass();
        vr2 vr2Var = jdVar.f213269a;
        ju juVar = this.f100740e;
        if (vr2Var != null) {
            if (juVar.f101279p == null) {
                to2.l0 l0Var = juVar.f101272f;
                int i16 = juVar.f101276m;
                Object objClone = juVar.f101280q.getDataListJustForAdapter().clone();
                kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type java.util.ArrayList<com.tencent.mm.plugin.finder.model.RVFeed>");
                to2.l0.J3(l0Var, "Finder.TimelineMachinePresenter_click", 4, 0, i16, (ArrayList) objClone, null, null, false, false, 480, null);
            }
            juVar.f101279p = jdVar.f213269a;
            juVar.f(new bu(juVar));
        } else {
            juVar.f101279p = vr2Var;
            juVar.f(new cu(juVar));
        }
        return oh5.f0.f319900a;
    }
}
