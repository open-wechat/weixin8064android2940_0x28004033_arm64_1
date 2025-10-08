package cc2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class j3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p8 f22350d;

    /* renamed from: e */
    public final /* synthetic */ k3 f22351e;

    public j3(p8 p8Var, k3 k3Var) {
        this.f22350d = p8Var;
        this.f22351e = k3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendSettingsOption$addItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p8 p8Var = this.f22350d;
        int i16 = (int) (p8Var.f22521d.getResources().getDisplayMetrics().heightPixels * 0.6d);
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(p8Var.f22521d);
        View viewInflate = LayoutInflater.from(p8Var.f22521d).inflate(R.layout.dim, (ViewGroup) null);
        com.tencent.mm.sdk.platformtools.m2.j("AnchorRecommendSettingsOption", "showAnchorRecommendSettingPanel: peekHeight=" + i16, null);
        if (p8Var.h()) {
            w2Var.g(viewInflate, new FrameLayout.LayoutParams(p8Var.f22521d.getResources().getDisplayMetrics().heightPixels, -2));
        } else {
            if (i16 <= 0) {
                i16 = -1;
            }
            w2Var.g(viewInflate, new FrameLayout.LayoutParams(-1, i16));
        }
        View view2 = w2Var.f125216f;
        TextView textView = (TextView) view2.findViewById(R.id.qoh);
        if (textView != null) {
            sj.a(textView);
        }
        View viewFindViewById = view2.findViewById(R.id.qog);
        k3 k3Var = this.f22351e;
        if (viewFindViewById != null) {
            int i17 = k3Var.k() ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i17));
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendSettingsOption$addItem$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendSettingsOption$addItem$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        w2Var.c(true);
        w2Var.b();
        for (dc2.e eVar : k3Var.f22383i) {
            dc2.c cVar = eVar instanceof dc2.c ? (dc2.c) eVar : null;
            if (cVar != null) {
                dc2.c.p(cVar, w2Var, null, 2, null);
            }
        }
        w2Var.f125225r = new i3(k3Var);
        w2Var.i();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendSettingsOption$addItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
