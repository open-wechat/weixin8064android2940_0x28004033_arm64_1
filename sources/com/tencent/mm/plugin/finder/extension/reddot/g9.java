package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import wq4.fl2;
import wq4.gl2;
import wq4.jq2;

/* loaded from: classes9.dex */
public final class g9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl2 f99742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h9 f99743e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(fl2 fl2Var, h9 h9Var) {
        super(0);
        this.f99742d = fl2Var;
        this.f99743e = h9Var;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        LinkedList linkedList = new LinkedList();
        LinkedList list = this.f99742d.getList(0);
        kotlin.jvm.internal.o.f(list, "getRevoke_tab_tips_info(...)");
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            oh5.f0 f0Var = oh5.f0.f319900a;
            h9 h9Var = this.f99743e;
            if (!zHasNext) {
                jq2 jq2Var = new jq2();
                jq2Var.set(0, linkedList);
                h9Var.Z0(jq2Var, "FinderRevokeTabTips");
                return f0Var;
            }
            gl2 gl2Var = (gl2) it.next();
            ra raVarC = h9Var.c(gl2Var.getString(0));
            if (raVarC != null) {
                h9Var.M(raVarC.field_ctrInfo, "revokeTabTips");
                linkedList.addAll(gl2Var.getList(1));
                boolean zB1 = h9Var.b1(raVarC);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "[revokeRedDot] ret=" + zB1 + " revokeId=" + gl2Var.getString(0) + " removeRedDot=" + raVarC, null);
                if (zB1) {
                    fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                    int i16 = raVarC.field_ctrInfo.f404135e;
                    String str = raVarC.field_tipsId;
                    if (str == null) {
                        str = "";
                    }
                    String string = gl2Var.getString(0);
                    f3Var.sb(i16, str, string == null ? "" : string, 1);
                    h9Var.d1().d("[revokeRedDot]", raVarC);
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
                com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotManagerV1", "no found redDot. " + gl2Var.getString(0), null);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((oh5.n) h9Var.f99772q).getValue();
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
