package qb2;

import gf5.dc0;

/* loaded from: classes3.dex */
public final class xb extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ be f335127d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f335128e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f335129f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f335130g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f335131h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(be beVar, kotlin.jvm.internal.h0 h0Var, boolean z16, di5.a aVar, String str) {
        super(3);
        this.f335127d = beVar;
        this.f335128e = h0Var;
        this.f335129f = z16;
        this.f335130g = aVar;
        this.f335131h = str;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String str = (String) obj2;
        dc0 dc0Var = (dc0) obj3;
        if (((Boolean) obj).booleanValue()) {
            be beVar = this.f335127d;
            beVar.f334206a.set(7, dc0Var != null ? dc0Var.getUrl() : null);
            String string = beVar.f334206a.getString(7);
            this.f335128e.f292782d = string;
            nc.f334681a.K(this.f335129f, beVar, this.f335130g, string);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveService", "fetch song url for listenId " + this.f335131h + " failed. ErrorMsg " + str, null);
        }
        return oh5.f0.f319900a;
    }
}
