package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ol extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHomeUIC f127304d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol(FinderHomeUIC finderHomeUIC, Continuation continuation) {
        super(2, continuation);
        this.f127304d = finderHomeUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ol(this.f127304d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ol olVar = (ol) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        olVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).ga() != null) {
            String finderUsername = np2.c.e(this.f127304d.getContext());
            kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
            gc3.a aVar2 = gc3.a.f237244a;
            boolean z16 = false;
            if (aVar2.a(finderUsername).getBoolean("NewLifeHasMigratedPictureLocation", false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewLife.NewLifeInnerFeatureService", "migratePictureLocationPermission has migrated once", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewLife.NewLifeInnerFeatureService", "migratePictureLocationPermission set has migrated", null);
                aVar2.a(finderUsername).putBoolean("NewLifeHasMigratedPictureLocation", true);
                if (j42.r.c(b32.h.f11556a.b(finderUsername))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewLife.NewLifeInnerFeatureService", "migratePictureLocationPermission has new permission", null);
                } else {
                    yt4.n0 n0Var = (yt4.n0) bv4.n0.c(yt4.n0.class);
                    yt4.h0 h0Var = yt4.h0.IMAGE_LOCATION_DATA;
                    String str = yt4.g0.P.f439616d;
                    yt4.e1 e1Var = (yt4.e1) n0Var;
                    e1Var.getClass();
                    String str2 = h0Var.f439632d;
                    if (str2 == null) {
                        str2 = "";
                    }
                    com.tencent.mm.sdk.platformtools.r4 r4VarCa = e1Var.Ca(str2);
                    if (r4VarCa != null) {
                        if (str == null) {
                            str = "";
                        }
                        z16 = r4VarCa.getBoolean(str, false);
                    }
                    if (z16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewLife.NewLifeInnerFeatureService", "migratePictureLocationPermission migrated old permission to new", null);
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiHelper", "modMaterialPoiSwitchCallback, isEnable:true", null);
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        k32.q0.f286042e.t(true, new q22.c(true, finderUsername), finderUsername);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewLife.NewLifeInnerFeatureService", "migratePictureLocationPermission doesn't have old permission", null);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
