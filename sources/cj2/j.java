package cj2;

import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import oe2.p4;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderStreamTabPreloadCore f24116d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FinderStreamTabPreloadCore finderStreamTabPreloadCore) {
        super(0);
        this.f24116d = finderStreamTabPreloadCore;
    }

    @Override // di5.a
    public Object invoke() {
        for (i1 i1Var : this.f24116d.f115630e) {
            if (i1Var.f24099f.compareAndSet(false, true)) {
                StringBuilder sb6 = new StringBuilder("performBackground: tabType=");
                int i16 = i1Var.f24094a;
                sb6.append(i16);
                sb6.append(", isEnableScene=");
                AtomicBoolean atomicBoolean = i1Var.f24100g;
                sb6.append(atomicBoolean);
                sb6.append(", isInFinder=");
                sb6.append(i1Var.f24097d);
                m2.j(i1Var.f24096c, sb6.toString(), null);
                if (atomicBoolean.get() && !i1Var.f24097d) {
                    i1Var.f24098e.c("performBackground");
                }
                if (i16 == 4) {
                    StringBuilder sb7 = new StringBuilder("clearCache: source=performBackground, cacheMedia=");
                    sb7.append(j42.w.g(f.f24072d, 0, 1, null));
                    sb7.append('.');
                    p4 p4Var = f.f24071c;
                    sb7.append(p4Var != null ? p4Var.m() : null);
                    m2.j("FinderPlayerPreloadCore", sb7.toString(), null);
                    ah0.v.V(d.f24045d);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
