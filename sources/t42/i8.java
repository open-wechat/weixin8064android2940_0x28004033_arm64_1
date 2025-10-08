package t42;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class i8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j8 f360993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f360994e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(j8 j8Var, Context context) {
        super(0);
        this.f360993d = j8Var;
        this.f360994e = context;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        j8 j8Var = this.f360993d;
        boolean z16 = j8Var.f361030d;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (z16) {
            Dialog dialog = j8Var.f361029c;
            if (dialog != null) {
                dialog.show();
                f0Var = f0Var2;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                Context context = this.f360994e;
                j8Var.f361029c = tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.f46576zq), true, false, h8.f360974d);
            }
        }
        return f0Var2;
    }
}
