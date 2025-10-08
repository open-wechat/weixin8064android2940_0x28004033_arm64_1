package kg3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.b5;
import wq4.d5;
import wq4.h5;
import yy0.t1;

/* loaded from: classes13.dex */
public final class y0 extends a {

    /* renamed from: f, reason: collision with root package name */
    public final Context f289396f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f289397g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f289398h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f289399i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f289400m;

    /* renamed from: n, reason: collision with root package name */
    public final View f289401n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(View itemView, ig3.j outAdapter, b5 baseInfo) {
        super(itemView, outAdapter, baseInfo);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(outAdapter, "outAdapter");
        kotlin.jvm.internal.o.g(baseInfo, "baseInfo");
        this.f289396f = itemView.getContext();
        this.f289397g = (TextView) itemView.findViewById(R.id.dyx);
        this.f289398h = (TextView) itemView.findViewById(R.id.dyw);
        this.f289399i = (ImageView) itemView.findViewById(R.id.dys);
        this.f289400m = (TextView) itemView.findViewById(R.id.kvn);
        this.f289401n = itemView.findViewById(R.id.tle);
    }

    @Override // kg3.a
    public void h(c dataModel, int i16, ig3.f itemStatus, boolean z16) {
        kotlin.jvm.internal.o.g(dataModel, "dataModel");
        kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
        h5 h5Var = dataModel.f289197c;
        d5 d5Var = dataModel.f289196b;
        ig3.f fVar = ig3.f.f269927g;
        View view = this.f289401n;
        if (itemStatus == fVar) {
            bv3.y0.o(view, true);
        } else {
            bv3.y0.o(view, false);
        }
        t tVar = t.f289346a;
        Context context = this.f289396f;
        kotlin.jvm.internal.o.d(context);
        ig3.j jVar = this.f289164d;
        View itemView = this.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        tVar.e(context, jVar, itemView, h5Var, d5Var, this.f289165e, i16, itemStatus, z16);
        View itemView2 = this.itemView;
        kotlin.jvm.internal.o.f(itemView2, "itemView");
        tVar.b(itemView2, i16);
        this.f289397g.setText(d5Var.f397101d);
        boolean zB = t1.b(d5Var.A);
        TextView textView = this.f289398h;
        if (zB) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(d5Var.A);
        }
        int i17 = d5Var.H;
        TextView textView2 = this.f289400m;
        if (i17 > 1) {
            textView2.setVisibility(0);
            textView2.setText(String.valueOf(d5Var.H));
        } else {
            textView2.setVisibility(8);
            textView2.setText("");
        }
        String str = t1.b(d5Var.f397109n) ? d5Var.f397108m : d5Var.f397109n;
        wu0.f fVar2 = new wu0.f();
        fVar2.f417296q = R.drawable.f37803hk;
        fVar2.f417282c = true;
        vu0.a.b().h(str, this.f289399i, fVar2.a());
        yi1.e.h(yi1.e.f437041a, this.f289399i, is4.a.b(context, 2), false, false, 12, null);
    }
}
