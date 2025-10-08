package e72;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.live.widget.v30;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ n f219519d;

    public d(n nVar) {
        this.f219519d = nVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/bottomoption/FinderLiveVisitorBottomFolderPanel$mAdapter$2$1$onBindViewHolder$6$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.d(motionEvent);
        v30 v30Var = (v30) this.f219519d;
        v30Var.getClass();
        v30Var.f113378t.dispatchTouchEvent(motionEvent);
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/controller/bottomoption/FinderLiveVisitorBottomFolderPanel$mAdapter$2$1$onBindViewHolder$6$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
