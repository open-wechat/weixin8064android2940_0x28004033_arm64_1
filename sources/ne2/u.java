package ne2;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ui.tools.z3;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f310790d;

    /* renamed from: e */
    public final /* synthetic */ w f310791e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, w wVar) {
        super(0);
        this.f310790d = context;
        this.f310791e = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f310790d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        z3 z3Var = new z3((Activity) context);
        z3Var.f197543b = new t(this.f310791e);
        return z3Var;
    }
}
