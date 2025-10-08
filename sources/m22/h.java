package m22;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.c2;
import bv4.n0;
import com.tencent.mm.plugin.finder.profile.FlowLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import ph5.b1;
import ph5.c1;

/* loaded from: classes2.dex */
public final class h extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f302055d;

    /* renamed from: e, reason: collision with root package name */
    public a f302056e;

    /* renamed from: f, reason: collision with root package name */
    public WxRecyclerView f302057f;

    /* renamed from: g, reason: collision with root package name */
    public WxRecyclerAdapter f302058g;

    /* renamed from: h, reason: collision with root package name */
    public WxRecyclerAdapter f302059h;

    /* renamed from: i, reason: collision with root package name */
    public FlowLayoutManager f302060i;

    /* renamed from: m, reason: collision with root package name */
    public WxRecyclerView f302061m;

    /* renamed from: n, reason: collision with root package name */
    public int f302062n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f302063o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Activity context) {
        super(context);
        o.g(context, "context");
        this.f302055d = context;
    }

    public static final void a(h hVar, boolean z16, boolean z17) {
        hVar.getClass();
        String str = z16 ? "view_clk" : "view_exp";
        Map mapD = b1.d(new l("click_expand_type", Integer.valueOf(z17 ? 1 : 0)));
        q22.e eVar = q22.e.f332550a;
        Activity activity = hVar.f302055d;
        ((kq1.a) ((v) n0.c(v.class))).yc("poi_label_expand", str, c1.l(eVar.a(activity, activity.getIntent()), mapD), 29572);
    }

    public final void b() {
        c2 adapter;
        m2.j("Finder.FinderPoiFilterView", "refresh", null);
        FlowLayoutManager flowLayoutManager = this.f302060i;
        if (flowLayoutManager != null) {
            flowLayoutManager.f116384q = true;
        }
        WxRecyclerView wxRecyclerView = this.f302057f;
        if (wxRecyclerView != null && (adapter = wxRecyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        WxRecyclerView wxRecyclerView2 = this.f302057f;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.post(new c(this));
        }
    }

    public final void c(int i16, int i17, float f16, float f17) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i16, i17);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new g(this));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f302061m, "alpha", f16, f17);
        objectAnimatorOfFloat.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfInt).with(objectAnimatorOfFloat);
        animatorSet.start();
    }

    public final WxRecyclerAdapter<l22.f> getAdapter() {
        return this.f302058g;
    }

    @Override // android.view.View
    public final Activity getContext() {
        return this.f302055d;
    }

    public final WxRecyclerAdapter<l22.f> getFoldAdapter() {
        return this.f302059h;
    }

    public final int getFoldHeight() {
        return this.f302062n;
    }

    public final WxRecyclerView getFoldRecyclerView() {
        return this.f302061m;
    }

    public final androidx.recyclerview.widget.m2 getItemDecoration() {
        return new b();
    }

    public final FlowLayoutManager getLayoutManager() {
        return this.f302060i;
    }

    public final a getPresenter() {
        return this.f302056e;
    }

    public final WxRecyclerView getRecyclerView() {
        return this.f302057f;
    }

    public final void setAdapter(WxRecyclerAdapter<l22.f> wxRecyclerAdapter) {
        this.f302058g = wxRecyclerAdapter;
    }

    public final void setFold(boolean z16) {
        this.f302063o = z16;
    }

    public final void setFoldAdapter(WxRecyclerAdapter<l22.f> wxRecyclerAdapter) {
        this.f302059h = wxRecyclerAdapter;
    }

    public final void setFoldHeight(int i16) {
        this.f302062n = i16;
    }

    public final void setFoldRecyclerView(WxRecyclerView wxRecyclerView) {
        this.f302061m = wxRecyclerView;
    }

    public final void setLayoutManager(FlowLayoutManager flowLayoutManager) {
        this.f302060i = flowLayoutManager;
    }

    public final void setPresenter(a aVar) {
        this.f302056e = aVar;
    }

    public final void setRecyclerView(WxRecyclerView wxRecyclerView) {
        this.f302057f = wxRecyclerView;
    }
}
