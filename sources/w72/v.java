package w72;

import android.view.View;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f389585d;

    public v(w wVar) {
        this.f389585d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View viewN;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/exp/LiveExpTwentyItem$bindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f389585d;
        wVar.h();
        s0 s0Var = wVar.f389527a.f369890i;
        if (s0Var != null && (viewN = s0Var.n(R.id.szj)) != null) {
            viewN.performClick();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/exp/LiveExpTwentyItem$bindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
