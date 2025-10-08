package pg3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.widget.BizProfileServiceInfoDrawer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import hg3.r;
import hg3.u;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f327095d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout.LayoutParams f327096e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Window f327097f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BizProfileServiceInfoDrawer f327098g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h0 f327099h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f327100i;

    public b(Context context, FrameLayout.LayoutParams layoutParams, Window window, BizProfileServiceInfoDrawer bizProfileServiceInfoDrawer, h0 h0Var, int i16) {
        this.f327095d = context;
        this.f327096e = layoutParams;
        this.f327097f = window;
        this.f327098g = bizProfileServiceInfoDrawer;
        this.f327099h = h0Var;
        this.f327100i = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f327095d;
        int iG = nk.g(context);
        FrameLayout.LayoutParams layoutParams = this.f327096e;
        layoutParams.bottomMargin = iG;
        m2.j("MicroMsg.BizProfileServiceInfoDrawer", "[initView] bottomMargin= " + iG, null);
        View decorView = this.f327097f.getDecorView();
        o.e(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        BizProfileServiceInfoDrawer bizProfileServiceInfoDrawer = this.f327098g;
        ((FrameLayout) decorView).addView(bizProfileServiceInfoDrawer, layoutParams);
        h0 h0Var = this.f327099h;
        f fVar = (f) h0Var.f292782d;
        FrameLayout headerLayout = bizProfileServiceInfoDrawer.getHeaderLayout();
        fVar.getClass();
        o.g(headerLayout, "headerLayout");
        fVar.f327108h = headerLayout;
        View viewInflate = ad.b(context).inflate(R.layout.dpv, fVar.h().getHeaderLayout());
        View viewFindViewById = viewInflate.findViewById(R.id.ank);
        o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        fVar.f327105e = textView;
        textView.setText(context.getString(this.f327100i == 1 ? R.string.mxp : R.string.ak9));
        TextView textView2 = fVar.f327105e;
        if (textView2 == null) {
            o.o("headerTitleTv");
            throw null;
        }
        oj.o0(textView2.getPaint(), 0.8f);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.rdr);
        viewGroup.setOnClickListener(new e(fVar));
        fVar.h().k(viewGroup);
        f fVar2 = (f) h0Var.f292782d;
        RefreshLoadMoreLayout rlLayout = bizProfileServiceInfoDrawer.getCenterLayout();
        fVar2.getClass();
        o.g(rlLayout, "rlLayout");
        fVar2.f327106f = rlLayout;
        RecyclerView recyclerView = rlLayout.getRecyclerView();
        recyclerView.setHasFixedSize(true);
        k2 itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        u uVar = (u) fVar2.f327104d;
        uVar.getClass();
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        recyclerView.N(new r());
        jg3.i iVar = new jg3.i(uVar.f261505f);
        iVar.f279842e = uVar;
        recyclerView.setAdapter(iVar);
    }
}
