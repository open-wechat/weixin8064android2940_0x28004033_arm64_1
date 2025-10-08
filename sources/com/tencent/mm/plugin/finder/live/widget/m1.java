package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes.dex */
public final class m1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f112465d;

    public m1(p1 p1Var) {
        this.f112465d = p1Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String string;
        ny2 ny2Var = (ny2) obj;
        if (ny2Var != null) {
            p1.N3(this.f112465d, ny2Var);
            com.tencent.mm.plugin.finder.assist.x2 x2Var = com.tencent.mm.plugin.finder.assist.x2.f97169a;
            StringBuilder sb6 = new StringBuilder("{\"gameappid\":\"");
            zw2 zw2Var = (zw2) ny2Var.getCustom(1);
            if (zw2Var == null || (string = zw2Var.getString(0)) == null) {
                string = "";
            }
            sb6.append(string);
            sb6.append("\"}");
            x2Var.c(9, sb6.toString());
        }
        return oh5.f0.f319900a;
    }
}
