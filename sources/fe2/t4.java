package fe2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.cb;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Integer f228333e;

    public t4(l5 l5Var, Integer num) {
        this.f228332d = l5Var;
        this.f228333e = num;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC$onStatusChanged$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l5 l5Var = this.f228332d;
        cb cbVarB = l5Var.B();
        if (cbVarB != null) {
            LiveBottomSheetPanel.b(cbVarB.f106212r, null, 1, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "scene:" + this.f228333e + ", click cancel", null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC$onStatusChanged$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
