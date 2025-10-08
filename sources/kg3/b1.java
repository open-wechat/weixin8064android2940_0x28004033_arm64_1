package kg3;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import f74.k8;
import vj.i9;
import wq4.b5;
import wq4.d5;
import wq4.h5;
import yy0.t1;

/* loaded from: classes13.dex */
public final class b1 extends a {

    /* renamed from: f, reason: collision with root package name */
    public final Context f289190f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f289191g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f289192h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f289193i;

    /* renamed from: m, reason: collision with root package name */
    public final View f289194m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(View itemView, ig3.j outAdapter, b5 baseInfo) {
        super(itemView, outAdapter, baseInfo);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(outAdapter, "outAdapter");
        kotlin.jvm.internal.o.g(baseInfo, "baseInfo");
        this.f289190f = itemView.getContext();
        this.f289191g = (TextView) itemView.findViewById(R.id.dyx);
        this.f289192h = (TextView) itemView.findViewById(R.id.dyw);
        this.f289193i = (ImageView) itemView.findViewById(R.id.ary);
        this.f289194m = itemView.findViewById(R.id.tle);
    }

    @Override // kg3.a
    public void h(c dataModel, int i16, ig3.f itemStatus, boolean z16) {
        kotlin.jvm.internal.o.g(dataModel, "dataModel");
        kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
        h5 h5Var = dataModel.f289197c;
        d5 d5Var = dataModel.f289196b;
        ig3.f fVar = ig3.f.f269927g;
        View view = this.f289194m;
        if (itemStatus == fVar) {
            bv3.y0.o(view, true);
        } else {
            bv3.y0.o(view, false);
        }
        t tVar = t.f289346a;
        Context context = this.f289190f;
        kotlin.jvm.internal.o.d(context);
        ig3.j jVar = this.f289164d;
        View itemView = this.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        tVar.e(context, jVar, itemView, h5Var, d5Var, this.f289165e, i16, itemStatus, z16);
        View itemView2 = this.itemView;
        kotlin.jvm.internal.o.f(itemView2, "itemView");
        tVar.b(itemView2, i16);
        this.f289191g.setText(d5Var.f397101d);
        boolean zB = t1.b(d5Var.A);
        TextView textView = this.f289192h;
        if (zB) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(d5Var.A);
        }
        StringBuilder sb6 = new StringBuilder();
        String ContentUrl = d5Var.f397105h;
        kotlin.jvm.internal.o.f(ContentUrl, "ContentUrl");
        sb6.append(com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.k(ContentUrl));
        sb6.append("_profile");
        String string = sb6.toString();
        boolean zB2 = kotlin.jvm.internal.o.b(((k8) ((i9) bv4.n0.c(i9.class))).Fa(0), string);
        ImageView imageView = this.f289193i;
        if (zB2) {
            imageView.setImageResource(R.drawable.f37811i4);
            Drawable drawable = imageView.getDrawable();
            kotlin.jvm.internal.o.e(drawable, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
            ((AnimationDrawable) drawable).start();
        } else {
            imageView.setImageResource(R.raw.biz_voice_playing_icon_black_inner3);
        }
        imageView.setOnClickListener(new a1(imageView, string, d5Var, this));
    }
}
