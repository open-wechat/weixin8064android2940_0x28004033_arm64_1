package s72;

import android.content.Context;

/* loaded from: classes2.dex */
public final class l5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e6 f353108d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f353109e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(e6 e6Var, Context context) {
        super(1);
        this.f353108d = e6Var;
        this.f353109e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        e6 e6Var = this.f353108d;
        com.tencent.mm.sdk.platformtools.m2.j(e6Var.f352912e, "toast view dismiss after " + e6Var.f352915h, null);
        e6Var.Q3(this.f353109e, "ToastView-StayAfter", true, null);
        return oh5.f0.f319900a;
    }
}
