package np0;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f313166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f313167e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(u2 u2Var, j2 j2Var) {
        super(1);
        this.f313166d = u2Var;
        this.f313167e = j2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        u2 u2Var = this.f313166d;
        boolean userActed$plugin_mj_template_release = u2Var.getUserActed$plugin_mj_template_release();
        j2 j2Var = this.f313167e;
        if (userActed$plugin_mj_template_release) {
            String string = u2Var.getContext().getString(R.string.chs);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            j2Var.getClass();
            s65.a1.f(new w1(j2Var, string));
        }
        u2Var.D = false;
        j2Var.A4();
        return Boolean.TRUE;
    }
}
