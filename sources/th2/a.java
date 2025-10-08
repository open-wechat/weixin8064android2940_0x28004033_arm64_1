package th2;

import android.view.View;
import com.tencent.mm.plugin.finder.nearby.ui.FinderLiveSquareSpecialTempUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveSquareSpecialTempUI f364570d;

    public a(FinderLiveSquareSpecialTempUI finderLiveSquareSpecialTempUI) {
        this.f364570d = finderLiveSquareSpecialTempUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/ui/FinderLiveSquareSpecialTempUI$initUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f364570d.onBackPressed();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/ui/FinderLiveSquareSpecialTempUI$initUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
