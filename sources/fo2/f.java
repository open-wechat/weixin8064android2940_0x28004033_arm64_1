package fo2;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import com.tencent.mm.plugin.finder.view.k0;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class f implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f232335d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderImageBanner f232336e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f232337f;

    public f(FinderImageBanner finderImageBanner, k0 k0Var) {
        this.f232336e = finderImageBanner;
        this.f232337f = k0Var;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v16, MotionEvent event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/image/FinderImageBanner$init$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        o.g(v16, "v");
        o.g(event, "event");
        int action = event.getAction();
        k0 k0Var = this.f232337f;
        FinderImageBanner finderImageBanner = this.f232336e;
        if (action == 0) {
            this.f232335d = finderImageBanner.f124380y;
            finderImageBanner.l();
            RecyclerView recyclerView = k0Var.f124463a;
            if (recyclerView == null) {
                o.o("recyclerView");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null && (layoutManager instanceof FinderLinearLayoutManager)) {
                ((FinderLinearLayoutManager) layoutManager).C = false;
            }
        } else if (event.getAction() == 1 || event.getAction() == 3) {
            if (this.f232335d) {
                finderImageBanner.k();
            } else {
                finderImageBanner.l();
            }
            RecyclerView recyclerView2 = k0Var.f124463a;
            if (recyclerView2 == null) {
                o.o("recyclerView");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
            if (layoutManager2 != null && (layoutManager2 instanceof FinderLinearLayoutManager)) {
                ((FinderLinearLayoutManager) layoutManager2).C = true;
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/view/image/FinderImageBanner$init$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
