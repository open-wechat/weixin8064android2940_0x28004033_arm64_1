package h74;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r1;
import oh5.f0;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f259697d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context) {
        super(0);
        this.f259697d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f259697d;
        r1 r1Var = new r1(context);
        r1Var.g(context.getString(R.string.hhn));
        r1Var.i(h.f259695a);
        r1Var.n(context.getString(R.string.g6z));
        r1Var.l(new i(context));
        r1Var.o();
        return f0.f319900a;
    }
}
