package eq4;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class r0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SuspendableHeroSeekBarView f223226d;

    public r0(SuspendableHeroSeekBarView suspendableHeroSeekBarView) {
        this.f223226d = suspendableHeroSeekBarView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int i16 = SuspendableHeroSeekBarView.T;
        boolean zK = this.f223226d.k(motionEvent);
        ie0.a.i(zK, this, "com/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zK;
    }
}
