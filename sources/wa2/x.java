package wa2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes3.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f390195d;

    public x(c0 c0Var) {
        this.f390195d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f390195d;
        c0Var.f390112c.invoke();
        c0Var.f390118i = true;
        c0Var.f390114e.dismiss();
        Context context = c0Var.f390110a;
        u7.i(context, context.getResources().getString(R.string.mme), R.raw.icons_filled_done);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayBubbleDetainment$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
