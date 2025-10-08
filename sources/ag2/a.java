package ag2;

import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f3135d;

    public a(i iVar) {
        this.f3135d = iVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/guide/FinderLiveCardPreViewAnimationHelper$attachFloatView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        m2.j("FinderLiveCardPreViewAnimationHelper", "attachFloatView onTouch", null);
        i iVar = this.f3135d;
        i.a(iVar);
        RelativeLayout relativeLayout = iVar.f3148h;
        if (relativeLayout != null) {
            relativeLayout.setOnTouchListener(null);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/nearby/guide/FinderLiveCardPreViewAnimationHelper$attachFloatView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
