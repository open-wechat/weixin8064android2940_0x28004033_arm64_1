package th1;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes7.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a2 f364558d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(a2 a2Var) {
        super(1);
        this.f364558d = a2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        b2 state = (b2) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        a2 a2Var = this.f364558d;
        if (dVar != null && (dVar instanceof d2)) {
            d2 d2Var = (d2) dVar;
            if (a2Var.f364412d == null) {
                View viewInflate = ((ViewStub) a2Var.getRootView().findViewById(R.id.rjt)).inflate();
                kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
                LinearLayout linearLayout = (LinearLayout) viewInflate;
                a2Var.f364412d = linearLayout;
                View viewFindViewById = linearLayout.findViewById(R.id.rgi);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                a2Var.f364413e = (TextView) viewFindViewById;
                LinearLayout linearLayout2 = a2Var.f364412d;
                if (linearLayout2 == null) {
                    kotlin.jvm.internal.o.o("errorContentLl");
                    throw null;
                }
                View viewFindViewById2 = linearLayout2.findViewById(R.id.rgg);
                kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                a2Var.f364414f = (TextView) viewFindViewById2;
                LinearLayout linearLayout3 = a2Var.f364412d;
                if (linearLayout3 == null) {
                    kotlin.jvm.internal.o.o("errorContentLl");
                    throw null;
                }
                View viewFindViewById3 = linearLayout3.findViewById(R.id.rgf);
                kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
                a2Var.f364415g = (Button) viewFindViewById3;
            }
            LinearLayout linearLayout4 = a2Var.f364412d;
            if (linearLayout4 == null) {
                kotlin.jvm.internal.o.o("errorContentLl");
                throw null;
            }
            linearLayout4.setVisibility(0);
            TextView textView = a2Var.f364413e;
            if (textView == null) {
                kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                throw null;
            }
            textView.setText(d2Var.f364439a);
            TextView textView2 = a2Var.f364414f;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("hint");
                throw null;
            }
            CharSequence charSequence = d2Var.f364440b;
            if (charSequence == null) {
                charSequence = "";
            }
            textView2.setText(charSequence);
            Button button = a2Var.f364415g;
            if (button == null) {
                kotlin.jvm.internal.o.o("btn");
                throw null;
            }
            CharSequence string = d2Var.f364441c;
            if (string == null) {
                string = a2Var.getString(R.string.m77);
            }
            button.setText(string);
            di5.a z1Var = d2Var.f364442d;
            if (z1Var == null) {
                z1Var = new z1(a2Var);
            }
            Button button2 = a2Var.f364415g;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("btn");
                throw null;
            }
            button2.setOnClickListener(new y1(z1Var));
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof b)) {
            LinearLayout linearLayout5 = a2Var.f364412d;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
