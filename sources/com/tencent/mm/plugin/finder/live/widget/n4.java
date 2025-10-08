package com.tencent.mm.plugin.finder.live.widget;

import wq4.qs3;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f112581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zw2 f112582e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(r4 r4Var, zw2 zw2Var) {
        super(2);
        this.f112581d = r4Var;
        this.f112582e = zw2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        qs3 it = (qs3) obj;
        ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(it, "it");
        r4 r4Var = this.f112581d;
        com.tencent.mm.sdk.platformtools.m2.j(r4Var.f112991d, "select value:" + it.getInteger(1) + ", tip:" + it.getString(0), null);
        androidx.lifecycle.j0 j0Var = ((zd2.v0) r4Var.f112990c.P0(zd2.v0.class)).W5;
        String string = it.getString(0);
        if (string == null) {
            string = "";
        }
        j0Var.postValue(string);
        zw2 zw2Var = this.f112582e;
        if (zw2Var != null) {
            zw2Var.set(12, Integer.valueOf(it.getInteger(1)));
        }
        return oh5.f0.f319900a;
    }
}
