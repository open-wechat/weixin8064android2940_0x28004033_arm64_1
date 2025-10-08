package ub4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.plugin.caption.EditorCaptionLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import j61.g2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.vp;

/* loaded from: classes7.dex */
public final class g1 extends LinearLayout {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f371904J = 0;
    public final List A;
    public di5.a B;
    public di5.l C;
    public di5.l D;
    public di5.p E;
    public di5.p F;
    public di5.a G;
    public final List H;
    public boolean I;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f371905d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f371906e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f371907f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f371908g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f371909h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f371910i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f371911m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f371912n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f371913o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f371914p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f371915q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f371916r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f371917s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f371918t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f371919u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f371920v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f371921w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f371922x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f371923y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f371924z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f371905d = oh5.h.a(new m0(this));
        this.f371906e = oh5.h.a(new p0(this));
        this.f371907f = oh5.h.a(new n0(this));
        this.f371908g = oh5.h.a(new y0(this));
        this.f371909h = oh5.h.a(new a1(this));
        this.f371910i = oh5.h.a(new z0(this));
        this.f371911m = oh5.h.a(new o0(this));
        this.f371912n = oh5.h.a(new l0(this));
        this.f371913o = oh5.h.a(new x0(this));
        this.f371914p = oh5.h.a(new f1(this));
        this.f371915q = oh5.h.a(new e1(this));
        this.f371916r = oh5.h.a(new b1(this));
        this.f371917s = oh5.h.a(new d1(this));
        this.f371918t = oh5.h.a(new c1(this));
        this.f371919u = oh5.h.a(new r0(this));
        this.f371920v = oh5.h.a(new q0(this));
        this.f371921w = oh5.h.a(new u0(this));
        this.f371922x = oh5.h.a(new v0(this));
        this.f371923y = oh5.h.a(new s0(this));
        this.f371924z = oh5.h.a(new w0(this));
        this.A = ph5.c0.i(new k0(this, 0, context), new k0(this, 1, context));
        this.H = ph5.c0.k(0, 0);
        LayoutInflater.from(context).inflate(R.layout.a5s, (ViewGroup) this, true);
        setBackgroundResource(R.drawable.f37708f8);
        setOrientation(1);
        getContentLayout().setVisibility(4);
        getEmptyLayout().setVisibility(0);
        getCaptionTab().setOnClickListener(new a0(this));
        getRecordCaptionTab().setOnClickListener(new b0(this));
        findViewById(R.id.f40233b61).setOnClickListener(new c0(this));
        findViewById(R.id.oio).setOnClickListener(new d0(this));
        findViewById(R.id.bxp).setOnClickListener(new e0(this));
        getRecordTransBtn().setOnClickListener(new f0(this));
        getClearRecordBtn().setOnClickListener(new g0(this));
        for (int i16 = 0; i16 < 2; i16++) {
            getCaptionViews().get(i16).setLayoutManager(new EditorCaptionLayoutManager(context, 1));
            getCaptionViews().get(i16).setAdapter((c2) this.A.get(i16));
            getCaptionViews().get(i16).f(new h0(this, i16));
        }
    }

    public static final boolean f(g1 g1Var, int i16, View view) {
        if (view == null) {
            g1Var.getClass();
            return false;
        }
        int top = (g1Var.getCaptionViews().get(i16).getTop() + g1Var.getCaptionViews().get(i16).getBottom()) / 2;
        return top < view.getBottom() && view.getTop() <= top;
    }

    public static final void g(g1 g1Var, int i16) {
        RecyclerView.LayoutManager layoutManager = g1Var.getCaptionViews().get(i16).getLayoutManager();
        if (layoutManager != null) {
            layoutManager.smoothScrollToPosition(g1Var.getCaptionViews().get(i16), new e3(), ((Number) g1Var.H.get(i16)).intValue());
        }
    }

    private final ViewGroup getCaptionPanel() {
        return (ViewGroup) ((oh5.n) this.f371912n).getValue();
    }

    private final ViewGroup getCaptionTab() {
        return (ViewGroup) ((oh5.n) this.f371905d).getValue();
    }

    private final View getCaptionTabIndicator() {
        return (View) ((oh5.n) this.f371907f).getValue();
    }

    private final View getCaptionTabSpace() {
        return (View) ((oh5.n) this.f371911m).getValue();
    }

    private final TextView getCaptionTabText() {
        return (TextView) ((oh5.n) this.f371906e).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RecyclerView> getCaptionViews() {
        return (List) ((oh5.n) this.f371920v).getValue();
    }

    private final ViewGroup getClearRecordBtn() {
        return (ViewGroup) ((oh5.n) this.f371919u).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getContentLayout() {
        return (LinearLayout) ((oh5.n) this.f371923y).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getEmptyLayout() {
        return (LinearLayout) ((oh5.n) this.f371921w).getValue();
    }

    private final TextView getEmptyTipTxt() {
        return (TextView) ((oh5.n) this.f371922x).getValue();
    }

    private final View getLoadingView() {
        return (View) ((oh5.n) this.f371924z).getValue();
    }

    private final ViewGroup getRecordCaptionPanel() {
        return (ViewGroup) ((oh5.n) this.f371913o).getValue();
    }

    private final ViewGroup getRecordCaptionTab() {
        return (ViewGroup) ((oh5.n) this.f371908g).getValue();
    }

    private final View getRecordCaptionTabIndicator() {
        return (View) ((oh5.n) this.f371910i).getValue();
    }

    private final TextView getRecordCaptionTabText() {
        return (TextView) ((oh5.n) this.f371909h).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewGroup getRecordContentLayout() {
        return (ViewGroup) ((oh5.n) this.f371916r).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewGroup getRecordEmptyLayout() {
        return (ViewGroup) ((oh5.n) this.f371918t).getValue();
    }

    private final View getRecordLoadingView() {
        return (View) ((oh5.n) this.f371917s).getValue();
    }

    private final TextView getRecordTransBtn() {
        return (TextView) ((oh5.n) this.f371915q).getValue();
    }

    private final TextView getTransBtn() {
        return (TextView) ((oh5.n) this.f371914p).getValue();
    }

    public static final void h(g1 g1Var, int i16) {
        g1Var.getClass();
        if (i16 == 0) {
            View captionTabIndicator = g1Var.getCaptionTabIndicator();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(captionTabIndicator, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", g2.NAME, "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            captionTabIndicator.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(captionTabIndicator, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", g2.NAME, "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View recordCaptionTabIndicator = g1Var.getRecordCaptionTabIndicator();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(recordCaptionTabIndicator, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", g2.NAME, "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            recordCaptionTabIndicator.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recordCaptionTabIndicator, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", g2.NAME, "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            g1Var.getCaptionTabText().setTextColor(g1Var.getContext().getResources().getColor(R.color.f36366ab0));
            g1Var.getRecordCaptionTabText().setTextColor(g1Var.getContext().getResources().getColor(R.color.f36367ab1));
            g1Var.getCaptionPanel().setVisibility(0);
            g1Var.getRecordCaptionPanel().setVisibility(8);
            return;
        }
        View captionTabIndicator2 = g1Var.getCaptionTabIndicator();
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(captionTabIndicator2, arrayList3.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", g2.NAME, "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        captionTabIndicator2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(captionTabIndicator2, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", g2.NAME, "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View recordCaptionTabIndicator2 = g1Var.getRecordCaptionTabIndicator();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(recordCaptionTabIndicator2, arrayList4.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", g2.NAME, "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        recordCaptionTabIndicator2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(recordCaptionTabIndicator2, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", g2.NAME, "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        g1Var.getCaptionTabText().setTextColor(g1Var.getContext().getResources().getColor(R.color.f36367ab1));
        g1Var.getRecordCaptionTabText().setTextColor(g1Var.getContext().getResources().getColor(R.color.f36366ab0));
        g1Var.getCaptionPanel().setVisibility(8);
        g1Var.getRecordCaptionPanel().setVisibility(0);
    }

    public final di5.p getClearTransListener() {
        return this.E;
    }

    public final di5.a getDismissListener() {
        return this.G;
    }

    public final di5.p getItemClickListener() {
        return this.F;
    }

    public final di5.l getStartTransListener() {
        return this.D;
    }

    public final di5.a getVideoPauseListener() {
        return this.B;
    }

    public final di5.l getVideoSeekListener() {
        return this.C;
    }

    public final void i(int i16, String str) {
        List list = this.A;
        ((k0) list.get(i16)).f371944f.clear();
        ((k0) list.get(i16)).notifyDataSetChanged();
        if (i16 == 0) {
            View loadingView = getLoadingView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(loadingView, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "clearCaption", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            loadingView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(loadingView, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "clearCaption", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getContentLayout().setVisibility(4);
            getEmptyLayout().setVisibility(0);
        } else {
            View recordLoadingView = getRecordLoadingView();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(recordLoadingView, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "clearCaption", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            recordLoadingView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recordLoadingView, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "clearCaption", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getRecordContentLayout().setVisibility(4);
            getRecordEmptyLayout().setVisibility(0);
        }
        if (str != null) {
            getEmptyTipTxt().setText(str);
        }
        di5.p pVar = this.E;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(i16), Boolean.valueOf(getEmptyLayout().getVisibility() == 4 || getRecordEmptyLayout().getVisibility() == 4));
        }
    }

    public final void j(int i16, long j16) {
        boolean z16;
        if (this.I) {
            return;
        }
        List list = this.A;
        if (((k0) list.get(i16)).f371944f.isEmpty()) {
            return;
        }
        List list2 = this.H;
        int iIntValue = ((Number) list2.get(i16)).intValue();
        if (((Number) list2.get(i16)).intValue() >= ((k0) list.get(i16)).f371944f.size()) {
            m2.j("MicroMsg.EditorTextCaptionView", "maybe clear captionItems", null);
            list2.set(i16, Integer.valueOf(((k0) list.get(i16)).f371944f.size() - 1));
        }
        if (((vp) ((k0) list.get(i16)).f371944f.get(((Number) list2.get(i16)).intValue())).f412713e > j16) {
            list2.set(i16, 0);
            z16 = true;
        } else {
            z16 = false;
        }
        while (((vp) ((k0) list.get(i16)).f371944f.get(((Number) list2.get(i16)).intValue())).f412714f < j16) {
            list2.set(i16, Integer.valueOf(((Number) list2.get(i16)).intValue() + 1));
        }
        ((k0) list.get(i16)).f371945g = ((Number) list2.get(i16)).intValue();
        if (z16) {
            RecyclerView recyclerView = getCaptionViews().get(i16);
            int iIntValue2 = ((Number) list2.get(i16)).intValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iIntValue2));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "time2Pos", "(IJ)I", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "time2Pos", "(IJ)I", "Undefined", "scrollToPosition", "(I)V");
        }
        ((Number) list2.get(i16)).intValue();
        RecyclerView.LayoutManager layoutManager = getCaptionViews().get(i16).getLayoutManager();
        if (layoutManager != null) {
            layoutManager.smoothScrollToPosition(getCaptionViews().get(i16), new e3(), ((Number) list2.get(i16)).intValue());
            ((k0) list.get(i16)).w(layoutManager.findViewByPosition(iIntValue));
            ((k0) list.get(i16)).v(layoutManager.findViewByPosition(((Number) list2.get(i16)).intValue()), null);
        }
    }

    public final void k(int i16) {
        if (i16 == 0) {
            View loadingView = getLoadingView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(loadingView, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "showCaption", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            loadingView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(loadingView, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "showCaption", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getEmptyLayout().setVisibility(4);
            getContentLayout().setVisibility(0);
            return;
        }
        View recordLoadingView = getRecordLoadingView();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(recordLoadingView, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "showCaption", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        recordLoadingView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recordLoadingView, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "showCaption", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getRecordEmptyLayout().setVisibility(4);
        getRecordContentLayout().setVisibility(0);
    }

    public final void l(int i16) {
        if (i16 == 0) {
            View loadingView = getLoadingView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(loadingView, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "showLoading", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            loadingView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(loadingView, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "showLoading", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getContentLayout().setVisibility(4);
            getEmptyLayout().setVisibility(4);
            return;
        }
        View recordLoadingView = getRecordLoadingView();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(recordLoadingView, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "showLoading", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        recordLoadingView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recordLoadingView, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView", "showLoading", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getRecordContentLayout().setVisibility(4);
        getRecordEmptyLayout().setVisibility(4);
    }

    public final void m(int i16, vp transResult) {
        kotlin.jvm.internal.o.g(transResult, "transResult");
        List list = this.A;
        int i17 = 0;
        for (Object obj : ((k0) list.get(i16)).f371944f) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            vp vpVar = (vp) obj;
            if (vpVar.f412716h == transResult.f412716h) {
                vpVar.f412712d = transResult.f412712d;
                ((k0) list.get(i16)).notifyItemChanged(i17);
                return;
            }
            i17 = i18;
        }
    }

    public final void setClearTransListener(di5.p pVar) {
        this.E = pVar;
    }

    public final void setDismissListener(di5.a aVar) {
        this.G = aVar;
    }

    public final void setItemClickListener(di5.p pVar) {
        this.F = pVar;
    }

    public final void setStartTransListener(di5.l lVar) {
        this.D = lVar;
    }

    public final void setVideoPauseListener(di5.a aVar) {
        this.B = aVar;
    }

    public final void setVideoSeekListener(di5.l lVar) {
        this.C = lVar;
    }
}
