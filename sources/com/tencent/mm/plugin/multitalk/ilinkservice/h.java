package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.view.View;
import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f140793d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f140794e;

    public h(c cVar, c0 c0Var) {
        this.f140794e = cVar;
        this.f140793d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f140794e;
        if (cVar.f140713a != null) {
            MultiTalkGroup multiTalkGroupA = cVar.a(this.f140793d);
            com.tencent.mm.plugin.multitalk.model.v0 v0Var = cVar.f140713a;
            v0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onMemberChange: %s", com.tencent.mm.plugin.multitalk.model.o2.b(multiTalkGroupA));
            if (v0Var.x() && v0Var.c0(multiTalkGroupA)) {
                Iterator it = v0Var.f141370t.f67487i.iterator();
                int i16 = 0;
                while (it.hasNext()) {
                    int i17 = ((MultiTalkGroupMember) it.next()).f67490f;
                    if (i17 == 10 || i17 == 1) {
                        i16++;
                    }
                }
                boolean z16 = i16 > 1;
                k83.e4 e4Var = k83.e4.Inviting;
                if (!z16) {
                    if (v0Var.f141368s == e4Var) {
                        v0Var.f(false, true);
                        return;
                    } else {
                        v0Var.f(false, false);
                        return;
                    }
                }
                List list = multiTalkGroupA.f67487i;
                if (list != null) {
                    r83.g.f343355a.c(list);
                }
                int i18 = multiTalkGroupA.f67487i.size() > 2 ? 1 : 0;
                com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.plugin.multitalk.model.t2.f141333b);
                kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
                r4VarH.putInt("mmkv_multitalk_member_list", i18);
                k83.e4 e4Var2 = v0Var.f141368s;
                k83.e4 e4Var3 = k83.e4.Talking;
                if (e4Var2 != e4Var3 && com.tencent.mm.plugin.multitalk.model.o2.f(multiTalkGroupA)) {
                    v0Var.D(e4Var3);
                }
                com.tencent.mm.plugin.multitalk.model.z zVar = v0Var.C;
                if (zVar != null) {
                    k83.e4 e4Var4 = v0Var.f141368s;
                    if (e4Var4 == k83.e4.Starting || e4Var4 == e4Var3 || e4Var4 == e4Var) {
                        zVar.t5();
                    }
                }
                if (v0Var.f141368s == e4Var) {
                    com.tencent.mm.plugin.multitalk.ui.h hVar = v0Var.S;
                    hVar.getClass();
                    hVar.f141477x = multiTalkGroupA;
                    View view = hVar.f14649e;
                    if (view != null) {
                        view.post(new com.tencent.mm.plugin.multitalk.ui.g(hVar));
                    }
                }
                String strS = nt0.w1.s();
                r83.g gVar = r83.g.f343355a;
                r83.g.f343363i = r83.j.c(strS);
            }
        }
    }
}
