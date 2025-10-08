package ic2;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.multistream.adapter.MultiStreamItemConvertFactory;
import com.tencent.mm.plugin.finder.live.multistream.panel.FinderLiveMultiStreamBottomPanelWidget$lifeObserver$1;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import jc2.d;
import jc2.j;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes3.dex */
public final class h extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public final gc2.a f269258h;

    /* renamed from: i, reason: collision with root package name */
    public View f269259i;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f269260m;

    /* renamed from: n, reason: collision with root package name */
    public final WxRecyclerAdapter f269261n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f269262o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f269263p;

    /* renamed from: q, reason: collision with root package name */
    public int f269264q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f269265r;

    /* renamed from: s, reason: collision with root package name */
    public final FinderLiveMultiStreamBottomPanelWidget$lifeObserver$1 f269266s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r9v10, types: [com.tencent.mm.plugin.finder.live.multistream.panel.FinderLiveMultiStreamBottomPanelWidget$lifeObserver$1] */
    public h(Context context, gc2.a service) {
        super(context, false, null, false, 14, null);
        o.g(context, "context");
        o.g(service, "service");
        this.f269258h = service;
        ArrayList arrayList = new ArrayList();
        this.f269262o = arrayList;
        this.f269263p = new ArrayList();
        oh5.g gVarA = oh5.h.a(new f(this));
        this.f269265r = oh5.h.a(new e(context, this));
        RecyclerView recyclerView = this.f269260m;
        if (recyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(new FinderStaggeredGridLayoutManager() { // from class: com.tencent.mm.plugin.finder.live.multistream.panel.FinderLiveMultiStreamBottomPanelWidget$1
            @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean supportsPredictiveItemAnimations() {
                return false;
            }
        });
        RecyclerView recyclerView2 = this.f269260m;
        if (recyclerView2 == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView2.N(new d());
        a aVar = new a(this, (MultiStreamItemConvertFactory) ((n) gVarA).getValue(), arrayList);
        this.f269261n = aVar;
        aVar.f20416o = new b(this);
        aVar.f20415n = new c(this);
        RecyclerView recyclerView3 = this.f269260m;
        if (recyclerView3 == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView3.setAdapter(aVar);
        RecyclerView recyclerView4 = this.f269260m;
        if (recyclerView4 == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView4.setHasFixedSize(true);
        this.f269266s = new x() { // from class: com.tencent.mm.plugin.finder.live.multistream.panel.FinderLiveMultiStreamBottomPanelWidget$lifeObserver$1
            @l0(m.ON_PAUSE)
            public final void onPause() {
                j jVarW = this.f105877d.w();
                HashSet hashSet = jVarW.f279111f;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    jVarW.e((d) it.next());
                }
                hashSet.clear();
            }

            @l0(m.ON_RESUME)
            public final void onResume() {
                j jVarW = this.f105877d.w();
                jVarW.getClass();
                m2.j("MultiStreamAutoPlay", "checkAutoPlay", null);
                q3 q3Var = jVarW.f279114i;
                Runnable runnable = jVarW.f279115j;
                q3Var.removeCallbacks(runnable);
                q3Var.postDelayed(runnable, 0L);
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.avu;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.f47591dz3);
        o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        o.g(rootView, "rootView");
        this.f269259i = rootView;
        View viewFindViewById = rootView.findViewById(R.id.kor);
        o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f269260m = recyclerView;
        recyclerView.setNestedScrollingEnabled(false);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        androidx.lifecycle.o lifecycle;
        j jVarW = w();
        HashSet hashSet = jVarW.f279111f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            jVarW.e((jc2.d) it.next());
        }
        hashSet.clear();
        Context context = this.f111732d;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null && (lifecycle = mMActivity.getLifecycle()) != null) {
            lifecycle.c(this.f269266s);
        }
        RecyclerView recyclerView = this.f269260m;
        if (recyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView.setAdapter(this.f269261n);
        x(this.f269264q);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        super.u();
        v.T(300L, new g(this));
    }

    public final j w() {
        return (j) ((n) this.f269265r).getValue();
    }

    public final void x(int i16) {
        if (i16 % 2 != 0) {
            i16--;
        }
        RecyclerView recyclerView = this.f269260m;
        if (recyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/multistream/panel/FinderLiveMultiStreamBottomPanelWidget", "scrollToPosition", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/multistream/panel/FinderLiveMultiStreamBottomPanelWidget", "scrollToPosition", "(I)V", "Undefined", "scrollToPosition", "(I)V");
    }
}
