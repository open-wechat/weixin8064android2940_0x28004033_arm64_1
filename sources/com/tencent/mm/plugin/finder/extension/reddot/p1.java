package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.LinkedList;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f99975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ra f99976e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(s1 s1Var, ra raVar) {
        super(0);
        this.f99975d = s1Var;
        this.f99976e = raVar;
    }

    @Override // di5.a
    public Object invoke() {
        pp2.z8 z8VarFa = this.f99975d.Fa();
        lk2 lk2Var = new lk2();
        ra raVar = this.f99976e;
        lk2Var.parseFrom(raVar.field_ctrInfo.toByteArray());
        LinkedList linkedList = lk2Var.f404137g;
        kr2 kr2Var = new kr2();
        kr2Var.f403372d = 1;
        kr2Var.f403376h = 1;
        kr2Var.f403377i = "Discovery";
        kr2Var.f403391z = raVar.field_username;
        linkedList.add(kr2Var);
        z8VarFa.D0(lk2Var, "Finder.NewDiscoveryRedDotHandler");
        return oh5.f0.f319900a;
    }
}
