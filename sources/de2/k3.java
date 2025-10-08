package de2;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd2.p f210423d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(xd2.p pVar) {
        super(1);
        this.f210423d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(x8.D0(this.f210423d.f422721c, ((xd2.p) obj).f422721c));
    }
}
