package qb2;

import gf5.dc0;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ be f334716d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(be beVar) {
        super(3);
        this.f334716d = beVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        dc0 dc0Var = (dc0) obj3;
        be beVar = this.f334716d;
        if (zBooleanValue) {
            beVar.f334206a.set(7, dc0Var != null ? dc0Var.getUrl() : null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveAnchorMusicData", "fetch song url for listenId " + beVar.f334206a.getString(9) + " failed. ErrorMsg " + str, null);
        }
        return oh5.f0.f319900a;
    }
}
