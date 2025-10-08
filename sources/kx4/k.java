package kx4;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.chatting.component.qf;
import hx4.g1;
import kotlin.jvm.internal.q;
import nx4.p;
import oh5.f0;

/* loaded from: classes7.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f294535d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.tipsbar.e f294536e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f294537f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, com.tencent.mm.ui.tipsbar.e eVar, boolean z16) {
        super(0);
        this.f294535d = lVar;
        this.f294536e = eVar;
        this.f294537f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        l lVar = this.f294535d;
        lVar.f186947d.Y();
        com.tencent.mm.ui.tipsbar.e eVar = this.f294536e;
        boolean z16 = this.f294537f;
        String strV = lVar.f186947d.v();
        long j16 = lVar.f294541g;
        if (d3.E4(strV) || d3.G4(strV) || d3.g4(strV)) {
            boolean z17 = ((qf) ((g1) lVar.f186947d.f315255c.a(g1.class))).f188012e;
            String str = lVar.f294539e;
            if (z17) {
                m2.j(str, "pauseTipsBar in RecordSelect", null);
                lVar.m0();
            } else {
                try {
                    if (lVar.f186947d.i() == null) {
                        m2.e(str, "prepareDataAndCommit getDataScope == null err", null);
                    } else {
                        p pVarT = lVar.f186947d.t();
                        LifecycleScope lifecycleScopeI = lVar.f186947d.i();
                        if (lifecycleScopeI != null) {
                            us4.i.d(lifecycleScopeI, null, new f(lVar, pVarT, j16, eVar, z16, null), 1, null);
                        }
                    }
                } catch (Throwable th6) {
                    m2.n(str, th6, "", new Object[0]);
                }
            }
        } else {
            lVar.j0();
            lVar.l0(z16);
        }
        return f0.f319900a;
    }
}
