package gu;

/* loaded from: classes12.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n f255972d = new n();

    public n() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = r.f256012a;
        Boolean boolValueOf = Boolean.valueOf(rVar.c().getBoolean("ServerOpened", false));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsFlutterHelper", "isSvrEnable=" + boolValueOf.booleanValue(), null);
        rVar.g(true);
        return boolValueOf;
    }
}
