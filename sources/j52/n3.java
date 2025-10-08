package j52;

import android.content.Context;

/* loaded from: classes.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f277126d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f277127e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f277128f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f277129g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ xd2.b f277130h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f277131i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(s3 s3Var, Context context, long j16, long j17, xd2.b bVar, di5.l lVar) {
        super(4);
        this.f277126d = s3Var;
        this.f277127e = context;
        this.f277128f = j16;
        this.f277129g = j17;
        this.f277130h = bVar;
        this.f277131i = lVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        String path = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "genCallback triggered with path: " + path + ", needGenHighLight: " + zBooleanValue + ", isChecked: " + zBooleanValue2 + ", onlyMember: " + zBooleanValue3, null);
        kotlinx.coroutines.l.d(us4.m.b(this.f277126d.getActivity()), null, null, new m3(this.f277126d, path, this.f277127e, this.f277128f, this.f277129g, zBooleanValue2, zBooleanValue3, zBooleanValue, this.f277130h, this.f277131i, null), 3, null);
        return oh5.f0.f319900a;
    }
}
