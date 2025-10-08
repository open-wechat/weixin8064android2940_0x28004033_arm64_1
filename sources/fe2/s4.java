package fe2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.cb;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class s4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228317d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f228318e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f228319f;

    public s4(l5 l5Var, int i16, int i17) {
        this.f228317d = l5Var;
        this.f228318e = i16;
        this.f228319f = i17;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC$onStatusChanged$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l5 l5Var = this.f228317d;
        cb cbVarB = l5Var.B();
        if (cbVarB != null) {
            LiveBottomSheetPanel.b(cbVarB.f106212r, null, 1, null);
        }
        ld0 ld0Var = l5Var.f228200s0;
        if (ld0Var != null) {
            ld0Var.f107312y.k(this.f228318e, this.f228319f, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC$onStatusChanged$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
