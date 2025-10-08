package kg3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMNeat7extView;
import wq4.b5;
import wq4.d5;
import wq4.h5;
import yy0.t1;

/* loaded from: classes13.dex */
public final class u0 extends a {

    /* renamed from: f, reason: collision with root package name */
    public final Context f289366f;

    /* renamed from: g, reason: collision with root package name */
    public final MMNeat7extView f289367g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f289368h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f289369i;

    /* renamed from: m, reason: collision with root package name */
    public final View f289370m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(View itemView, ig3.j outAdapter, b5 baseInfo) {
        super(itemView, outAdapter, baseInfo);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(outAdapter, "outAdapter");
        kotlin.jvm.internal.o.g(baseInfo, "baseInfo");
        this.f289366f = itemView.getContext();
        this.f289367g = (MMNeat7extView) itemView.findViewById(R.id.dyv);
        this.f289368h = (TextView) itemView.findViewById(R.id.dyw);
        this.f289369i = (ImageView) itemView.findViewById(R.id.dys);
        this.f289370m = itemView.findViewById(R.id.tle);
    }

    @Override // kg3.a
    public void h(c dataModel, int i16, ig3.f itemStatus, boolean z16) throws Exception {
        kotlin.jvm.internal.o.g(dataModel, "dataModel");
        kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
        h5 h5Var = dataModel.f289197c;
        d5 d5Var = dataModel.f289196b;
        ig3.f fVar = ig3.f.f269927g;
        View view = this.f289370m;
        if (itemStatus == fVar) {
            bv3.y0.o(view, true);
        } else {
            bv3.y0.o(view, false);
        }
        t tVar = t.f289346a;
        Context context = this.f289366f;
        kotlin.jvm.internal.o.d(context);
        ig3.j jVar = this.f289164d;
        View itemView = this.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        tVar.e(context, jVar, itemView, h5Var, d5Var, this.f289165e, i16, itemStatus, z16);
        View itemView2 = this.itemView;
        kotlin.jvm.internal.o.f(itemView2, "itemView");
        tVar.b(itemView2, i16);
        kotlin.jvm.internal.o.d(context);
        MMNeat7extView mMNeat7extView = this.f289367g;
        kotlin.jvm.internal.o.d(mMNeat7extView);
        String Title = d5Var.f397101d;
        kotlin.jvm.internal.o.f(Title, "Title");
        boolean z17 = d5Var.I == 1;
        String str = d5Var.f397105h;
        if (x8.K0(Title)) {
            mMNeat7extView.b(context.getString(R.string.aky));
        } else {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = mMNeat7extView.getContext();
            ((w90.e) xVar).getClass();
            bk1.a.f16586a.f(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, Title), mMNeat7extView, z17, str, 5);
        }
        boolean zB = t1.b(d5Var.A);
        TextView textView = this.f289368h;
        if (zB) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(d5Var.A);
        }
        String str2 = t1.b(d5Var.f397109n) ? d5Var.f397108m : d5Var.f397109n;
        wu0.f fVar2 = new wu0.f();
        fVar2.f417296q = R.drawable.f37803hk;
        fVar2.f417282c = true;
        vu0.a.b().h(str2, this.f289369i, fVar2.a());
        yi1.e.h(yi1.e.f437041a, this.f289369i, is4.a.b(context, 2), false, false, 12, null);
    }
}
