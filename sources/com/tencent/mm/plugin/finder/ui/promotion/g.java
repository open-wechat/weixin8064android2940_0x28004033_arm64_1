package com.tencent.mm.plugin.finder.ui.promotion;

import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.List;
import oe2.n0;
import oe2.o1;
import oe2.p1;
import oe2.w;
import wq4.t51;

/* loaded from: classes2.dex */
public final class g extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f121935e;

    /* renamed from: f, reason: collision with root package name */
    public final String f121936f;

    /* renamed from: g, reason: collision with root package name */
    public final ViewOutlineProvider f121937g = new f();

    public g(int i16, String str) {
        this.f121935e = i16;
        this.f121936f = str;
    }

    @Override // c75.r
    public int e() {
        return R.layout.du8;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        e item = (e) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        ImageView imageView = (ImageView) holder.n(R.id.s1k);
        int i18 = this.f121935e;
        if (i18 != 0) {
            imageView.getLayoutParams().width = i18;
            imageView.getLayoutParams().height = i18;
        }
        t51 t51Var = item.f121934d;
        boolean z17 = t51Var.getBoolean(2);
        p1 p1Var = p1.f319052a;
        if (!z17 || j42.k.g(this.f121936f)) {
            fj0.d dVarL = p1Var.l();
            w wVar = new w(t51Var.getString(0), null, 2, null);
            kotlin.jvm.internal.o.d(imageView);
            dVarL.c(wVar, imageView, p1Var.h(o1.f319033o));
            return;
        }
        fj0.d dVarB = p1Var.b();
        n0 n0Var = new n0(t51Var.getString(0), f40.f119622f);
        kotlin.jvm.internal.o.d(imageView);
        dVarB.c(n0Var, imageView, p1Var.h(o1.f319029h));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        ImageView imageView = (ImageView) holder.n(R.id.s1k);
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(this.f121937g);
    }
}
