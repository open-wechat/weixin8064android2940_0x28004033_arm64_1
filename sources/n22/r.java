package n22;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f308322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f308323e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, String str2) {
        super(2);
        this.f308322d = str;
        this.f308323e = str2;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        m2.j("MicroMsg.FinderFlutterPOIActivity", "Succeed to prefetch poi stream. poiID:" + this.f308322d + ", poiName:" + this.f308323e, null);
        return oh5.f0.f319900a;
    }
}
