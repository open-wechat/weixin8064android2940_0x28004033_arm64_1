package in;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import hl.u0;

/* loaded from: classes3.dex */
public final class k0 implements yw0.n {

    /* renamed from: a */
    public u0 f271169a;

    /* renamed from: b */
    public mx4.a f271170b;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f271169a == null) {
            this.f271169a = new u0(LayoutInflater.from(context).inflate(R.layout.dux, (ViewGroup) null));
        }
        u0 u0Var = this.f271169a;
        kotlin.jvm.internal.o.d(u0Var);
        View view = u0Var.f262977a;
        kotlin.jvm.internal.o.f(view, "getInflateRootView(...)");
        return view;
    }

    /* JADX WARN: Removed duplicated region for block: B:247:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0352  */
    @Override // yw0.n
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(mx4.a r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1162
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: in.k0.b(mx4.a):void");
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271170b;
    }
}
