package t65;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1.k f361877d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(y1.k kVar) {
        super(1);
        this.f361877d = kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("MicroMsg.ImageQueryMainUIC", "isShow: " + zBooleanValue, null);
        if (!zBooleanValue) {
            y1.j.a(this.f361877d, false, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
