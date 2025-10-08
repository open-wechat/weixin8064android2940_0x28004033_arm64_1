package dc4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes13.dex */
public final class d1 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final Context f209996f;

    /* renamed from: g, reason: collision with root package name */
    public final String f209997g;

    /* renamed from: h, reason: collision with root package name */
    public r3 f209998h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(Context context, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(status, "status");
        this.f209996f = context;
        this.f209997g = "MicroMsg.TimelineLoadingPlugin";
    }

    public static void A(d1 d1Var, Integer num, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            num = null;
        }
        String str = d1Var.f209997g;
        StringBuilder sb6 = new StringBuilder("showLoading: ");
        r3 r3Var = d1Var.f209998h;
        sb6.append(r3Var != null ? Boolean.valueOf(r3Var.isShowing()) : null);
        m2.j(str, sb6.toString(), null);
        r3 r3Var2 = d1Var.f209998h;
        if (r3Var2 != null && r3Var2.isShowing()) {
            return;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = is4.a.r(d1Var.f209996f, R.string.ggc);
        if (num != null) {
            num.intValue();
            h0Var.f292782d = is4.a.r(d1Var.f209996f, num.intValue());
        }
        ((rd5.t0) rd5.t0.f344539d).B(new c1(d1Var, h0Var));
    }

    public final void z() {
        m2.j(this.f209997g, "hideLoading: ", null);
        ((rd5.t0) rd5.t0.f344539d).B(new b1(this));
    }
}
