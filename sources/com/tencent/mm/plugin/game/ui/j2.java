package com.tencent.mm.plugin.game.ui;

/* loaded from: classes12.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f132996d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(e1 e1Var) {
        super(1);
        this.f132996d = e1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0 item = (v0) obj;
        kotlin.jvm.internal.o.g(item, "item");
        String str = item.f133340a;
        int iHashCode = str.hashCode();
        e1 e1Var = this.f132996d;
        if (iHashCode != -1651158469) {
            if (iHashCode != -1185862858) {
                if (iHashCode == -390731183 && str.equals("reddot_mock")) {
                    j1 j1Var = j1.f132995b;
                    e1Var.getClass();
                    e1Var.f132931a.add(j1Var);
                }
            } else if (str.equals("reddot_control")) {
                i1 i1Var = i1.f132975b;
                e1Var.getClass();
                e1Var.f132931a.add(i1Var);
            }
        } else if (str.equals("reddot_switch")) {
            k1 k1Var = k1.f133003b;
            e1Var.getClass();
            e1Var.f132931a.add(k1Var);
        }
        return oh5.f0.f319900a;
    }
}
