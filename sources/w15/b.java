package w15;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s2;
import com.tencent.mm.ui.matrix.recyclerview.JsonRecyclerView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class b implements s2 {

    /* renamed from: d */
    public final /* synthetic */ JsonRecyclerView f388458d;

    public b(JsonRecyclerView jsonRecyclerView) {
        this.f388458d = jsonRecyclerView;
    }

    @Override // androidx.recyclerview.widget.s2
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/matrix/recyclerview/JsonRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/ui/matrix/recyclerview/JsonRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V");
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int action = motionEvent.getAction() & motionEvent.getActionMasked();
        JsonRecyclerView jsonRecyclerView = this.f388458d;
        if (action == 0) {
            jsonRecyclerView.U1 = 1;
        } else if (action == 1) {
            jsonRecyclerView.U1 = 0;
        } else if (action != 2) {
            if (action == 5) {
                jsonRecyclerView.V1 = JsonRecyclerView.f1(jsonRecyclerView, motionEvent);
                jsonRecyclerView.U1++;
            } else if (action == 6) {
                jsonRecyclerView.U1--;
            }
        } else if (jsonRecyclerView.U1 >= 2) {
            float fF1 = JsonRecyclerView.f1(jsonRecyclerView, motionEvent);
            if (Math.abs(fF1 - jsonRecyclerView.V1) > 0.5f) {
                jsonRecyclerView.setTextSize(a.f388457d * (fF1 / jsonRecyclerView.V1));
                jsonRecyclerView.V1 = fF1;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
    }
}
