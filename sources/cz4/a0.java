package cz4;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f207040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207041e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207042f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207043g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207044h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207045i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207046m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207047n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207048o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207049p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207050q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207051r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207052s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207053t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207054u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207055v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207056w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(h0 h0Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, ArrayList arrayList7, ArrayList arrayList8, ArrayList arrayList9, ArrayList arrayList10, ArrayList arrayList11, ArrayList arrayList12, ArrayList arrayList13, ArrayList arrayList14, ArrayList arrayList15, ArrayList arrayList16, Continuation continuation) {
        super(2, continuation);
        this.f207040d = h0Var;
        this.f207041e = arrayList;
        this.f207042f = arrayList2;
        this.f207043g = arrayList3;
        this.f207044h = arrayList4;
        this.f207045i = arrayList5;
        this.f207046m = arrayList6;
        this.f207047n = arrayList7;
        this.f207048o = arrayList8;
        this.f207049p = arrayList9;
        this.f207050q = arrayList10;
        this.f207051r = arrayList11;
        this.f207052s = arrayList12;
        this.f207053t = arrayList13;
        this.f207054u = arrayList14;
        this.f207055v = arrayList15;
        this.f207056w = arrayList16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f207040d, this.f207041e, this.f207042f, this.f207043g, this.f207044h, this.f207045i, this.f207046m, this.f207047n, this.f207048o, this.f207049p, this.f207050q, this.f207051r, this.f207052s, this.f207053t, this.f207054u, this.f207055v, this.f207056w, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a0 a0Var = (a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        d05.u uVar = d05.u.f207372a;
        h0 h0Var = this.f207040d;
        s0 s0Var = (s0) uVar.c(h0Var.getActivity()).a(s0.class);
        s0Var.getClass();
        ArrayList matchInfoList = this.f207041e;
        kotlin.jvm.internal.o.g(matchInfoList, "matchInfoList");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemFileUIC", "updateMatchInfo >> " + matchInfoList.size(), null);
        s0Var.f207065n = d05.e.launch$default(s0Var, null, null, new r0(s0Var, matchInfoList, null), 3, null);
        f1 f1Var = (f1) uVar.c(h0Var.getActivity()).a(f1.class);
        f1Var.getClass();
        ArrayList matchInfoList2 = this.f207042f;
        kotlin.jvm.internal.o.g(matchInfoList2, "matchInfoList");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemMusicUIC", "updateMatchInfo: " + matchInfoList2.size(), null);
        f1Var.f207065n = d05.e.launch$default(f1Var, null, null, new e1(f1Var, matchInfoList2, null), 3, null);
        u1 u1Var = (u1) uVar.c(h0Var.getActivity()).a(u1.class);
        u1Var.getClass();
        ArrayList matchInfoList3 = this.f207043g;
        kotlin.jvm.internal.o.g(matchInfoList3, "matchInfoList");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg. FTSMultiItemUrlUIC", "updateMatchInfo >> " + matchInfoList3.size(), null);
        u1Var.f207065n = d05.e.launch$default(u1Var, null, null, new t1(u1Var, matchInfoList3, null), 3, null);
        n0 n0Var = (n0) uVar.c(h0Var.getActivity()).a(n0.class);
        n0Var.getClass();
        ArrayList matchInfoList4 = this.f207044h;
        kotlin.jvm.internal.o.g(matchInfoList4, "matchInfoList");
        com.tencent.mm.sdk.platformtools.m2.j("FTSMultiItemAppBrandUIC", "updateMatchInfo >> " + matchInfoList4.size(), null);
        n0Var.f207065n = d05.e.launch$default(n0Var, null, null, new m0(n0Var, matchInfoList4, null), 3, null);
        i1 i1Var = (i1) uVar.c(h0Var.getActivity()).a(i1.class);
        i1Var.getClass();
        ArrayList matchInfoList5 = this.f207045i;
        kotlin.jvm.internal.o.g(matchInfoList5, "matchInfoList");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemPayUIC", "updateMatchInfo >> " + matchInfoList5.size(), null);
        i1Var.f207065n = d05.e.launch$default(i1Var, null, null, new h1(i1Var, matchInfoList5, null), 3, null);
        v0 v0Var = (v0) uVar.c(h0Var.getActivity()).a(v0.class);
        v0Var.getClass();
        ArrayList matchInfoList6 = this.f207046m;
        kotlin.jvm.internal.o.g(matchInfoList6, "matchInfoList");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemFinderFeedUIC", "updateMatchInfo >> " + matchInfoList6.size(), null);
        v0Var.f207065n = d05.e.launch$default(v0Var, null, null, new u0(matchInfoList6, v0Var, null), 3, null);
        p1 p1Var = (p1) uVar.c(h0Var.getActivity()).a(p1.class);
        p1Var.getClass();
        ArrayList matchInfoList7 = this.f207047n;
        kotlin.jvm.internal.o.g(matchInfoList7, "matchInfoList");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemShopProductUIC", "updateMatchInfo: " + matchInfoList7.size(), null);
        p1Var.f207065n = d05.e.launch$default(p1Var, null, null, new o1(p1Var, matchInfoList7, null), 3, null);
        a1 a1Var = (a1) uVar.c(h0Var.getActivity()).a(a1.class);
        a1Var.getClass();
        ArrayList matchInfoList8 = this.f207048o;
        kotlin.jvm.internal.o.g(matchInfoList8, "matchInfoList");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemGiftUIC", "updateMatchInfo: " + matchInfoList8.size(), null);
        a1Var.f207065n = d05.e.launch$default(a1Var, null, null, new z0(a1Var, matchInfoList8, null), 3, null);
        HashMap map = h0Var.G;
        xy4.b bVar = xy4.b.f428395e;
        map.put(new Integer(2), this.f207049p);
        HashMap map2 = h0Var.G;
        xy4.b bVar2 = xy4.b.f428395e;
        map2.put(new Integer(5), this.f207050q);
        HashMap map3 = h0Var.G;
        xy4.b bVar3 = xy4.b.f428395e;
        map3.put(new Integer(3), this.f207051r);
        HashMap map4 = h0Var.G;
        xy4.b bVar4 = xy4.b.f428395e;
        map4.put(new Integer(6), this.f207052s);
        HashMap map5 = h0Var.G;
        xy4.b bVar5 = xy4.b.f428395e;
        map5.put(new Integer(4), this.f207053t);
        HashMap map6 = h0Var.G;
        xy4.b bVar6 = xy4.b.f428395e;
        map6.put(new Integer(0), this.f207054u);
        HashMap map7 = h0Var.G;
        xy4.b bVar7 = xy4.b.f428395e;
        map7.put(new Integer(7), this.f207055v);
        HashMap map8 = h0Var.G;
        xy4.b bVar8 = xy4.b.f428395e;
        map8.put(new Integer(8), this.f207056w);
        return oh5.f0.f319900a;
    }
}
