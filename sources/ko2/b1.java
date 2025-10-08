package ko2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.dialog.v1;
import java.text.DecimalFormat;
import kotlin.coroutines.Continuation;
import rg0.j1;

/* loaded from: classes3.dex */
public final class b1 extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f292588d;

    /* renamed from: e, reason: collision with root package name */
    public v1 f292589e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final Object a(String str, int i16, String str2, String str3, Continuation continuation) {
        TextView textView;
        TextView textView2;
        Button button;
        View viewFindViewById;
        View viewFindViewById2;
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = nVar;
        v1 v1Var = new v1(getContext());
        v1Var.f198628s = new z0(h0Var);
        a1 a1Var = new a1(h0Var);
        m2.j("FinderLivePayLiveSecondCheckWidget", "#initView title=" + str + " price=" + i16 + " rightsWording=" + str2 + " buttonWord=" + str3, null);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f45367c90, (ViewGroup) this, false);
        this.f292588d = viewInflate;
        if (viewInflate != null && (viewFindViewById2 = viewInflate.findViewById(R.id.bf_)) != null) {
            viewFindViewById2.setOnClickListener(new v0(this));
        }
        View view = this.f292588d;
        if (view != null && (viewFindViewById = view.findViewById(R.id.f42068ij2)) != null) {
            viewFindViewById.setOnClickListener(new w0(this));
        }
        View view2 = this.f292588d;
        if (view2 != null && (button = (Button) view2.findViewById(R.id.bfa)) != null) {
            if (!(str3 == null || str3.length() == 0)) {
                button.setText(str3);
            }
            button.setOnClickListener(new x0(this, a1Var));
            sj.a(button);
        }
        View view3 = this.f292588d;
        TextView textView3 = view3 != null ? (TextView) view3.findViewById(R.id.oqh) : null;
        if (str.length() > 0) {
            if (textView3 != null) {
                textView3.setText(str);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        } else if (textView3 != null) {
            textView3.setVisibility(8);
        }
        View view4 = this.f292588d;
        if (view4 != null && (textView2 = (TextView) view4.findViewById(R.id.f43624op4)) != null) {
            j42.n.b(textView2, true);
            textView2.setText(String.valueOf(i16));
        }
        View view5 = this.f292588d;
        if (view5 != null && (textView = (TextView) view5.findViewById(R.id.op5)) != null) {
            textView.setText(getContext().getResources().getString(R.string.d_2, new DecimalFormat("#.#").format(Float.valueOf(i16 / 10.0f))));
        }
        View view6 = this.f292588d;
        TextView textView4 = view6 != null ? (TextView) view6.findViewById(R.id.oph) : null;
        if (textView4 != null) {
            textView4.setText(str2);
        }
        ((df4.y) ((af4.i) j1.s(af4.i.class))).b(new y0(this));
        v1Var.k(this.f292588d);
        v1Var.l(Boolean.TRUE);
        v1Var.q();
        this.f292589e = v1Var;
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final View getRoot() {
        return this.f292588d;
    }

    public final void setRoot(View view) {
        this.f292588d = view;
    }
}
