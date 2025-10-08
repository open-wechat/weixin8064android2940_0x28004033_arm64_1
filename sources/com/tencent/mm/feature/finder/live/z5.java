package com.tencent.mm.feature.finder.live;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import gf5.r40;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.k51;
import wq4.ln2;
import wq4.q52;
import wq4.xe5;
import wq4.yw1;
import zk2.p6;

@cv4.b
/* loaded from: classes8.dex */
public final class z5 extends bv4.w implements s00.a1 {

    /* renamed from: d */
    public final String f63178d = "FinderLiveShoppingService";

    /* renamed from: e */
    public final String f63179e = "finder_shop_disclaimer_mmkv";

    /* renamed from: f */
    public final String f63180f = "finder_shop_disclaimer_appid";

    /* JADX WARN: Removed duplicated region for block: B:39:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object aa(com.tencent.mm.feature.finder.live.z5 r18, android.content.Context r19, java.lang.String r20, long r21, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.z5.aa(com.tencent.mm.feature.finder.live.z5, android.content.Context, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Ba(Context context, j11.w0 bundle, String anchorUsername, long j16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bundle, "bundle");
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        us4.i.c(new LifecycleScope(this.f63178d, context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, 0, 4, null), null, new t5(bundle, this, context, anchorUsername, j16, null), 1, null);
    }

    public final Object Ca(Context context, long j16, long j17, long j18, String str, int i16, boolean z16, boolean z17, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        us4.n nVar = new us4.n(rVar);
        q52 q52Var = new q52();
        q52Var.set(0, Long.valueOf(j18));
        q52Var.set(1, Long.valueOf(j17));
        q52Var.set(3, str);
        yw1 yw1Var = new yw1();
        yw1Var.set(2, Long.valueOf(j17));
        yw1Var.set(1, Long.valueOf(j18));
        yw1Var.set(0, Long.valueOf(j16));
        yw1Var.set(3, Integer.valueOf(i16));
        yw1Var.set(4, Integer.valueOf(z16 ? 1 : 0));
        i62.k0 k0Var = new i62.k0("/cgi-bin/mmbiz-bin/finderlivegetproductcarousel", 24836, yw1Var, q52Var, null);
        if (z17) {
            qp2.j.r(k0Var, context, null, 200L, 2, null);
        }
        k0Var.j().K(new u5(this, j16, nVar));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Fa(android.content.Context r17, wq4.cu2 r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.z5.Fa(android.content.Context, wq4.cu2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void Ia(ln2 shareObject, r40 shop) {
        Object string;
        xe5 xe5Var;
        Object linkedList;
        String string2;
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        kotlin.jvm.internal.o.g(shop, "shop");
        boolean[] zArr = shop.f243902g;
        gf5.r4 r4Var = zArr[2] ? shop.f243900e : new gf5.r4();
        Object obj = "";
        shareObject.set(0, zArr[1] ? shop.f243899d : "");
        gf5.p4 p4VarB = r4Var.b();
        shareObject.set(1, p4VarB != null ? p4VarB.f243256y[1] ? p4VarB.f243238d : "" : null);
        gf5.p4 p4VarB2 = r4Var.b();
        shareObject.set(2, p4VarB2.f243256y[2] ? p4VarB2.f243239e : "");
        LinkedList<gf5.q4> linkedList2 = r4Var.f243891e;
        if (linkedList2 == null || (string = Integer.valueOf(linkedList2.size()).toString()) == null) {
            string = "0";
        }
        shareObject.set(3, string);
        shareObject.set(8, r4Var.c().c().getAppid());
        gf5.s5 s5VarC = r4Var.c().c();
        shareObject.set(9, s5VarC.f244164h[2] ? s5VarC.f244161e : "");
        shareObject.set(10, r4Var.c().c().b());
        shareObject.set(4, r4Var.c().d().getAppid());
        shareObject.set(5, r4Var.c().d().getPath());
        shareObject.set(6, r4Var.c().d().b());
        gf5.p4 p4VarB3 = r4Var.b();
        shareObject.set(13, p4VarB3.f243256y[4] ? p4VarB3.f243241g : "");
        gf5.p4 p4VarB4 = r4Var.b();
        gf5.n4 n4Var = p4VarB4.f243256y[17] ? p4VarB4.f243254w : new gf5.n4();
        kotlin.jvm.internal.o.f(n4Var, "getReputationInfo(...)");
        byte[] bArrC = ah0.v.C(n4Var);
        if (bArrC != null) {
            xe5Var = new xe5();
            xe5Var.fromProtobuf(bArrC);
        } else {
            xe5Var = null;
        }
        shareObject.set(12, xe5Var);
        if (linkedList2 != null) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList2, 10));
            for (gf5.q4 q4Var : linkedList2) {
                arrayList.add(q4Var.f243572h[2] ? q4Var.f243569e : "");
            }
            linkedList = new LinkedList(arrayList);
        } else {
            linkedList = new LinkedList();
        }
        shareObject.set(14, linkedList);
        shareObject.set(35, Integer.valueOf(r4Var.b().f243244m));
        gf5.p4 p4VarB5 = r4Var.b();
        String str = p4VarB5.f243256y[6] ? p4VarB5.f243243i : "";
        if (str == null || str.length() == 0) {
            string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lv9);
        } else {
            gf5.p4 p4VarB6 = r4Var.b();
            string2 = p4VarB6.f243256y[6] ? p4VarB6.f243243i : "";
        }
        shareObject.set(16, string2);
        gf5.p4 p4VarB7 = r4Var.b();
        shareObject.set(17, p4VarB7.f243256y[5] ? p4VarB7.f243242h : "");
        shareObject.set(18, r4Var.b().f243247p ? "1" : "");
        gf5.p4 p4VarB8 = r4Var.b();
        shareObject.set(21, p4VarB8.f243256y[13] ? p4VarB8.f243250s : "");
        gf5.p4 p4VarB9 = r4Var.b();
        shareObject.set(22, p4VarB9.f243256y[14] ? p4VarB9.f243251t : "");
        gf5.p4 p4VarB10 = r4Var.b();
        shareObject.set(20, p4VarB10.f243256y[12] ? p4VarB10.f243249r : "");
        gf5.p4 p4VarB11 = r4Var.b();
        shareObject.set(19, p4VarB11.f243256y[11] ? p4VarB11.f243248q : "");
        gf5.p4 p4VarB12 = r4Var.b();
        shareObject.set(23, p4VarB12.f243256y[16] ? p4VarB12.f243253v : "");
        gf5.p4 p4VarB13 = r4Var.b();
        gf5.o4 o4Var = p4VarB13.f243256y[22] ? p4VarB13.f243255x : new gf5.o4();
        shareObject.set(24, o4Var != null ? o4Var.f242913r[2] ? o4Var.f242903e : "" : null);
        shareObject.set(25, o4Var != null ? o4Var.f242913r[3] ? o4Var.f242904f : "" : null);
        shareObject.set(26, o4Var != null ? o4Var.f242913r[1] ? o4Var.f242902d : "" : null);
        shareObject.set(27, o4Var != null ? o4Var.f242913r[4] ? o4Var.f242905g : "" : null);
        shareObject.set(28, o4Var != null ? o4Var.f242913r[5] ? o4Var.f242906h : "" : null);
        shareObject.set(29, o4Var != null ? o4Var.f242913r[6] ? o4Var.f242907i : "" : null);
        if (o4Var == null) {
            obj = null;
        } else if (o4Var.f242913r[7]) {
            obj = o4Var.f242908m;
        }
        shareObject.set(30, obj);
        shareObject.set(31, Integer.valueOf(o4Var != null ? o4Var.f242909n : 0));
        shareObject.set(32, Integer.valueOf(o4Var != null ? o4Var.f242910o : 0));
        shareObject.set(33, Integer.valueOf(o4Var != null ? o4Var.f242911p : 0));
        shareObject.set(34, Integer.valueOf(o4Var != null ? o4Var.f242912q : 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void da(j11.w0 r14) {
        /*
            r13 = this;
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.o.g(r14, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "check native extra "
            r0.<init>(r1)
            j11.p0 r1 = r14.f275965i
            r2 = 0
            if (r1 == 0) goto L16
            java.lang.String r1 = r1.a()
            goto L17
        L16:
            r1 = r2
        L17:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r13.f63178d
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            np2.b r3 = np2.b.f313277b
            java.lang.String r4 = "checkShoppingNativeExtra"
            j11.p0 r14 = r14.f275965i
            r0 = 0
            if (r14 == 0) goto L4d
            boolean r1 = r14 instanceof qb2.ge
            if (r1 == 0) goto L4d
            boolean r1 = r14 instanceof qb2.ge
            if (r1 == 0) goto L37
            qb2.ge r14 = (qb2.ge) r14
            goto L38
        L37:
            r14 = r2
        L38:
            if (r14 == 0) goto L3c
            java.lang.String r2 = r14.f334405m
        L3c:
            r14 = 1
            if (r2 == 0) goto L48
            int r1 = r2.length()
            if (r1 != 0) goto L46
            goto L48
        L46:
            r1 = r0
            goto L49
        L48:
            r1 = r14
        L49:
            if (r1 != 0) goto L4d
            r5 = r14
            goto L4e
        L4d:
            r5 = r0
        L4e:
            ah0.w r6 = ah0.w.f3300g
            r7 = 0
            r8 = 0
            r9 = 0
            com.tencent.mm.feature.finder.live.o5 r10 = com.tencent.mm.feature.finder.live.o5.f62993d
            r11 = 56
            r12 = 0
            ah0.z.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.z5.da(j11.w0):void");
    }

    public final Object fa(Context context, long j16, tb2.e eVar, j11.w0 w0Var, int i16, int i17, Continuation continuation) throws JSONException {
        long j17 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
        long j18 = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
        String str = ((zd2.v0) eVar.a(zd2.v0.class)).f444185n;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("productId", j16);
        jSONObject.put("liveId", j17);
        jSONObject.put("objectId", j18);
        jSONObject.put("anchorUsername", str);
        jSONObject.put("reqScene", i17);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.plugin.appbrand.config.k kVarE = w0Var.G.e();
        kVarE.O = p6.class.getName();
        kVarE.P = string;
        w0Var.G = kVarE.a();
        return oh5.f0.f319900a;
    }

    public Object ga(String str, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        new rb2.q0(str, null, 2, null).j().K(new p5(new us4.n(rVar), this, str));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final Object ma(Context context, long j16, tb2.e eVar, int i16, boolean z16, boolean z17, Continuation continuation) {
        return Ca(context, j16, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n, i16, z16, z17, continuation);
    }

    public Object sa(String str, int i16, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        q52 q52Var = new q52();
        q52Var.set(3, str);
        s00.b1 b1Var = (s00.b1) bv4.n0.c(s00.b1.class);
        k51 k51Var = new k51();
        k51Var.set(0, str);
        k51Var.set(1, Integer.valueOf(i16));
        ((j6) b1Var).getClass();
        new i62.k0("/cgi-bin/mmbiz-bin/findergetwindowproductprofilecardinfo", 7263, k51Var, q52Var, null).j().K(new q5(rVar, this));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object ya(java.lang.String r17, int r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.z5.ya(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
