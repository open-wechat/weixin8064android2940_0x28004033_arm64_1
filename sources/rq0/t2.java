package rq0;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class t2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f348345d;

    public t2(c5 c5Var) {
        this.f348345d = c5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/uic/MainComposingUIC$initViews$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c5 c5Var = this.f348345d;
        View view2 = c5Var.K;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("doneButton");
            throw null;
        }
        view2.setEnabled(false);
        c5Var.getClass();
        bv4.m mVarC = bv4.n0.c(m00.k0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        bv4.m mVarC2 = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        com.tencent.mm.sdk.platformtools.r4 r4Var = ((ap.i) mVarC2).f8372f.f17276b;
        if (r4Var != null ? r4Var.i("KEY_FINDER_HAS_SHOW_SAVE_EDITED_MEDIA_TIPS", false) : false) {
            c5Var.w4();
        } else {
            com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(c5Var.getActivity(), 2, 0, false, false);
            o3Var.w(c5Var.getResources().getString(R.string.f46425vi));
            o3Var.F = new j4(o3Var, c5Var);
            o3Var.v(1);
            View viewInflate = LayoutInflater.from(c5Var.getActivity()).inflate(R.layout.e9x, (ViewGroup) null);
            o3Var.j(viewInflate);
            TextView textView = (TextView) viewInflate.findViewById(R.id.obc);
            if (textView != null) {
                sj.b(textView);
            }
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.o_w);
            String string = c5Var.getResources().getString(R.string.f48707o64);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            Drawable drawableE = gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.person_regular, textView2.getCurrentTextColor());
            int dimensionPixelSize = c5Var.getResources().getDimensionPixelSize(R.dimen.f36509cq);
            drawableE.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            int I = wk5.n0.I(spannableStringBuilder, "#", 0, false, 6, null);
            if (I >= 0) {
                spannableStringBuilder.setSpan(new y45.m(drawableE, 2), I, I + 1, 17);
            }
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.o_w);
            if (textView3 != null) {
                textView3.setText(new SpannableString(spannableStringBuilder));
            }
            o3Var.A();
            bv4.m mVarC3 = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            com.tencent.mm.sdk.platformtools.r4 r4Var2 = ((ap.i) mVarC3).f8372f.f17276b;
            if (r4Var2 != null) {
                r4Var2.C("KEY_FINDER_HAS_SHOW_SAVE_EDITED_MEDIA_TIPS", true);
            }
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MainComposingUIC$initViews$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
