package qb2;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class f5 implements sh0.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tb2.e f334350a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dd f334351b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.s f334352c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n5 f334353d;

    public f5(tb2.e eVar, dd ddVar, di5.s sVar, n5 n5Var) {
        this.f334350a = eVar;
        this.f334351b = ddVar;
        this.f334352c = sVar;
        this.f334353d = n5Var;
    }

    @Override // sh0.i
    public void callback(int i16, Bundle bundle) {
        StringBuilder sb6 = new StringBuilder("on enterRoom finish, liveData.business(LiveCommonSlice::class.java).enableAudioMode():");
        tb2.e eVar = this.f334350a;
        sb6.append(((zd2.v0) eVar.a(zd2.v0.class)).Y3());
        sb6.append(" audioModeHolderBm:");
        sb6.append(((zd2.v0) eVar.a(zd2.v0.class)).A4);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveExternalHelper", sb6.toString(), null);
        dd ddVar = this.f334351b;
        if (i16 > 0) {
            com.tencent.mm.plugin.finder.assist.z8.f97266e = nt0.kc.a();
            com.tencent.mm.plugin.finder.assist.u8 u8Var = com.tencent.mm.plugin.finder.assist.u8.f97112a;
            com.tencent.mm.plugin.finder.assist.w8 w8Var = com.tencent.mm.plugin.finder.assist.y8.f97209a;
            com.tencent.mm.plugin.finder.assist.u8.c(u8Var, com.tencent.mm.plugin.finder.assist.y8.A.f97187b, null, false, false, 14, null);
            if (ddVar != null) {
                dd.b(ddVar, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, ((zd2.v0) eVar.a(zd2.v0.class)).f444195p, 1, false, new d5(this.f334350a, this.f334351b, this.f334353d, this.f334352c, i16), 16, null);
                return;
            }
            return;
        }
        com.tencent.mm.plugin.finder.assist.u8 u8Var2 = com.tencent.mm.plugin.finder.assist.u8.f97112a;
        com.tencent.mm.plugin.finder.assist.w8 w8Var2 = com.tencent.mm.plugin.finder.assist.y8.f97209a;
        com.tencent.mm.plugin.finder.assist.u8.c(u8Var2, com.tencent.mm.plugin.finder.assist.y8.f97234z.f97187b, null, false, true, 6, null);
        com.tencent.mm.sdk.platformtools.m2.s("FinderLiveExternalHelper", "enter room fail", null);
        if (ddVar != null) {
            dd.d(ddVar, 0, e5.f334296d, 1, null);
        }
        this.f334352c.v(Boolean.FALSE, Integer.valueOf(i16), -1, null, null);
    }
}
