package v52;

import android.content.Context;
import com.tencent.mm.R;
import tw4.u7;
import wq4.rv1;
import wq4.xu4;

/* loaded from: classes3.dex */
public final class c3 implements e10.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rv1 f378431a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f378432b;

    public c3(rv1 rv1Var, Context context) {
        this.f378431a = rv1Var;
        this.f378432b = context;
    }

    @Override // e10.n
    public void a(boolean z16) {
        xu4 xu4Var;
        boolean z17 = false;
        rv1 rv1Var = this.f378431a;
        if (rv1Var != null && (xu4Var = (xu4) rv1Var.getCustom(10)) != null && xu4Var.getBoolean(0)) {
            z17 = true;
        }
        Context context = this.f378432b;
        String string = z17 ? context.getString(R.string.e0k) : context.getString(R.string.e0j);
        kotlin.jvm.internal.o.d(string);
        u7.m(context, string);
    }
}
