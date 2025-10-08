package uk2;

import android.content.Context;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import md2.k4;
import qb2.d4;
import x52.nl;
import zd2.c6;

/* loaded from: classes3.dex */
public final class f2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f373663d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f373664e;

    /* renamed from: f */
    public final /* synthetic */ long f373665f;

    /* renamed from: g */
    public final /* synthetic */ String f373666g;

    /* renamed from: h */
    public final /* synthetic */ String f373667h;

    /* renamed from: i */
    public final /* synthetic */ String f373668i;

    /* renamed from: m */
    public final /* synthetic */ int f373669m;

    /* renamed from: n */
    public final /* synthetic */ String f373670n;

    /* renamed from: o */
    public final /* synthetic */ boolean f373671o;

    /* renamed from: p */
    public final /* synthetic */ boolean f373672p;

    /* renamed from: q */
    public final /* synthetic */ HalfScreenConfig.CustomSubjectInfo f373673q;

    /* renamed from: r */
    public final /* synthetic */ g2 f373674r;

    /* renamed from: s */
    public final /* synthetic */ String f373675s;

    public f2(int i16, com.tencent.mm.plugin.finder.live.view.k0 k0Var, long j16, String str, String str2, String str3, int i17, String str4, boolean z16, boolean z17, HalfScreenConfig.CustomSubjectInfo customSubjectInfo, g2 g2Var, String str5) {
        this.f373663d = i16;
        this.f373664e = k0Var;
        this.f373665f = j16;
        this.f373666g = str;
        this.f373667h = str2;
        this.f373668i = str3;
        this.f373669m = i17;
        this.f373670n = str4;
        this.f373671o = z16;
        this.f373672p = z17;
        this.f373673q = customSubjectInfo;
        this.f373674r = g2Var;
        this.f373675s = str5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        g2 g2Var;
        qd2.m0 m0Var;
        int iN;
        String str2;
        HalfScreenConfig.ShareActionConfig shareActionConfig;
        Object obj;
        j11.w0 w0Var = new j11.w0();
        int i16 = this.f373663d;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f373664e;
        long j16 = this.f373665f;
        String str3 = this.f373666g;
        String str4 = this.f373667h;
        String str5 = this.f373668i;
        int i17 = this.f373669m;
        String str6 = this.f373670n;
        boolean z16 = this.f373671o;
        boolean z17 = this.f373672p;
        HalfScreenConfig.CustomSubjectInfo customSubjectInfo = this.f373673q;
        g2 g2Var2 = this.f373674r;
        String str7 = this.f373675s;
        if (i16 == 1) {
            List listA = ((c6) k0Var.getBuContext().a(c6.class)).f443652o.a();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listA).iterator();
            while (it.hasNext()) {
                String str8 = str7;
                Object next = it.next();
                Iterator it5 = it;
                if (next instanceof qd2.m0) {
                    arrayList.add(next);
                }
                str7 = str8;
                it = it5;
            }
            str = str7;
            Iterator it6 = arrayList.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    g2Var = g2Var2;
                    obj = null;
                    break;
                }
                Object next2 = it6.next();
                g2Var = g2Var2;
                if (((qd2.m0) next2).f335607w == j16) {
                    obj = next2;
                    break;
                }
                g2Var2 = g2Var;
            }
            m0Var = (qd2.m0) obj;
        } else {
            str = str7;
            g2Var = g2Var2;
            m0Var = null;
        }
        w0Var.f275952b = str3;
        w0Var.f275960f = str4;
        w0Var.f275967k = k4.f304092a.A1() ? 1176 : 1177;
        w0Var.f275968l = str5;
        h21.z1 z1Var = i17 == 0 ? h21.z1.f258424d : h21.z1.f258425e;
        if (kotlin.jvm.internal.o.b(str6, "halfPage")) {
            float f16 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y;
            if (com.tencent.mm.sdk.platformtools.a3.f181964e.getConfiguration().orientation == 2) {
                f16 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x;
            }
            iN = (int) ((nl.f420402a.n() / 100.0f) * f16);
        } else {
            iN = -1;
        }
        String str9 = str;
        g2 g2Var3 = g2Var;
        w0Var.G = new HalfScreenConfig(true, iN, z1Var, false, null, false, null, z16 ? h21.a2.f258101e : h21.a2.f258102f, false, z16, null, null, false, false, null, false, 0, null, 0, 0, 0, z17, false, false, null, false, customSubjectInfo, 0, false, null, true, 0, false, z17, false, false, null, null, null, false, null, null, false, -1142948488, 2045, null);
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j(g2Var3.f373686a, "share item:" + m0Var, null);
            if (m0Var != null) {
                com.tencent.mm.plugin.appbrand.config.k kVarE = w0Var.G.e();
                kVarE.f73118u = b2.f373613a.b(k0Var.getBuContext(), m0Var, m0Var.E);
                w0Var.G = kVarE.a();
            }
        }
        ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).gc(str9, w0Var);
        d4 d4Var = d4.f334257a;
        if (iN != -1) {
            Context context = k0Var.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d4Var.o(context, k0Var.getBuContext(), w0Var, k0Var);
            return;
        }
        md2.w wVar = md2.w.f304256a;
        String str10 = ((zd2.v0) k0Var.getBuContext().a(zd2.v0.class)).f444185n;
        HalfScreenConfig halfScreenConfig = w0Var.G;
        if (halfScreenConfig == null || (shareActionConfig = halfScreenConfig.f72952w) == null || (str2 = shareActionConfig.f72970e) == null) {
            str2 = "";
        }
        wVar.a(str10, str2, w0Var);
        Context context2 = k0Var.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d4.n(d4Var, context2, k0Var.getBuContext(), w0Var, true, null, 16, null);
    }
}
