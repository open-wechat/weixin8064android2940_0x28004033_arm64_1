package eq4;

import android.view.View;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExpandableHeroSeekBarView f223191d;

    public c(ExpandableHeroSeekBarView expandableHeroSeekBarView) {
        this.f223191d = expandableHeroSeekBarView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/seekbar/ExpandableHeroSeekBarView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f223191d.d(!r7.f180676v, true);
        if (!this.f223191d.isAccessibilityEnable) {
            this.f223191d.a();
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/seekbar/ExpandableHeroSeekBarView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
