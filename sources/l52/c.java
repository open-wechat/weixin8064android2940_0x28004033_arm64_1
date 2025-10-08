package l52;

import android.view.View;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import java.util.ArrayList;
import pp2.f5;

/* loaded from: classes13.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f295862d;

    public c(q qVar) {
        this.f295862d = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/floatball/BaseFinderMiniViewHelper$generateCloseClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f295862d;
        qVar.f87720d.M.f87677m = 14;
        qVar.w2();
        ia0.g0((ia0) d05.u.f207372a.e(f5.class).c(ia0.class), false, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/floatball/BaseFinderMiniViewHelper$generateCloseClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
