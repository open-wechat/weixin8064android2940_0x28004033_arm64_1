package com.tencent.mm.plugin.finder.live.plugin;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class kf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f107169d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf(vf vfVar) {
        super(0);
        this.f107169d = vfVar;
    }

    @Override // di5.a
    public Object invoke() {
        vf vfVar = this.f107169d;
        od2.i2 i2Var = vfVar.F;
        List list = ((zd2.t4) vfVar.P0(zd2.t4.class)).f444085f;
        kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
        i2Var.getClass();
        ArrayList arrayList = i2Var.f318257m;
        arrayList.clear();
        arrayList.addAll(list);
        vfVar.F.notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
