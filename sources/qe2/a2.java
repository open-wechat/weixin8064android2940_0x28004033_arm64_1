package qe2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.z7;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes.dex */
public final class a2 extends z7 implements View.OnClickListener {

    /* renamed from: h, reason: collision with root package name */
    public final tb2.e f336075h;

    /* renamed from: i, reason: collision with root package name */
    public final int f336076i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f336077m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f336078n;

    /* renamed from: o, reason: collision with root package name */
    public final View f336079o;

    /* renamed from: p, reason: collision with root package name */
    public final View f336080p;

    /* renamed from: q, reason: collision with root package name */
    public final LiveBottomSheetPanel f336081q;

    /* renamed from: r, reason: collision with root package name */
    public final View f336082r;

    /* renamed from: s, reason: collision with root package name */
    public final View f336083s;

    /* renamed from: t, reason: collision with root package name */
    public final RecyclerView f336084t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f336085u;

    /* renamed from: v, reason: collision with root package name */
    public final int[] f336086v;

    /* renamed from: w, reason: collision with root package name */
    public final j1 f336087w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(Context context, tb2.e eVar, int i16) {
        androidx.lifecycle.j0 j0Var;
        androidx.lifecycle.g0 g0Var;
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f336075h = eVar;
        this.f336076i = i16;
        boolean z16 = context.getResources().getConfiguration().orientation == 2;
        this.f336077m = z16;
        this.f336078n = oh5.h.a(new m1(this));
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.atv, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f336079o = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.irs);
        this.f336080p = viewFindViewById;
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) viewInflate.findViewById(R.id.irt);
        this.f336081q = liveBottomSheetPanel;
        View viewFindViewById2 = liveBottomSheetPanel.findViewById(R.id.irr);
        this.f336082r = viewFindViewById2;
        View viewFindViewById3 = liveBottomSheetPanel.findViewById(R.id.irv);
        this.f336083s = viewFindViewById3;
        TextView textView = (TextView) liveBottomSheetPanel.findViewById(R.id.irx);
        RecyclerView recyclerView = (RecyclerView) liveBottomSheetPanel.findViewById(R.id.iru);
        this.f336084t = recyclerView;
        this.f336085u = oh5.h.a(new z1(context));
        this.f336086v = new int[2];
        j1 j1Var = new j1();
        j1Var.f336194f = new u1(this, context, j1Var);
        j1Var.f336195g = new y1(j1Var, this, context);
        this.f336087w = j1Var;
        liveBottomSheetPanel.getLayoutParams().height = getDEFAULT_PANEL_HEIGHT();
        liveBottomSheetPanel.setOnVisibilityListener(new n1(this));
        recyclerView.setLayoutManager(new LinearLayoutManager(viewInflate.getContext()));
        recyclerView.setAdapter(j1Var);
        recyclerView.N(new o1(this));
        recyclerView.P(new p1(this));
        viewFindViewById.setOnClickListener(this);
        liveBottomSheetPanel.setOnClickListener(this);
        viewFindViewById3.setOnClickListener(this);
        textView.setOnClickListener(this);
        viewFindViewById2.setOnClickListener(this);
        z2 z2Var = (z2) c(z2.class);
        if (z2Var != null && (g0Var = z2Var.f336337h) != null) {
            g0Var.observe((MMActivity) context, new k1(this));
        }
        z2 z2Var2 = (z2) c(z2.class);
        if (z2Var2 != null && (j0Var = z2Var2.f336342p) != null) {
            j0Var.observe((MMActivity) context, new l1(this));
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryPanelWidget", "init sourceScene:" + i16 + " isLand:" + z16 + ", DEFAULT_PANEL_HEIGHT:" + getDEFAULT_PANEL_HEIGHT(), null);
    }

    private final int getDEFAULT_PANEL_HEIGHT() {
        return ((Number) ((oh5.n) this.f336078n).getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o55.r getPopupMenu() {
        return (o55.r) ((oh5.n) this.f336085u).getValue();
    }

    public final androidx.lifecycle.c1 c(Class bu5) {
        kotlin.jvm.internal.o.g(bu5, "bu");
        tb2.e eVar = this.f336075h;
        if (eVar != null) {
            return eVar.a(bu5);
        }
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin = getBasePlugin();
        if (basePlugin != null) {
            return basePlugin.P0(bu5);
        }
        return null;
    }

    public final void d() {
        this.f336081q.setTranslationY(0.0f);
    }

    public final tb2.e getLiveData() {
        return this.f336075h;
    }

    public final int getSourceScene() {
        return this.f336076i;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r29) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 686
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe2.a2.onClick(android.view.View):void");
    }
}
