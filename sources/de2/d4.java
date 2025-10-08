package de2;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class d4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f210370d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.p f210371e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(boolean z16, xd2.p pVar) {
        super(1);
        this.f210370d = z16;
        this.f210371e = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zD0;
        xd2.p micUser = (xd2.p) obj;
        kotlin.jvm.internal.o.g(micUser, "micUser");
        boolean z16 = this.f210370d;
        xd2.p pVar = this.f210371e;
        if (z16) {
            zD0 = x8.D0(micUser.f422724f, pVar.f422724f);
        } else {
            zD0 = x8.D0(micUser.f422719a, pVar.f422719a);
        }
        return Boolean.valueOf(zD0);
    }
}
