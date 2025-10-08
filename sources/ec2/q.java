package ec2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamViewLayout;
import com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamWidget$liveLayoutManager$1;
import com.tencent.mm.plugin.finder.live.multistream.MultiStreamRecyclerView;
import com.tencent.mm.plugin.finder.live.plugin.fy;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager;
import com.tencent.mm.plugin.finder.ui.i6;
import com.tencent.mm.sdk.platformtools.m2;
import ec2.q;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import xh0.t;
import zd2.v0;
import zd2.w;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final gc2.a f220429a;

    /* renamed from: b, reason: collision with root package name */
    public final MultiStreamRecyclerView f220430b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f220431c;

    /* renamed from: d, reason: collision with root package name */
    public final b f220432d;

    /* renamed from: e, reason: collision with root package name */
    public final FinderLiveMultiStreamWidget$liveLayoutManager$1 f220433e;

    /* renamed from: f, reason: collision with root package name */
    public int f220434f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f220435g;

    /* renamed from: h, reason: collision with root package name */
    public int f220436h;

    /* renamed from: i, reason: collision with root package name */
    public int f220437i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f220438j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f220439k;

    /* renamed from: l, reason: collision with root package name */
    public String f220440l;

    /* renamed from: m, reason: collision with root package name */
    public int f220441m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f220442n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f220443o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView$LayoutManager, com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamWidget$liveLayoutManager$1, com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager] */
    public q(ViewGroup root, gc2.a service) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(service, "service");
        this.f220429a = service;
        MultiStreamRecyclerView multiStreamRecyclerView = (MultiStreamRecyclerView) root.findViewById(R.id.ig6);
        this.f220430b = multiStreamRecyclerView;
        LinkedList linkedList = new LinkedList();
        this.f220431c = linkedList;
        b bVar = new b(linkedList, service);
        this.f220432d = bVar;
        final Context context = root.getContext();
        ?? r66 = new FinderLiveLayoutManager(context) { // from class: com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamWidget$liveLayoutManager$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, 0, false);
                o.d(context);
            }

            @Override // com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            /* renamed from: canScrollHorizontally */
            public boolean getF92972n() {
                q qVar = this.F;
                if (!qVar.f220439k) {
                    return false;
                }
                fy fyVar = (fy) qVar.f220429a;
                return !((w) fyVar.P0(w.class)).B3() && !((v0) fyVar.P0(v0.class)).d5();
            }
        };
        this.f220433e = r66;
        oh5.g gVarA = oh5.h.a(p.f220428d);
        this.f220434f = -1;
        this.f220436h = -1;
        this.f220437i = -1;
        this.f220440l = "";
        this.f220442n = true;
        multiStreamRecyclerView.setLayoutManager(r66);
        r66.f109629z = new k(this);
        r66.A = new l(this);
        ((i6) ((oh5.n) gVarA).getValue()).b(multiStreamRecyclerView);
        multiStreamRecyclerView.setHasFixedSize(true);
        FinderRecyclerView.h1(multiStreamRecyclerView, r66, null, 2, null);
        multiStreamRecyclerView.setPageChangeListener(new m(this));
        multiStreamRecyclerView.setRecyclerClick(new n(this));
        multiStreamRecyclerView.setRecyclerDoubleClick(new o(this));
        multiStreamRecyclerView.setAdapter(bVar);
    }

    public static final void a(q qVar, int i16) {
        int iC = qVar.c(i16);
        View viewFindViewByPosition = qVar.f220433e.findViewByPosition(i16);
        if (viewFindViewByPosition == null) {
            return;
        }
        FinderLiveMultiStreamViewLayout finderLiveMultiStreamViewLayout = viewFindViewByPosition instanceof FinderLiveMultiStreamViewLayout ? (FinderLiveMultiStreamViewLayout) viewFindViewByPosition : null;
        if (finderLiveMultiStreamViewLayout != null) {
            m2.j(finderLiveMultiStreamViewLayout.f105863d, "startPreload " + finderLiveMultiStreamViewLayout.f105866g + " lastPlayer: " + finderLiveMultiStreamViewLayout.f105868i, null);
            finderLiveMultiStreamViewLayout.d(true);
            xh0.w wVar = finderLiveMultiStreamViewLayout.f105868i;
            if (wVar != null) {
                xh0.w.s(wVar, true, false, false, 6, null);
            }
            finderLiveMultiStreamViewLayout.e();
            xh0.w wVar2 = finderLiveMultiStreamViewLayout.f105868i;
            if (wVar2 != null) {
                ((t) wVar2).D(true);
            }
        }
        qVar.f220435g = true;
        m2.j("MultiStreamWidget", "pre startPlay pos = " + iC, null);
    }

    public static final void b(q qVar, int i16) {
        int iC = qVar.c(i16);
        hc2.b bVarV = qVar.f220432d.v(iC);
        if (bVarV == null) {
            return;
        }
        m2.j("MultiStreamWidget", "pre stopPlay pos = " + iC + " position: " + i16, null);
        HashMap map = d.f220409a;
        StringBuilder sb6 = new StringBuilder("stopPlayer: ");
        sb6.append(bVarV);
        m2.j("MultiStreamPlayerManager", sb6.toString(), null);
        xh0.w wVar = (xh0.w) d.f220409a.get(bVarV.a());
        if (wVar != null) {
            xh0.w.s(wVar, false, false, false, 6, null);
        }
    }

    public final int c(int i16) {
        int size = this.f220431c.size();
        if (size == 0) {
            return i16;
        }
        int i17 = i16 % size;
        if (i17 >= size) {
            return size - 1;
        }
        if (i17 < 0) {
            return 0;
        }
        return i17;
    }
}
