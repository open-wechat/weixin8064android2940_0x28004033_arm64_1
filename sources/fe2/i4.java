package fe2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.a80;
import com.tencent.mm.plugin.finder.live.plugin.av;
import com.tencent.mm.plugin.finder.live.plugin.iv;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.plugin.finder.live.plugin.pb0;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import com.tencent.mm.plugin.finder.live.plugin.zu;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import org.json.JSONException;
import wq4.hs1;

/* loaded from: classes3.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f228115e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(l5 l5Var, boolean z16) {
        super(0);
        this.f228114d = l5Var;
        this.f228115e = z16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        p62.a aVar;
        a80 a80Var;
        uk2.h1 h1Var;
        hs1 hs1Var;
        sh0.u uVar;
        sh0.u uVar2;
        vh0.g gVar;
        sh0.u uVar3;
        vh0.g gVar2;
        l5 l5Var = this.f228114d;
        pb0 pb0Var = l5Var.U;
        if (pb0Var != null) {
            List list = ((zd2.t4) l5Var.c(zd2.t4.class)).f444088i;
            kotlin.jvm.internal.o.f(list, "<get-topMsgList>(...)");
            pb0Var.y1(list);
        }
        vf vfVar = l5Var.f228196r;
        if (vfVar != null) {
            List list2 = ((zd2.t4) l5Var.c(zd2.t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list2, "<get-msgList>(...)");
            vf.P1(vfVar, list2, false, false, Boolean.valueOf(!this.f228115e), 6, null);
        }
        ld0 ld0Var = l5Var.f228200s0;
        if (ld0Var != null) {
            ld0Var.A1(false);
        }
        re2.f fVar = l5Var.f228154c0;
        if (fVar != null) {
            fVar.y1();
        }
        cp2.e eVar = l5Var.f228158e0;
        if (eVar != null) {
            eVar.v1();
        }
        if (((zd2.v0) l5Var.c(zd2.v0.class)).f444255y3) {
            ni0.s sVarC = l5Var.C();
            if (((sVarC == null || (uVar3 = sVarC.G1) == null || (gVar2 = uVar3.f356127b) == null) ? -1 : gVar2.f381690j) < 0 && ((zd2.v0) l5Var.c(zd2.v0.class)).C3() == 1 && (hs1Var = (hs1) ((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getCustom(8)) != null) {
                vh0.i iVar = ((zd2.x0) l5Var.c(zd2.x0.class)).f444319s;
                String strE = (iVar == null || (gVar = iVar.f381704b) == null) ? null : gVar.e(hs1Var.getInteger(2));
                com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "trySwitchCdnStream QosControl cfg: " + hs1Var.getInteger(2), null);
                if (x8.K0(strE)) {
                    ni0.s sVarC2 = l5Var.C();
                    if (sVarC2 != null && (uVar2 = sVarC2.G1) != null) {
                        sh0.u.k(uVar2, hs1Var.getInteger(2), hs1Var.getString(3), false, ((h62.z) l5Var.c(h62.z.class)).C3(), 4, null);
                    }
                } else {
                    ni0.s sVarC3 = l5Var.C();
                    if (sVarC3 != null && (uVar = sVarC3.G1) != null) {
                        sh0.u.k(uVar, hs1Var.getInteger(2), null, false, ((h62.z) l5Var.c(h62.z.class)).C3(), 6, null);
                    }
                }
            }
        }
        av avVar = l5Var.f228215z;
        if (avVar != null) {
            List list3 = ((zd2.t4) l5Var.c(zd2.t4.class)).f444089m;
            kotlin.jvm.internal.o.f(list3, "<get-highLightCheerList>(...)");
            ah0.v.V(new zu(avVar, list3));
        }
        iv ivVar = l5Var.f228214y0;
        if (ivVar != null) {
            ivVar.x1();
        }
        if (((zd2.v0) l5Var.c(zd2.v0.class)).Q && (a80Var = l5Var.I) != null && (h1Var = a80Var.f105943r) != null) {
            h1Var.g();
        }
        td2.c cVar = l5Var.f389183c;
        if (cVar != null) {
            aj0.c.e(cVar, aj0.b.L2, null, 2, null);
        }
        av avVar2 = l5Var.f228215z;
        if (avVar2 != null) {
            avVar2.D1();
        }
        com.tencent.mm.plugin.finder.live.plugin.w0 w0Var = l5Var.f228164g0;
        if (w0Var != null && (aVar = w0Var.f108784p) != null) {
            ((p62.l) aVar).f();
        }
        za0 za0Var = l5Var.f228187o;
        if (za0Var != null) {
            za0.N1(za0Var, null, false, 3, null);
        }
        za0 za0Var2 = l5Var.f228187o;
        if (za0Var2 != null) {
            za0Var2.t1();
        }
        return oh5.f0.f319900a;
    }
}
