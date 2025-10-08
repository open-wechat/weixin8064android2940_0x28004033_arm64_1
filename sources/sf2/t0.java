package sf2;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class t0 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f355600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f355601e;

    public t0(u0 u0Var, s0 s0Var) {
        this.f355600d = u0Var;
        this.f355601e = s0Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        String str;
        boolean zA;
        boolean z16;
        di5.p pVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/model/FinderFastScrollHelper$attachRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        u0 u0Var = this.f355600d;
        if ((u0Var.f355618b.f355558e && i16 != 0) || !j42.e.a()) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/model/FinderFastScrollHelper$attachRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/model/FinderFastScrollHelper$attachRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
            return;
        }
        int iY = linearLayoutManager.y();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = jCurrentTimeMillis - u0Var.f355621e;
        StringBuilder sb6 = new StringBuilder("onScrollStateChanged state=" + i16 + ",pos=" + iY + "(lastPos=" + u0Var.f355622f + "),before time=" + u0Var.f355621e + " curTime=" + jCurrentTimeMillis + ",duration=" + j16 + ",fastScrollCnt=" + u0Var.f355620d + " continueFastScrollCnt=" + u0Var.f355619c + ';');
        if (iY == -1 || iY == u0Var.f355622f) {
            str = "androidx/recyclerview/widget/RecyclerView$OnScrollListener";
        } else {
            str = "androidx/recyclerview/widget/RecyclerView$OnScrollListener";
            boolean z17 = true;
            if (j16 <= u0Var.f355618b.f355554a) {
                s0 s0Var = this.f355601e;
                if (s0Var == null) {
                    zA = true;
                } else {
                    zA = s0Var.a(recyclerView, iY);
                    sb6.append("itemValid=" + zA + ',');
                }
                if (zA) {
                    u0Var.f355620d++;
                    u0Var.f355619c++;
                }
            } else {
                u0Var.f355619c = 0;
                zA = false;
            }
            sb6.append("hitFastScroll=" + zA + ",after fastScrollCnt=" + u0Var.f355620d + " continueFastScrollCnt=" + u0Var.f355619c + ';');
            u0Var.f355621e = jCurrentTimeMillis;
            r0 r0Var = u0Var.f355618b;
            int i17 = r0Var.f355555b;
            if (i17 == -1 || u0Var.f355620d < i17) {
                z16 = false;
            } else {
                if (r0Var.f355557d) {
                    u0Var.f355620d = 0;
                }
                z16 = true;
            }
            int i18 = r0Var.f355556c;
            if (i18 == -1 || u0Var.f355619c < i18) {
                z17 = false;
            } else if (r0Var.f355557d) {
                u0Var.f355619c = 0;
            }
            if ((z16 || z17) && (pVar = u0Var.f355624h) != null) {
                pVar.invoke(Boolean.valueOf(z16), Boolean.valueOf(z17));
            }
            sb6.append("amountToFastScrollCnt=" + z16 + ",amountToContinueFastScrollCnt=" + z17);
            if (iY != u0Var.f355622f) {
                u0Var.b("lastPos from " + u0Var.f355622f + " to " + iY);
            }
            u0Var.f355622f = iY;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        u0Var.b(string);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/model/FinderFastScrollHelper$attachRecyclerView$1", str, "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/model/FinderFastScrollHelper$attachRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/model/FinderFastScrollHelper$attachRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
