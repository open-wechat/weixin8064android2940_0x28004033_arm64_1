package eq4;

import android.view.View;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HeroSeekBarView f223192d;

    public c0(HeroSeekBarView heroSeekBarView) {
        this.f223192d = heroSeekBarView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f223192d.d();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
