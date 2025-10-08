package in;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.storage.c4;

/* loaded from: classes7.dex */
public final class g implements yw0.n {

    /* renamed from: a, reason: collision with root package name */
    public hl.a0 f271151a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f271152b;

    /* renamed from: c, reason: collision with root package name */
    public String f271153c;

    /* renamed from: d, reason: collision with root package name */
    public long f271154d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f271155e;

    /* renamed from: f, reason: collision with root package name */
    public c4 f271156f;

    /* renamed from: g, reason: collision with root package name */
    public rx4.a f271157g;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f271151a == null) {
            this.f271151a = new hl.a0(LayoutInflater.from(context).inflate(R.layout.f45242dn5, (ViewGroup) null));
            c(null, this.f271157g);
        }
        hl.a0 a0Var = this.f271151a;
        kotlin.jvm.internal.o.d(a0Var);
        View view = a0Var.f262461a;
        kotlin.jvm.internal.o.f(view, "getInflateRootView(...)");
        return view;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        rx4.a aVar = (rx4.a) pVar;
        rx4.a aVar2 = this.f271157g;
        this.f271157g = aVar;
        c(aVar2, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(rx4.a r19, rx4.a r20) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: in.g.c(rx4.a, rx4.a):void");
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271157g;
    }
}
