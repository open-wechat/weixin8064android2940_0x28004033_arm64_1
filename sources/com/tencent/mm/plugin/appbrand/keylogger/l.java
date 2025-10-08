package com.tencent.mm.plugin.appbrand.keylogger;

import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KeyStepAnalyserDetailActivity f79292d;

    public l(KeyStepAnalyserDetailActivity keyStepAnalyserDetailActivity) {
        this.f79292d = keyStepAnalyserDetailActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserDetailActivity$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        KeyStepAnalyserDetailActivity keyStepAnalyserDetailActivity = this.f79292d;
        if (keyStepAnalyserDetailActivity.f79237e.getVisibility() == 0) {
            View view2 = keyStepAnalyserDetailActivity.f79237e;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserDetailActivity", "toggleDiagram", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserDetailActivity", "toggleDiagram", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = keyStepAnalyserDetailActivity.f79238f;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserDetailActivity", "toggleDiagram", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserDetailActivity", "toggleDiagram", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            if (!keyStepAnalyserDetailActivity.f79249t) {
                keyStepAnalyserDetailActivity.f79239g = (LinearLayout) keyStepAnalyserDetailActivity.findViewById(R.id.cya);
                keyStepAnalyserDetailActivity.f79240h = new ScaleGestureDetector(keyStepAnalyserDetailActivity, keyStepAnalyserDetailActivity.f79252w);
                HashMap map = new HashMap();
                z81.a aVar = new z81.a(keyStepAnalyserDetailActivity, false);
                aVar.getViewTreeObserver().addOnGlobalLayoutListener(new n(keyStepAnalyserDetailActivity, aVar, keyStepAnalyserDetailActivity));
                Class cls = keyStepAnalyserDetailActivity.f79247r;
                y81.m.e(b0.c(cls, keyStepAnalyserDetailActivity.f79248s), new o(keyStepAnalyserDetailActivity, map, aVar, keyStepAnalyserDetailActivity));
                keyStepAnalyserDetailActivity.f79239g.addView(aVar);
                keyStepAnalyserDetailActivity.f79249t = true;
            }
            View view4 = keyStepAnalyserDetailActivity.f79237e;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserDetailActivity", "toggleDiagram", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserDetailActivity", "toggleDiagram", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = keyStepAnalyserDetailActivity.f79238f;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserDetailActivity", "toggleDiagram", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserDetailActivity", "toggleDiagram", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserDetailActivity$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
