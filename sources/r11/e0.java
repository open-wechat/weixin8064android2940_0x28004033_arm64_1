package r11;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class e0 {

    /* renamed from: a */
    public int f341393a = 0;

    /* renamed from: b */
    public final /* synthetic */ f0 f341394b;

    public e0(f0 f0Var, k kVar) {
        this.f341394b = f0Var;
    }

    public static void a(e0 e0Var, int i16) {
        e0Var.f341393a |= i16;
        f0 f0Var = e0Var.f341394b;
        m2.j(f0Var.f341404u, "addSuspendFlag, appId:%s, flag: %d, result: %d", f0Var.f341405v.f70470m, Integer.valueOf(i16), Integer.valueOf(e0Var.f341393a));
    }

    public static void b(e0 e0Var, int i16) {
        e0Var.f341393a &= ~i16;
        f0 f0Var = e0Var.f341394b;
        m2.j(f0Var.f341404u, "removeSuspendFlag, appId:%s, flag: %d, result: %d", f0Var.f341405v.f70470m, Integer.valueOf(i16), Integer.valueOf(e0Var.f341393a));
    }
}
