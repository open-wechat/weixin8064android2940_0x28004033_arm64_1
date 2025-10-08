package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.na0;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import wq4.lk2;

/* loaded from: classes9.dex */
public abstract class f2 implements pp2.z8 {

    /* renamed from: a */
    public final oh5.g f99694a;

    /* renamed from: b */
    public final oh5.g f99695b;

    /* renamed from: c */
    public final oh5.g f99696c;

    /* renamed from: d */
    public da f99697d;

    /* renamed from: e */
    public final oh5.g f99698e;

    public f2(pp2.v8 storage) {
        kotlin.jvm.internal.o.g(storage, "storage");
        this.f99694a = oh5.h.a(c2.f99623d);
        this.f99695b = oh5.h.a(new d2(this));
        this.f99696c = oh5.h.a(new b2(this));
        this.f99697d = new r4(this, ((dz0.w6) bv4.n0.c(dz0.w6.class)).je());
        this.f99698e = oh5.h.a(new e2(this));
    }

    public void W0(lk2 ctrlInfo) {
        ra raVarI;
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        String username = k12.b.f285577e.m0();
        kotlin.jvm.internal.o.g(username, "username");
        if (j42.n0.d(ctrlInfo, "FinderMentionEntrance") && (raVarI = i("FinderEntrance", username, false, false)) != null && raVarI.field_ctrInfo.f404135e == 1051) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderExt", "removePath FinderMentionEntrance for redDot type 1051, uuid=" + raVarI.field_tips_uuid + '!', null);
            LinkedList show_infos = ctrlInfo.f404137g;
            kotlin.jvm.internal.o.f(show_infos, "show_infos");
            ah0.v.c0(show_infos, new j42.m0("FinderMentionEntrance"));
        }
    }

    public final m42.g1 X0() {
        return (m42.g1) ((oh5.n) this.f99698e).getValue();
    }

    public boolean Y0() {
        oc0 oc0Var = oc0.f120146a;
        g20 g20Var = g20.f119691a;
        a20 a20Var = a20.f118939a;
        iw1.c0 c0Var = iw1.c0.clicfg_finder_reddot_manager_check_account_state_before_working;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (((Boolean) g20.f(g20Var, a20Var, "\u7ea2\u70b9manager\u5728\u4f7f\u7528\u4e4b\u524d\u68c0\u67e5\u4e0b\u5e10\u53f7\u662f\u5426\u51c6\u5907\u597d\u4e86", c0Var, Boolean.valueOf(vs4.c.a()), false, na0.f120091d, 8, null)).booleanValue()) {
            return rg0.j1.a();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:525:0x067f, code lost:
    
        r32 = r7;
        r30 = r13;
        r1 = r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0903  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x0429 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:672:0x06b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:686:0x08b3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Z0(wq4.jq2 r36, java.lang.String r37) {
        /*
            Method dump skipped, instructions count: 2528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.f2.Z0(wq4.jq2, java.lang.String):void");
    }

    @Override // pp2.f9
    public void w(com.tencent.mm.ui.base.preference.r screen, Preference pref, com.tencent.mm.ui.base.preference.n0 source) {
        Object next;
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(screen, "screen");
        kotlin.jvm.internal.o.g(pref, "pref");
        kotlin.jvm.internal.o.g(source, "source");
        m42.g1 g1VarX0 = X0();
        if (g1VarX0 == null || source != com.tencent.mm.ui.base.preference.n0.OnClick) {
            return;
        }
        g1VarX0.k().post(new m42.v0(g1VarX0, pref));
        if (kotlin.jvm.internal.o.b(g1VarX0.n().f302404c, pref.f186190q)) {
            m42.v1 v1VarN = g1VarX0.n();
            v1VarN.f302403b.post(new m42.r1(v1VarN.d(), v1VarN, kc.e()));
            return;
        }
        Iterator it = ((LinkedList) ((oh5.n) g1VarX0.f302297r).getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((m42.c0) ((pp2.w6) next)).f302239f.contains(pref.f186190q)) {
                    break;
                }
            }
        }
        pp2.w6 w6Var = (pp2.w6) next;
        if (w6Var != null) {
            m42.c0 c0Var = (m42.c0) w6Var;
            c0Var.f302235b.post(new m42.y(pp2.w6.a(c0Var, false, false, 3, null), c0Var, kc.e()));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderKaraInfoManager", "onFindPreferenceClick find businessManager null", null);
        }
    }
}
