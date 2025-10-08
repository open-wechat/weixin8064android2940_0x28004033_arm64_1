package ko2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.dialog.v1;
import kotlin.coroutines.Continuation;
import rg0.j1;

/* loaded from: classes3.dex */
public final class u0 extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f292704d;

    /* renamed from: e, reason: collision with root package name */
    public v1 f292705e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final Object a(String str, String str2, String str3, int i16, Continuation continuation) {
        TextView textView;
        ImageView imageView;
        ImageView imageView2;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = nVar;
        v1 v1Var = new v1(getContext());
        v1Var.f198628s = new s0(h0Var);
        t0 t0Var = new t0(h0Var);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.c8z, (ViewGroup) this, false);
        this.f292704d = viewInflate;
        if (viewInflate != null && (viewFindViewById3 = viewInflate.findViewById(R.id.bf_)) != null) {
            viewFindViewById3.setOnClickListener(new o0(this));
        }
        View view = this.f292704d;
        if (view != null && (viewFindViewById2 = view.findViewById(R.id.f42068ij2)) != null) {
            viewFindViewById2.setOnClickListener(new p0(this));
        }
        View view2 = this.f292704d;
        if (view2 != null && (viewFindViewById = view2.findViewById(R.id.bfa)) != null) {
            viewFindViewById.setOnClickListener(new q0(this, t0Var));
        }
        View view3 = this.f292704d;
        if (view3 != null && (imageView2 = (ImageView) view3.findViewById(R.id.f41844hl1)) != null) {
            vu0.a.b().g(str, imageView2);
        }
        View view4 = this.f292704d;
        if (view4 != null && (imageView = (ImageView) view4.findViewById(R.id.ehp)) != null) {
            imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_channel, is4.a.d(imageView.getContext(), R.color.f35367a7)));
        }
        View view5 = this.f292704d;
        TextView textView2 = view5 != null ? (TextView) view5.findViewById(R.id.oqh) : null;
        if (textView2 != null) {
            textView2.setText(str2);
        }
        View view6 = this.f292704d;
        TextView textView3 = view6 != null ? (TextView) view6.findViewById(R.id.f43599om4) : null;
        if (textView3 != null) {
            textView3.setText(str3);
        }
        View view7 = this.f292704d;
        if (view7 != null && (textView = (TextView) view7.findViewById(R.id.f43624op4)) != null) {
            j42.n.b(textView, true);
            textView.setText(textView.getContext().getResources().getString(R.string.e3x, Integer.valueOf(i16)));
        }
        ((df4.y) ((af4.i) j1.s(af4.i.class))).b(new r0(this));
        v1Var.k(this.f292704d);
        v1Var.q();
        this.f292705e = v1Var;
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final View getRoot() {
        return this.f292704d;
    }

    public final void setRoot(View view) {
        this.f292704d = view;
    }
}
