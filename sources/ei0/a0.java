package ei0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f221378d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(v0 v0Var) {
        super(2);
        this.f221378d = v0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        m2.j("MicroMsg.LiveCore", "startPreviewToRemote onViewSizeChanged", null);
        this.f221378d.f221499r.k(iIntValue, iIntValue2);
        return oh5.f0.f319900a;
    }
}
