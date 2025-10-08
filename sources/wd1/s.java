package wd1;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Vibrator;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class s implements e2 {

    /* renamed from: d */
    public final Context f390736d;

    /* renamed from: e */
    public final View f390737e;

    /* renamed from: f */
    public final View f390738f;

    /* renamed from: g */
    public final TextView f390739g;

    /* renamed from: h */
    public final CheckBox f390740h;

    /* renamed from: i */
    public final View f390741i;

    /* renamed from: m */
    public com.tencent.mm.plugin.appbrand.jsapi.q1 f390742m;

    /* renamed from: n */
    public boolean f390743n;

    /* renamed from: o */
    public j2 f390744o;

    public s(Context context, View view) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(view, "view");
        this.f390736d = context;
        this.f390737e = view;
        View viewFindViewById = view.findViewById(R.id.oud);
        this.f390738f = viewFindViewById;
        TextView textView = (TextView) view.findViewById(R.id.ouc);
        this.f390739g = textView;
        this.f390740h = (CheckBox) view.findViewById(R.id.oua);
        this.f390741i = view.findViewById(R.id.oub);
        viewFindViewById.setOnClickListener(new p(this));
        textView.getViewTreeObserver().addOnGlobalLayoutListener(new q(this));
    }

    public boolean a() {
        if (!this.f390743n) {
            return false;
        }
        if (this.f390740h.isChecked()) {
            return true;
        }
        float dimensionPixelOffset = this.f390736d.getResources().getDimensionPixelOffset(R.dimen.dv);
        float f16 = -dimensionPixelOffset;
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f390737e, "translationX", 0.0f, f16, dimensionPixelOffset, f16, 0.0f).setDuration(300L);
        kotlin.jvm.internal.o.f(duration, "setDuration(...)");
        duration.setInterpolator(new LinearInterpolator());
        duration.start();
        if (u3.j.a(a3.f181960a, "android.permission.VIBRATE") == 0) {
            Object systemService = a3.f181960a.getSystemService("vibrator");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            ((Vibrator) systemService).vibrate(100L);
        }
        j2 j2Var = this.f390744o;
        if (j2Var != null) {
            j2Var.a();
        }
        return false;
    }

    public final boolean b() {
        return this.f390743n && this.f390737e.getVisibility() == 0;
    }

    public final boolean c() {
        return this.f390738f.getVisibility() == 0 && this.f390740h.isChecked();
    }

    @Override // wd1.e2
    public void setIExternalToolsHelper(com.tencent.mm.plugin.appbrand.jsapi.q1 q1Var) {
        this.f390742m = q1Var;
    }

    @Override // wd1.e2
    public void setUserAgreementCheckBoxWording(String wording) {
        kotlin.jvm.internal.o.g(wording, "wording");
        if (wording.length() == 0) {
            return;
        }
        if (this.f390737e.getVisibility() != 0) {
            View view = this.f390737e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandAuthorizeUserAgreementComponent", "ensureUserAgreementLayoutVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandAuthorizeUserAgreementComponent", "ensureUserAgreementLayoutVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        CharSequence charSequenceA = bd1.d.a(wording, false, new r(this));
        TextView textView = this.f390739g;
        textView.setText(charSequenceA);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        Object obj = u3.j.f369215a;
        textView.setLinkTextColor(u3.f.a(this.f390736d, R.color.a5));
        g4.o1.d(textView);
        this.f390743n = true;
    }

    @Override // wd1.e2
    public void setUserAgreementCheckedAlertListener(j2 j2Var) {
        this.f390744o = j2Var;
    }
}
