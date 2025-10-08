package t42;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes2.dex */
public final class f5 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ v5 f360918a;

    /* renamed from: b */
    public final /* synthetic */ View f360919b;

    public f5(v5 v5Var, View view) {
        this.f360918a = v5Var;
        this.f360919b = view;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        boolean z16 = ((Bitmap) obj) != null;
        this.f360918a.getClass();
        View iconLayout = this.f360919b;
        kotlin.jvm.internal.o.g(iconLayout, "iconLayout");
        ah0.v.V(new e5(z16, iconLayout));
    }
}
