package y62;

/* loaded from: classes2.dex */
public final class kp implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final kp f431128a = new kp();

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        if (i16 != 0 || fVar.f66521b != 0) {
            String str = er.V;
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LivePromoteBannerController", "ljd do CgiFinderLiveDislikeBanner fail errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(fVar.f66521b), fVar.f66522c);
        }
        return oh5.f0.f319900a;
    }
}
