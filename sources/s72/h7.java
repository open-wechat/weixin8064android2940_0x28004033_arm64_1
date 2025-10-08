package s72;

import android.content.Context;
import wq4.xh5;

/* loaded from: classes2.dex */
public final class h7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f353001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xh5 f353002e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f353003f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(z7 z7Var, xh5 xh5Var, Context context) {
        super(1);
        this.f353001d = z7Var;
        this.f353002e = xh5Var;
        this.f353003f = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        z7 z7Var = this.f353001d;
        String str = z7Var.f353525e;
        StringBuilder sb6 = new StringBuilder("toast view dismiss after ");
        sb6.append(z7Var.f353534q);
        sb6.append(", subType:");
        xh5 xh5Var = this.f353002e;
        sb6.append(xh5Var.getInteger(0));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (xh5Var.getInteger(0) != 1) {
            z7Var.R3(this.f353003f, "ToastView-StayAfter", true, null);
        }
        return oh5.f0.f319900a;
    }
}
