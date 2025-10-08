package eq4;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SuspendableHeroSeekBarView f223224d;

    public q0(SuspendableHeroSeekBarView suspendableHeroSeekBarView) {
        this.f223224d = suspendableHeroSeekBarView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f223224d.l(!r7.L);
        this.f223224d.e();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
