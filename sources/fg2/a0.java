package fg2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class a0 extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f229045d;

    public a0(i0 i0Var) {
        this.f229045d = i0Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/live/play/NearbyLiveAutoPlayManager$onScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        i0 i0Var = this.f229045d;
        m2.j(i0Var.t(), "onScrollStateChanged newState:" + i16, null);
        n0 n0Var = i0Var.f229095x;
        if (n0Var != null) {
            if (i16 == 0) {
                if (!n0Var.f229133n && n0Var.f229132m) {
                    n0Var.f229129g.invoke(Integer.valueOf(n0Var.f229130h));
                }
                if (n0Var.f229134o && n0Var.f229135p != null && n0Var.f229127e) {
                    ah0.v.J(null, new m0(n0Var));
                }
                n0Var.f229133n = false;
            } else if (i16 == 1) {
                n0Var.f229134o = true;
            } else if (i16 == 2) {
                n0Var.f229133n = true;
            }
        }
        if (i16 == 0) {
            i0Var.g();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/live/play/NearbyLiveAutoPlayManager$onScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/live/play/NearbyLiveAutoPlayManager$onScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        i0 i0Var = this.f229045d;
        i0Var.j();
        n0 n0Var = i0Var.f229095x;
        if (n0Var != null) {
            if (n0Var.f229132m) {
                m2.j("NearbyLiveItemOnTouchEventAdapter", "handleOnScrolled return for isInvokeAutoPlayCallback", null);
            } else if (n0Var.f229130h < 0) {
                m2.j("NearbyLiveItemOnTouchEventAdapter", "handleOnScrolled return for onTouchPos:" + n0Var.f229130h, null);
            } else {
                if (n0Var.f229131i == 0) {
                    n0Var.f229131i = i17;
                }
                if (Math.abs(i17 - n0Var.f229131i) > 1) {
                    m2.j("NearbyLiveItemOnTouchEventAdapter", "handleOnScrolled hit auto play pos:" + n0Var.f229130h + " (" + n0Var.f229131i + ", " + i17 + ')', null);
                    n0Var.f229128f.invoke(Integer.valueOf(n0Var.f229130h));
                    n0Var.f229132m = true;
                } else {
                    m2.j("NearbyLiveItemOnTouchEventAdapter", "handleOnScrolled auto play pos:" + n0Var.f229130h + " (" + n0Var.f229131i + ", " + i17 + " move:" + Math.abs(i17 - n0Var.f229131i) + " threshold:1", null);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/live/play/NearbyLiveAutoPlayManager$onScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
