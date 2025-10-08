package bd2;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f14464d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f14465e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f14466f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(RecyclerView recyclerView, j jVar, q qVar) {
        super(0);
        this.f14464d = recyclerView;
        this.f14465e = jVar;
        this.f14466f = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView.LayoutManager layoutManager = this.f14464d.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iT = linearLayoutManager.t();
            int iX = linearLayoutManager.x();
            j jVar = this.f14465e;
            View view = jVar.f14477e;
            if (view != null) {
                int i16 = iX != this.f14466f.f14495i.size() + (-1) ? 0 : 8;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar$FinderLiveSideBarConfig$buildSideBar$2$2$onScrollStatsChanged$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar$FinderLiveSideBarConfig$buildSideBar$2$2$onScrollStatsChanged$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = jVar.f14476d;
            if (view2 != null) {
                int i17 = iT != 0 ? 0 : 8;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i17));
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar$FinderLiveSideBarConfig$buildSideBar$2$2$onScrollStatsChanged$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar$FinderLiveSideBarConfig$buildSideBar$2$2$onScrollStatsChanged$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return f0.f319900a;
    }
}
