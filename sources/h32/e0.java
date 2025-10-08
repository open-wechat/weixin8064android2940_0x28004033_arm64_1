package h32;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import g32.d3;
import g32.l3;
import g32.r2;
import g32.t2;
import java.util.LinkedList;
import pp2.z8;
import to2.l0;
import wq4.ct0;
import wq4.gm4;
import wq4.mo3;
import wq4.ro2;
import wq4.xo2;
import wq4.zo2;

/* loaded from: classes2.dex */
public final class e0 implements t2 {

    /* renamed from: a */
    public final /* synthetic */ j0 f258727a;

    /* renamed from: b */
    public final /* synthetic */ l3 f258728b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.f f258729c;

    /* renamed from: d */
    public final /* synthetic */ int f258730d;

    /* renamed from: e */
    public final /* synthetic */ d3 f258731e;

    public e0(j0 j0Var, l3 l3Var, com.tencent.mm.plugin.finder.feed.model.f fVar, int i16, d3 d3Var) {
        this.f258727a = j0Var;
        this.f258728b = l3Var;
        this.f258729c = fVar;
        this.f258730d = i16;
        this.f258731e = d3Var;
    }

    @Override // g32.t2
    public boolean a(int i16, int i17, mo3 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        l3 l3Var = this.f258728b;
        if (l3Var != null) {
            return l3Var.a(i16, i17, null, resp);
        }
        return false;
    }

    @Override // g32.t2
    public void b(r2 request) {
        String str;
        String str2;
        Object obj;
        Long l16;
        Object obj2;
        kotlin.jvm.internal.o.g(request, "request");
        j0 j0Var = this.f258727a;
        c0 c0Var = j0Var.f258787i;
        if (c0Var != null && (obj2 = c0Var.f258709b) != null) {
            request.set(17, obj2);
        }
        c0 c0Var2 = j0Var.f258787i;
        if (c0Var2 != null && (l16 = c0Var2.f258708a) != null) {
            request.set(25, Long.valueOf(l16.longValue()));
        }
        if (c0Var2 != null && (obj = c0Var2.f258710c) != null) {
            request.set(20, obj);
        }
        com.tencent.mm.plugin.finder.feed.model.f fVar = this.f258729c;
        Integer num = fVar != null ? fVar.f101978a : null;
        com.tencent.mm.protobuf.g gVar = fVar != null ? fVar.f101979b : null;
        String str3 = j0Var.f258796u;
        if (num != null && gVar != null) {
            int iIntValue = num.intValue();
            ct0 ct0Var = new ct0();
            ct0Var.set(0, Integer.valueOf(iIntValue));
            ct0Var.set(1, gVar);
            request.set(29, ct0Var);
            m2.j(str3, "byPassInfoType=" + iIntValue + " byPassInfo=" + new String(gVar.g(), wk5.c.f393260a), null);
        }
        if (j0Var.f258790o == 1) {
            ro2 ro2Var = new ro2();
            ro2Var.set(0, Long.valueOf(c0Var2 != null ? c0Var2.f258711d : 0L));
            if (c0Var2 == null || (str2 = c0Var2.f258712e) == null) {
                str2 = "";
            }
            ro2Var.set(1, str2);
            ro2Var.set(2, Integer.valueOf(c0Var2 != null ? c0Var2.f258716i : 0));
            m2.j(str3, "related_info=".concat(ah0.v.t(ro2Var.getLong(0))), null);
            request.set(32, ro2Var);
        }
        if ((c0Var2 != null ? c0Var2.f258713f : 0) > 0) {
            LinkedList list = request.getList(26);
            zo2 zo2Var = new zo2();
            LinkedList list2 = zo2Var.getList(0);
            gm4 gm4Var = new gm4();
            gm4Var.set(0, Long.valueOf(c0Var2 != null ? c0Var2.f258711d : 0L));
            if (c0Var2 == null || (str = c0Var2.f258712e) == null) {
                str = "";
            }
            gm4Var.set(1, str);
            m2.j(str3, "top_objects=".concat(ah0.v.t(gm4Var.getLong(0))), null);
            list2.add(gm4Var);
            zo2Var.set(1, Integer.valueOf(c0Var2 != null ? c0Var2.f258713f : 0));
            list.add(zo2Var);
        }
        int i16 = this.f258730d;
        if (i16 == 0 || i16 == 1) {
            xo2 xo2Var = new xo2();
            l0 l0Var = j0Var.f258792q;
            xo2Var.set(5, Integer.valueOf(l0Var.f366277i.getInteger(5)));
            xo2Var.set(4, Integer.valueOf(l0Var.f366277i.getInteger(4)));
            z8 z8VarKe = ((w6) n0.c(w6.class)).ke();
            xo2Var.set(3, Boolean.valueOf(z8VarKe.I0("TLRecommendTab") != null));
            xo2Var.set(2, Boolean.valueOf(z8VarKe.I0("TLFollow") != null));
            xo2Var.set(1, Boolean.valueOf(z8VarKe.I0("finder_tl_hot_tab") != null));
            xo2Var.set(6, Integer.valueOf(c0Var2 != null && c0Var2.f258714g ? 0 : this.f258731e.f235402d));
            StringBuilder sb6 = new StringBuilder("[onBuildRequest] FinderStream, from_tab_type = ");
            sb6.append(xo2Var.getInteger(6));
            sb6.append(", requestArgs?.isFirstEnterFetch = ");
            sb6.append(c0Var2 != null ? Boolean.valueOf(c0Var2.f258714g) : null);
            m2.j(str3, sb6.toString(), null);
            request.set(30, xo2Var);
            StringBuilder sb7 = new StringBuilder("[onBuildRequest] FinderStream scene_status=");
            xo2 xo2Var2 = (xo2) request.getCustom(30);
            sb7.append(xo2Var2 != null ? ah0.b0.b(xo2Var2) : null);
            m2.j(str3, sb7.toString(), null);
        }
        if (c0Var2 != null) {
            c0Var2.f258708a = null;
            c0Var2.f258709b = null;
            c0Var2.f258710c = null;
            c0Var2.f258711d = 0L;
            c0Var2.f258712e = "";
            c0Var2.f258713f = 0;
        }
    }

    @Override // g32.t2
    public boolean c() {
        return this.f258727a.f258791p;
    }

    @Override // g32.t2
    public void d() {
        this.f258727a.f258794s = false;
    }
}
