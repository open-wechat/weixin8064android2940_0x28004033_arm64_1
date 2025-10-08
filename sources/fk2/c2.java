package fk2;

import wq4.vh2;

/* loaded from: classes.dex */
public final /* synthetic */ class c2 extends kotlin.jvm.internal.m implements di5.q {
    public c2(Object obj) {
        super(3, obj, k2.class, "getDefaultPostLoadingInfo", "getDefaultPostLoadingInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tencent/mm/protocal/protobuf/FinderPostLoadingInfo;", 0);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String p06 = (String) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        ((k2) this.receiver).getClass();
        vh2 vh2Var = new vh2();
        vh2Var.set(1, p06);
        vh2Var.set(0, (String) obj2);
        vh2Var.set(2, (String) obj3);
        return vh2Var;
    }
}
