package t42;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes2.dex */
public final class x1 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ d2 f361363a;

    /* renamed from: b */
    public final /* synthetic */ View f361364b;

    /* renamed from: c */
    public final /* synthetic */ boolean f361365c;

    /* renamed from: d */
    public final /* synthetic */ di5.l f361366d;

    public x1(d2 d2Var, View view, boolean z16, di5.l lVar) {
        this.f361363a = d2Var;
        this.f361364b = view;
        this.f361365c = z16;
        this.f361366d = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        boolean z16 = bitmap != null;
        d2 d2Var = this.f361363a;
        d2Var.getClass();
        View iconLayout = this.f361364b;
        kotlin.jvm.internal.o.g(iconLayout, "iconLayout");
        ah0.v.V(new v1(z16, iconLayout));
        if (bitmap == null || !this.f361365c) {
            return;
        }
        qa0.t tVar = (qa0.t) bv4.n0.c(qa0.t.class);
        String str = aVar instanceof String ? (String) aVar : null;
        if (str == null) {
            str = "";
        }
        ((s74.m0) tVar).Ka(str, bitmap, new w1(d2Var, this.f361366d));
        iconLayout.getParent();
    }
}
