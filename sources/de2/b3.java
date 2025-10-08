package de2;

/* loaded from: classes3.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210335d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(k4 k4Var) {
        super(1);
        this.f210335d = k4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j(this.f210335d.f210430f, "onAcceptMicTimeout res: " + zBooleanValue, null);
        return oh5.f0.f319900a;
    }
}
