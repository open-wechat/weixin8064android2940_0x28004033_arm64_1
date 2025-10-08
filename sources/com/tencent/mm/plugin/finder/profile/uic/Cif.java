package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.cu2;
import wq4.la0;

/* renamed from: com.tencent.mm.plugin.finder.profile.uic.if, reason: invalid class name */
/* loaded from: classes3.dex */
public final class Cif extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f116926d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rf f116927e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.j5 f116928f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f116929g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f116930h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f116931i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f116932m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f116933n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f116934o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ j11.w0 f116935p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cif(rf rfVar, sf2.j5 j5Var, c75.s0 s0Var, String str, String str2, String str3, String str4, boolean z16, j11.w0 w0Var, Continuation continuation) {
        super(2, continuation);
        this.f116927e = rfVar;
        this.f116928f = j5Var;
        this.f116929g = s0Var;
        this.f116930h = str;
        this.f116931i = str2;
        this.f116932m = str3;
        this.f116933n = str4;
        this.f116934o = z16;
        this.f116935p = w0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new Cif(this.f116927e, this.f116928f, this.f116929g, this.f116930h, this.f116931i, this.f116932m, this.f116933n, this.f116934o, this.f116935p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((Cif) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f116926d;
        sf2.j5 j5Var = this.f116928f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s00.a1 a1Var = (s00.a1) bv4.n0.c(s00.a1.class);
            Activity context = this.f116927e.getContext();
            cu2 cu2Var = ((sf2.b5) j5Var).f355273d;
            this.f116926d = 1;
            if (((com.tencent.mm.feature.finder.live.z5) a1Var).Fa(context, cu2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context2 = this.f116929g.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        String appId = this.f116930h;
        kotlin.jvm.internal.o.f(appId, "$appId");
        String path = this.f116931i;
        kotlin.jvm.internal.o.f(path, "$path");
        boolean z16 = this.f116934o;
        la0 la0Var = (la0) ((sf2.b5) j5Var).f355273d.getCustom(9);
        j0Var.getClass();
        String sceneNote = this.f116932m;
        kotlin.jvm.internal.o.g(sceneNote, "sceneNote");
        String shareToken = this.f116933n;
        kotlin.jvm.internal.o.g(shareToken, "shareToken");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "enterShoppingWeApp showNavigationBar:" + z16 + ", appId:" + appId + ",enterPath:" + path + ",scene:1195,sceneNote:" + sceneNote, null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(appId)) {
            j11.w0 w0Var = this.f116935p;
            if (w0Var == null) {
                w0Var = new j11.w0();
            }
            j11.w0 w0Var2 = w0Var;
            w0Var2.f275952b = appId;
            w0Var2.f275960f = path;
            w0Var2.f275967k = aj.g.CTRL_INDEX;
            w0Var2.f275968l = sceneNote;
            ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).getClass();
            md2.j4 j4Var = md2.j4.f304079a;
            w0Var2.f275954c = j4Var.x();
            w0Var2.G = new HalfScreenConfig(true, 0, null, false, null, false, null, z16 ? h21.a2.f258101e : h21.a2.f258102f, false, z16, null, null, false, false, null, false, 0, new HalfScreenConfig.ShareActionConfig(true, shareToken), 0, 0, 0, false, false, false, null, false, j4Var.h(la0Var), 0, false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -67240578, 2047, null);
            ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).getClass();
            w0Var2.K = new uk2.l2(null, null);
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(context2, w0Var2);
        }
        return oh5.f0.f319900a;
    }
}
