package oo2;

import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;
import oe2.d1;
import oe2.o1;
import oe2.p1;
import wq4.q04;

/* loaded from: classes2.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q04 f321210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f321211e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsFinderImageBackView f321212f;

    public m(q04 q04Var, ImageView imageView, SnsFinderImageBackView snsFinderImageBackView) {
        this.f321210d = q04Var;
        this.f321211e = imageView;
        this.f321212f = snsFinderImageBackView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p1 p1Var = p1.f319052a;
        fj0.d dVarB = p1Var.b();
        q04 item = this.f321210d;
        kotlin.jvm.internal.o.f(item, "$item");
        gj0.c cVarB = dVarB.b(new d1(item, f40.f119622f, null, 4, null), p1Var.h(o1.f319025d));
        ImageView bgView = this.f321211e;
        kotlin.jvm.internal.o.f(bgView, "$bgView");
        cVarB.c(bgView);
        this.f321212f.getThumbView().setVisibility(8);
    }
}
