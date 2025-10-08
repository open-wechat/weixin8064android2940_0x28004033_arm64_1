package t65;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f361879d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(r0 r0Var) {
        super(0);
        this.f361879d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.ImageQueryMainUIC", "cancel image query", null);
        this.f361879d.getActivity().finish();
        return oh5.f0.f319900a;
    }
}
