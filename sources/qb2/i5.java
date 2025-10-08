package qb2;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.regex.Pattern;
import wq4.aj1;
import wq4.ev0;
import wq4.gj1;
import wq4.yx3;

/* loaded from: classes3.dex */
public final class i5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f334474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f334475e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f334476f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f334477g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ tb2.e f334478h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ dd f334479i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ n5 f334480m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ev0 f334481n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.t f334482o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f334483p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f334484q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(boolean z16, int i16, boolean z17, String str, tb2.e eVar, dd ddVar, n5 n5Var, ev0 ev0Var, di5.t tVar, int i17, String str2) {
        super(0);
        this.f334474d = z16;
        this.f334475e = i16;
        this.f334476f = z17;
        this.f334477g = str;
        this.f334478h = eVar;
        this.f334479i = ddVar;
        this.f334480m = n5Var;
        this.f334481n = ev0Var;
        this.f334482o = tVar;
        this.f334483p = i17;
        this.f334484q = str2;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("createLive success:");
        boolean z16 = this.f334474d;
        sb6.append(z16);
        sb6.append(", errCode:");
        int i16 = this.f334475e;
        sb6.append(i16);
        sb6.append(" needFaceVerify:");
        boolean z17 = this.f334476f;
        sb6.append(z17);
        sb6.append(" verifyUrl:");
        String str = this.f334477g;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveExternalHelper", sb6.toString(), null);
        ev0 ev0Var = this.f334481n;
        if (z16) {
            tb2.e eVar = this.f334478h;
            b32.s1 s1VarB = ((zd2.v0) eVar.a(zd2.v0.class)).B4;
            if (s1VarB == null) {
                b32.g gVar = b32.h.f11556a;
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                s1VarB = gVar.b(np2.c.e(context));
            }
            if (s1VarB != null) {
                zd2.v0 v0Var = (zd2.v0) eVar.a(zd2.v0.class);
                int i17 = ((zd2.v0) eVar.a(zd2.v0.class)).f444195p;
                Pattern pattern = ah0.v.f3296a;
                v0Var.n5(i17 & (-257));
                ((zd2.v0) eVar.a(zd2.v0.class)).Y6(((zd2.v0) eVar.a(zd2.v0.class)).f444195p);
                ((zd2.v0) eVar.a(zd2.v0.class)).Z6(s1VarB.field_liveSwitchFlag);
                ((zd2.v0) eVar.a(zd2.v0.class)).S6(s1VarB.field_liveSwitchFlag);
            }
            ld2.g2.f297647a.f("postLive", ((zd2.v0) eVar.a(zd2.v0.class)).f444195p);
            dd.b(this.f334479i, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, ((zd2.v0) eVar.a(zd2.v0.class)).f444195p, 0, false, null, 56, null);
            w6.f335063a.i();
            n5 n5Var = this.f334480m;
            gj1 gj1Var = n5Var.f334662b;
            FinderObject finderObject = (FinderObject) ev0Var.getCustom(1);
            gj1Var.set(5, finderObject != null ? finderObject.getWxa_game_export_id() : null);
            StringBuilder sb7 = new StringBuilder("before joinLive: anchorStatusFlag:");
            sb7.append(((zd2.v0) eVar.a(zd2.v0.class)).f444195p);
            sb7.append(", switchFlag:");
            sb7.append(s1VarB != null ? Long.valueOf(s1VarB.field_liveSwitchFlag) : null);
            sb7.append(" giftFuncEnabel:");
            sb7.append(((zd2.v0) eVar.a(zd2.v0.class)).f444145f3);
            sb7.append(", linkMicFuncEnabel:");
            sb7.append(((zd2.d4) eVar.a(zd2.d4.class)).H);
            sb7.append(", wxaGameExportId:");
            FinderObject finderObject2 = (FinderObject) ev0Var.getCustom(1);
            sb7.append(finderObject2 != null ? finderObject2.getWxa_game_export_id() : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveExternalHelper", sb7.toString(), null);
            dd ddVar = this.f334479i;
            if (ddVar != null) {
                ((e4) ddVar).C(null, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), 1, new h5(this.f334482o, n5Var, eVar));
            }
        } else {
            int i18 = this.f334483p;
            if (!z17 || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.plugin.finder.assist.u8 u8Var = com.tencent.mm.plugin.finder.assist.u8.f97112a;
                String str2 = com.tencent.mm.plugin.finder.assist.y8.f97229u.f97187b;
                yx3 yx3Var = new yx3();
                yx3Var.set(1, Integer.valueOf(i16));
                yx3Var.set(2, this.f334484q);
                com.tencent.mm.plugin.finder.assist.u8.c(u8Var, str2, j42.b.a(yx3Var), false, true, 4, null);
                Bundle bundle = new Bundle();
                di5.t tVar = this.f334482o;
                String str3 = this.f334484q;
                aj1 aj1Var = (aj1) ev0Var.getCustom(3);
                bundle.putByteArray("EXT_INFO_KEY_ERROR_PAGE", aj1Var != null ? aj1Var.toByteArray() : null);
                tVar.I(Boolean.FALSE, Integer.valueOf(i16), Integer.valueOf(i18), str3, bundle, ev0Var);
            } else {
                com.tencent.mm.plugin.finder.assist.u8.c(com.tencent.mm.plugin.finder.assist.u8.f97112a, com.tencent.mm.plugin.finder.assist.y8.f97230v.f97187b, null, false, false, 14, null);
                Bundle bundle2 = new Bundle();
                di5.t tVar2 = this.f334482o;
                String str4 = this.f334484q;
                bundle2.putString("EXT_INFO_KEY_REAL_NAME_URL", str);
                tVar2.I(Boolean.FALSE, Integer.valueOf(i16), Integer.valueOf(i18), str4, bundle2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
