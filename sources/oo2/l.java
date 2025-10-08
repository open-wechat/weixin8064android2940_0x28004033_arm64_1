package oo2;

import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import oe2.d1;
import oe2.o1;
import oe2.p1;
import wq4.q04;

/* loaded from: classes2.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q04 f321208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f321209e;

    public l(q04 q04Var, ImageView imageView) {
        this.f321208d = q04Var;
        this.f321209e = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p1 p1Var = p1.f319052a;
        fj0.d dVarE = p1Var.e();
        q04 item = this.f321208d;
        kotlin.jvm.internal.o.f(item, "$item");
        gj0.c cVarB = dVarE.b(new d1(item, f40.f119621e, null, 4, null), p1Var.h(o1.f319025d));
        ImageView imageView = this.f321209e;
        kotlin.jvm.internal.o.f(imageView, "$imageView");
        cVarB.c(imageView);
    }
}
