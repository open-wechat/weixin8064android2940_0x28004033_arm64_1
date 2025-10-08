package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.List;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class ps extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f98593e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.l f98594f;

    /* renamed from: g, reason: collision with root package name */
    public final int f98595g;

    public ps(boolean z16, oh5.l lVar) {
        int i16;
        this.f98593e = z16;
        this.f98594f = lVar;
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z17 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z17 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        this.f98595g = i17;
    }

    @Override // c75.r
    public int e() {
        return R.layout.b7h;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        nj2.b item = (nj2.b) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.f41436fz0);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.f42768lb1);
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.f42767lb0);
        boolean z17 = this.f98593e;
        Context context = holder.f20431e;
        int dimensionPixelSize = (this.f98595g - (z17 ? context.getResources().getDimensionPixelSize(R.dimen.f36536dg) : context.getResources().getDimensionPixelSize(R.dimen.f36541dl))) / 2;
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.f36504cl);
        if (dimensionPixelSize > dimensionPixelOffset) {
            dimensionPixelSize = dimensionPixelOffset;
        }
        if (dimensionPixelSize > 0) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = dimensionPixelSize;
            imageView.setLayoutParams(layoutParams);
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        ss0 ss0Var = item.f311858d;
        oe2.z3 z3Var = new oe2.z3(ss0Var.getString(3), f40.f119621e);
        kotlin.jvm.internal.o.d(imageView);
        dVarE.c(z3Var, imageView, p1Var.h(oe2.o1.f319025d));
        textView.setText(ss0Var.getString(1));
        textView2.setText(context.getResources().getString(R.string.f0a, Integer.valueOf(ss0Var.getInteger(4))));
        if (this.f98594f == null) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.itemView, "audio_collection_card");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(holder.itemView, new os(holder, item));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(holder.itemView, 40, 25496);
        } else {
            View view = holder.itemView;
            kotlin.jvm.internal.o.d(view);
            lq1.a.h(view, "biz_aduio_colle_page_content");
            lq1.a.k(view, 40, 29426);
            lq1.a.a(view, new ns(item, this));
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
