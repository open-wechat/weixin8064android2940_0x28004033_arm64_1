package cj2;

import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderStreamTabPreloadCore f24090d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(FinderStreamTabPreloadCore finderStreamTabPreloadCore) {
        super(0);
        this.f24090d = finderStreamTabPreloadCore;
    }

    @Override // di5.a
    public Object invoke() {
        for (i1 i1Var : this.f24090d.f115630e) {
            boolean zN = i1Var.n();
            AtomicBoolean atomicBoolean = i1Var.f24100g;
            if (zN) {
                atomicBoolean.set(true);
            }
            if (i1Var.f24099f.compareAndSet(true, false)) {
                StringBuilder sb6 = new StringBuilder("performForeground: tabType=");
                int i16 = i1Var.f24094a;
                sb6.append(i16);
                sb6.append(", isEnableScene=");
                sb6.append(atomicBoolean);
                sb6.append(", isInFinder=");
                sb6.append(i1Var.f24097d);
                String string = sb6.toString();
                String str = i1Var.f24096c;
                m2.j(str, string, null);
                if (i16 == 4 && !i1Var.f24097d) {
                    i1Var.d("performForeground");
                }
                boolean z16 = atomicBoolean.get();
                FinderStreamTabPreloadCore finderStreamTabPreloadCore = i1Var.f24095b;
                if (z16 && !i1Var.f24097d) {
                    if (i16 == finderStreamTabPreloadCore.F3()) {
                        long jF = i1Var.f();
                        if (i1Var.f24104k && zN) {
                            i1Var.f24104k = false;
                            if (jF < 2000) {
                                jF = 2000;
                            }
                        }
                        m2.j(str, "performForeground: post preload delay=" + jF, null);
                        i1Var.f24098e.a(i1Var.f24108o, jF, "performForeground", (i1Var.f24101h.get() || !zN) ? a.f24027d : a.f24028e);
                    }
                }
                if (!i1Var.f24097d && (finderStreamTabPreloadCore.E3().getBoolean(35) || atomicBoolean.get())) {
                    i1Var.s("performForeground");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
