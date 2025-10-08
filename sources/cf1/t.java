package cf1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f23362d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(a0 a0Var) {
        super(0);
        this.f23362d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.BizAudioRouter", "delayReleaseManager doReleaseCallback", null);
        a0 a0Var = this.f23362d;
        kotlinx.coroutines.l.d(a0Var, null, null, new s(a0Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
