package ho2;

import android.R;
import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import ph5.p0;
import s65.x;
import th5.n;
import wk5.n0;

/* loaded from: classes.dex */
public final class g extends FrameLayout {

    /* renamed from: d */
    public View f263776d;

    /* renamed from: e */
    public v1 f263777e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        super(context);
        o.g(context, "context");
    }

    public final void a(TextView textView, String str, String str2, String str3) {
        if (!(str2.length() == 0)) {
            if (!(str3.length() == 0)) {
                int I = n0.I(str, str2, 0, false, 6, null);
                int length = str2.length() + I;
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new d(str3, this), I, length, 33);
                textView.setHighlightColor(getContext().getResources().getColor(R.color.transparent));
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setText(spannableString);
                return;
            }
        }
        textView.setText(str);
    }

    public final Object b(a aVar, List list, Continuation continuation) {
        TextView textView;
        Button button;
        Button button2;
        n nVar = new n(uh5.f.b(continuation));
        h0 h0Var = new h0();
        h0Var.f292782d = nVar;
        v1 v1Var = new v1(getContext());
        v1Var.f198628s = new e(h0Var);
        if (list == null) {
            list = p0.f327427d;
        }
        f fVar = new f(h0Var);
        View viewInflate = LayoutInflater.from(getContext()).inflate(com.tencent.mm.R.layout.akp, (ViewGroup) this, false);
        this.f263776d = viewInflate;
        if (viewInflate != null && (button2 = (Button) viewInflate.findViewById(com.tencent.mm.R.id.bfc)) != null) {
            button2.setOnClickListener(new b(this));
        }
        View view = this.f263776d;
        if (view != null && (button = (Button) view.findViewById(com.tencent.mm.R.id.bfd)) != null) {
            button.setOnClickListener(new c(this, fVar));
        }
        View view2 = this.f263776d;
        if (view2 != null && (textView = (TextView) view2.findViewById(com.tencent.mm.R.id.bfi)) != null) {
            a(textView, aVar.f263766a, aVar.f263767b, aVar.f263768c);
        }
        View view3 = this.f263776d;
        LinearLayout linearLayout = view3 != null ? (LinearLayout) view3.findViewById(com.tencent.mm.R.id.iix) : null;
        for (a aVar2 : list) {
            TextView textView2 = new TextView(getContext());
            textView2.setTextSize(15.0f);
            textView2.setPadding(0, x.a(a3.f181960a, 8.0f), 0, 0);
            textView2.setTextColor(getContext().getResources().getColor(com.tencent.mm.R.color.FG_1));
            a(textView2, aVar2.f263766a, aVar2.f263767b, aVar2.f263768c);
            if (linearLayout != null) {
                linearLayout.addView(textView2);
            }
        }
        v1Var.k(this.f263776d);
        v1Var.q();
        this.f263777e = v1Var;
        Object objA = nVar.a();
        uh5.a aVar3 = uh5.a.f373049d;
        return objA;
    }

    public final View getRoot() {
        return this.f263776d;
    }

    public final void setRoot(View view) {
        this.f263776d = view;
    }
}
