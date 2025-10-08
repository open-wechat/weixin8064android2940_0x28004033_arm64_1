package com.tencent.mm.plugin.game.ui;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1.i0 f132606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i2 f132607e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(t1.i0 i0Var, i2 i2Var) {
        super(1);
        this.f132606d = i0Var;
        this.f132607e = i2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i2 i2Var;
        com.tencent.mm.sdk.platformtools.r4 r4VarM;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        t1.i0 i0Var = this.f132606d;
        Iterator it = i0Var.iterator();
        int i16 = 0;
        while (true) {
            t1.s0 s0Var = (t1.s0) it;
            boolean zHasNext = s0Var.hasNext();
            i2Var = this.f132607e;
            if (!zHasNext) {
                i16 = -1;
                break;
            }
            if (kotlin.jvm.internal.o.b(((i2) s0Var.next()).f132976a, i2Var.f132976a)) {
                break;
            }
            i16++;
        }
        if (i16 >= 0) {
            i2 i2Var2 = (i2) i0Var.get(i16);
            String id6 = i2Var2.f132976a;
            kotlin.jvm.internal.o.g(id6, "id");
            String title = i2Var2.f132977b;
            kotlin.jvm.internal.o.g(title, "title");
            i0Var.set(i16, new i2(id6, title, i2Var2.f132978c, zBooleanValue));
            String str = i2Var.f132976a;
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            if (com.tencent.mm.plugin.game.model.w.a() && str != null && (r4VarM = com.tencent.mm.sdk.platformtools.r4.M("GameCenter.DebugTool")) != null) {
                r4VarM.C(str, boolValueOf.booleanValue());
            }
        }
        return oh5.f0.f319900a;
    }
}
