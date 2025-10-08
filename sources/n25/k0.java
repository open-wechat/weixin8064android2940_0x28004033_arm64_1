package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.mvvm.MvvmView;

/* loaded from: classes7.dex */
public final class k0 implements yw0.n {

    /* renamed from: a */
    public hl.i0 f308476a;

    /* renamed from: b */
    public MvvmView f308477b;

    /* renamed from: c */
    public oz4.a f308478c;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.i0 i0Var = this.f308476a;
        View view = i0Var != null ? i0Var.f262668a : null;
        if (view != null) {
            return view;
        }
        hl.i0 i0VarA = hl.i0.a(context);
        this.f308476a = i0VarA;
        c(null, this.f308478c);
        return i0VarA.f262668a;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        oz4.a aVar = (oz4.a) pVar;
        oz4.a aVar2 = this.f308478c;
        this.f308478c = aVar;
        c(aVar2, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(oz4.a r20, oz4.a r21) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n25.k0.c(oz4.a, oz4.a):void");
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308478c;
    }
}
