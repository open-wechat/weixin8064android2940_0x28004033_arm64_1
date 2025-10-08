package t42;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;
import pp2.xa;
import wq4.oa2;

/* loaded from: classes2.dex */
public final class j8 {

    /* renamed from: a */
    public final xa f361027a = new g8(this);

    /* renamed from: b */
    public di5.p f361028b;

    /* renamed from: c */
    public Dialog f361029c;

    /* renamed from: d */
    public boolean f361030d;

    public final void a(tw4.g4 menu, Context context, int i16, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(context, "context");
        if (z16) {
            menu.g(i16, context.getString(R.string.cn6), R.raw.icons_outlined_top_off);
        } else {
            menu.g(i17, context.getString(R.string.f49), R.raw.icons_outlined_top);
        }
    }

    public final void b(Context context, long j16, boolean z16, String nonceId, di5.p succCallback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(succCallback, "succCallback");
        this.f361028b = succCallback;
        this.f361030d = true;
        ah0.v.T(500L, new i8(this, context));
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        int i16 = !z16 ? 1 : 0;
        xa xaVar = this.f361027a;
        k32.s sVar = k32.s.f286048e;
        sVar.getClass();
        oa2 oa2Var = new oa2();
        oa2Var.set(0, Long.valueOf(j16));
        oa2Var.set(1, Integer.valueOf(i16));
        oa2Var.set(2, nonceId);
        k32.u0.r(sVar, oa2Var, xaVar, false, false, null, null, 60, null);
    }
}
