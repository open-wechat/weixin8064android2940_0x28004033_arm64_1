package com.tencent.mm.plugin.multitalk.ilinkservice;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;
import wq4.bn6;
import wq4.cn6;

/* loaded from: classes13.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f140758d;

    public e1(f1 f1Var) {
        this.f140758d = f1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f1 f1Var = this.f140758d;
        if (!x8.K0(f1Var.f140775a.f140834p)) {
            i4 i4Var = f1Var.f140775a;
            if (i4Var.f140832n != 1) {
                i4Var.f140818d.b(i4Var.f140834p);
                i4 i4Var2 = f1Var.f140775a;
                n4 n4Var = i4Var2.f140818d;
                String str = i4Var2.f140834p;
                d1 d1Var = new d1(this);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) n4Var.f140932a;
                j4 j4Var = (j4) concurrentHashMap.get(str);
                if (j4Var != null && j4Var.a()) {
                    n4Var.a(0, 0, "", j4Var, false, d1Var);
                    return;
                }
                concurrentHashMap.remove(str);
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66574a = new bn6();
                lVar.f66575b = new cn6();
                lVar.f66577d = 3773;
                lVar.f66576c = "/cgi-bin/micromsg-bin/voipmtgensession";
                lVar.f66578e = 0;
                lVar.f66579f = 0;
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                ((bn6) oVarA.f66620a.f66594a).f395762e = str;
                ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new l4(n4Var, d1Var, str));
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Multitalk.ILinkService", "hy: not in room now", null);
    }
}
