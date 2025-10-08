package kb3;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s2;
import com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class t implements s2 {

    /* renamed from: d, reason: collision with root package name */
    public float f288246d;

    /* renamed from: e, reason: collision with root package name */
    public float f288247e;

    /* renamed from: f, reason: collision with root package name */
    public long f288248f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MvTracksEditView f288249g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g0 f288250h;

    public t(MvTracksEditView mvTracksEditView, g0 g0Var) {
        this.f288249g = mvTracksEditView;
        this.f288250h = g0Var;
    }

    @Override // androidx.recyclerview.widget.s2
    public void a(RecyclerView recyclerView, MotionEvent event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/widget/MvTracksEditView$5", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(event, "event");
        if (this.f288249g.f143202s) {
            this.f288250h.b(event);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/widget/MvTracksEditView$5", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ef  */
    @Override // androidx.recyclerview.widget.s2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(androidx.recyclerview.widget.RecyclerView r26, android.view.MotionEvent r27) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kb3.t.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
    }
}
