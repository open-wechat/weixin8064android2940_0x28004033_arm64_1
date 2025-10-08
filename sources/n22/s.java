package n22;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f308324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f308325e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(String str, String str2) {
        super(0);
        this.f308324d = str;
        this.f308325e = str2;
    }

    @Override // di5.a
    public Object invoke() {
        m2.e("MicroMsg.FinderFlutterPOIActivity", "Failed to prefetch poi stream. poiID:" + this.f308324d + ", poiName:" + this.f308325e, null);
        return oh5.f0.f319900a;
    }
}
