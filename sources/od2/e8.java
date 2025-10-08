package od2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class e8 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public static final e8 f318104d = new e8();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveSensitiveWordAdapter$WordItemViewHolder$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getActionMasked() == 0) {
            view.setTag(R.id.ohu, new float[]{motionEvent.getRawX(), motionEvent.getRawY()});
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveSensitiveWordAdapter$WordItemViewHolder$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
