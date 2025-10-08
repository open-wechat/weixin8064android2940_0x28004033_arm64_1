package k32;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import pp2.xa;
import wq4.fz1;
import wq4.ga2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class i extends u0 {

    /* renamed from: e */
    public static final i f286015e = new i();

    /* renamed from: f */
    public static final String f286016f = "Finder.FinderModPersonalizedSetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        ga2 cmdBufItem = (ga2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 20;
    }

    @Override // k32.u0
    public String p() {
        return f286016f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        LinkedList list;
        ga2 cmdBufItem = (ga2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        int integer = cmdRef.getInteger(1);
        StringBuilder sb6 = new StringBuilder("handleUpdateResult: retCode=");
        sb6.append(integer);
        sb6.append(", no_recommend_to_friend=");
        fz1 fz1Var = (fz1) cmdBufItem.getCustom(1);
        sb6.append(fz1Var != null ? Integer.valueOf(fz1Var.getInteger(0)) : null);
        sb6.append(", no_recommend_to_all_city=");
        fz1 fz1Var2 = (fz1) cmdBufItem.getCustom(1);
        sb6.append(fz1Var2 != null ? Boolean.valueOf(fz1Var2.getBoolean(1)) : null);
        sb6.append(", cityNameList=");
        fz1 fz1Var3 = (fz1) cmdBufItem.getCustom(1);
        sb6.append((fz1Var3 == null || (list = fz1Var3.getList(4)) == null) ? null : ph5.n0.e0(list, "\u3001", null, null, 0, null, null, 62, null));
        sb6.append(", cityCount-");
        fz1 fz1Var4 = (fz1) cmdBufItem.getCustom(1);
        sb6.append(fz1Var4 != null ? Integer.valueOf(fz1Var4.getInteger(5)) : null);
        m2.j(f286016f, sb6.toString(), null);
    }

    public final void s(fz1 config, xa xaVar) {
        kotlin.jvm.internal.o.g(config, "config");
        ga2 ga2Var = new ga2();
        ga2Var.set(0, Integer.valueOf(config.getInteger(0) == 0 ? 1 : 2));
        ga2Var.set(1, config);
        u0.r(this, ga2Var, xaVar, false, false, null, null, 60, null);
    }
}
