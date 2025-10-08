package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import wq4.fl2;
import wq4.gl2;
import wq4.jq2;

/* loaded from: classes9.dex */
public final class i7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ fl2 f99798d;

    /* renamed from: e */
    public final /* synthetic */ k7 f99799e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(fl2 fl2Var, k7 k7Var) {
        super(0);
        this.f99798d = fl2Var;
        this.f99799e = k7Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        LinkedList list = this.f99798d.getList(0);
        kotlin.jvm.internal.o.f(list, "getRevoke_tab_tips_info(...)");
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            oh5.f0 f0Var = oh5.f0.f319900a;
            k7 k7Var = this.f99799e;
            if (!zHasNext) {
                jq2 jq2Var = new jq2();
                jq2Var.set(0, linkedList);
                k7Var.Z0(jq2Var, "FinderRevokeTabTips");
                return f0Var;
            }
            gl2 gl2Var = (gl2) it.next();
            ra raVarC = k7Var.c(gl2Var.getString(0));
            if (raVarC != null) {
                k7Var.M(raVarC.field_ctrInfo, "revokeTabTips");
                linkedList.addAll(gl2Var.getList(1));
                boolean zB1 = k7Var.b1(raVarC);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManager", "[revokeRedDot] ret=" + zB1 + " revokeId=" + gl2Var.getString(0) + " removeRedDot=" + raVarC, null);
                if (zB1) {
                    fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                    int i16 = raVarC.field_ctrInfo.f404135e;
                    String str = raVarC.field_tipsId;
                    if (str == null) {
                        str = "";
                    }
                    String string = gl2Var.getString(0);
                    f3Var.sb(i16, str, string == null ? "" : string, 1);
                    k7Var.d1().d("[revokeRedDot]", raVarC);
                } else {
                    fk2.f3 f3Var2 = (fk2.f3) bv4.n0.c(fk2.f3.class);
                    int i17 = raVarC.field_ctrInfo.f404135e;
                    String str2 = raVarC.field_tipsId;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String string2 = gl2Var.getString(0);
                    if (string2 == null) {
                        string2 = "";
                    }
                    f3Var2.sb(i17, str2, string2, 0);
                }
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotManager", "no found redDot. " + gl2Var.getString(0), null);
                ConcurrentHashMap concurrentHashMap = k7Var.D;
                String string3 = gl2Var.getString(0);
                if (string3 == null) {
                    string3 = "";
                }
                concurrentHashMap.put(string3, gl2Var);
                fk2.f3 f3Var3 = (fk2.f3) bv4.n0.c(fk2.f3.class);
                String string4 = gl2Var.getString(0);
                if (string4 == null) {
                    string4 = "";
                }
                f3Var3.sb(0, "", string4, 0);
            }
        }
    }
}
