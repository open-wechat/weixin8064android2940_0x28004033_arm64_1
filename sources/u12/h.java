package u12;

import android.content.Context;
import d05.u;
import gu4.k0;
import ht4.e0;
import ht4.l0;
import kotlin.jvm.internal.o;
import m00.g0;

@cv4.b
/* loaded from: classes9.dex */
public final class h extends k0 implements g0 {

    /* renamed from: i */
    public static final String[] f368946i;

    /* renamed from: g */
    public final oh5.g f368947g;

    /* renamed from: h */
    public final oh5.g f368948h;

    static {
        e0 e0Var = q12.b.M1;
        f368946i = new String[]{l0.getCreateSQLs(q12.b.M1, "FinderAccount")};
    }

    public h() {
        super("PluginFinderAccount");
        this.f368947g = oh5.h.a(new e(this));
        this.f368948h = oh5.h.a(new f(this));
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        o.g(context, "context");
        super.onAccountInitialized(context);
        ((k12.a) u.f207372a.e(g0.class).c(k12.a.class)).V2(context);
    }

    @Override // gu4.k0, bv4.w
    public void onAccountReleased(Context context) {
        o.g(context, "context");
        super.onAccountReleased(context);
    }
}
