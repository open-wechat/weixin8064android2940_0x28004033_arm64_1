package u83;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f371507a = new j();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f371508b;

    public final void a(Activity activity, View view, TextView textView) {
        m2.e("MicroMsg.MultiTaskAnimHelper", "dealCancel", null);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper", "dealAnimCanceled", "(Landroid/app/Activity;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper", "dealAnimCanceled", "(Landroid/app/Activity;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView2 = (TextView) view.findViewById(R.id.hbi);
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        textView.setVisibility(0);
        textView.setAlpha(1.0f);
        r93.c cVarDa = ((w50.j) ((w50.i) n0.c(w50.i.class))).da(activity);
        if (cVarDa != null) {
            ((MultiTaskUIC) cVarDa).G3(false);
        }
    }

    public final void b(Activity activity, View view, View view2) {
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper", "dealAnimFinished", "(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper", "dealAnimFinished", "(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper", "dealAnimFinished", "(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper", "dealAnimFinished", "(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper", "dealAnimFinished", "(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper", "dealAnimFinished", "(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        r93.c cVarDa = ((w50.j) ((w50.i) n0.c(w50.i.class))).da(activity);
        if (cVarDa != null) {
            ((MultiTaskUIC) cVarDa).G3(true);
        }
        c();
    }

    public final void c() {
        f371508b = false;
        ((p1) ((l0) n0.c(l0.class))).getClass();
        r4.H("multitask_tips_config").putBoolean(((i1) n0.c(i1.class)).ga() ? "multitask_new_tips_show" : "multitask_tips_show", true);
        m2.j("MicroMsg.MultiTaskAnimHelper", "finishAnim", null);
    }
}
