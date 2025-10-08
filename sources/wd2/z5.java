package wd2;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderLiveScrollSquareStatusEvent;
import com.tencent.mm.autogen.events.FinderLiveSquareStatusEvent;
import com.tencent.mm.plugin.finder.live.plugin.dl0;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.component.UIComponent;
import dl.ub;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class z5 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f391209d;

    /* renamed from: e, reason: collision with root package name */
    public RecyclerView f391210e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.viewmodel.f3 f391211f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f391212g;

    /* renamed from: h, reason: collision with root package name */
    public dl0 f391213h;

    /* renamed from: i, reason: collision with root package name */
    public List f391214i;

    /* renamed from: m, reason: collision with root package name */
    public IListener f391215m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f391216n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f391217o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f391209d = "FinderLiveVisitorEndPageUIC";
        this.f391211f = new com.tencent.mm.plugin.finder.live.viewmodel.f3();
        this.f391212g = oh5.h.a(y5.f391199d);
        this.f391217o = true;
    }

    public final sf2.s2 B3() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((u5) zVar.a((AppCompatActivity) context).a(u5.class)).f391123e;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.dtj;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.ru6);
        com.tencent.mm.plugin.finder.live.viewmodel.f3 f3Var = this.f391211f;
        recyclerView.setAdapter(f3Var);
        FinderLiveLayoutManager finderLiveLayoutManager = new FinderLiveLayoutManager(getContext(), 1, false);
        finderLiveLayoutManager.f109629z = new v5(this);
        recyclerView.setLayoutManager(finderLiveLayoutManager);
        Activity context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.b0l, (ViewGroup) null, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        List listK = ph5.c0.k(new com.tencent.mm.plugin.finder.live.viewmodel.d3(0, new t5((AppCompatActivity) context, viewInflate), null, 4, null));
        this.f391214i = listK;
        f3Var.getClass();
        f3Var.f110641d = listK;
        f3Var.notifyDataSetChanged();
        recyclerView.N(new w5());
        this.f391210e = recyclerView;
        ((com.tencent.mm.plugin.finder.ui.i6) ((oh5.n) this.f391212g).getValue()).b(this.f391210e);
        this.f391217o = getIntent().getBooleanExtra("nearby_live_jump_live_end_page_need_animation_key", true);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f391209d, "destryo, curpage = " + this.f391213h, null);
        dl0 dl0Var = this.f391213h;
        if (dl0Var != null) {
            dl0Var.e();
        }
        IListener iListener = this.f391215m;
        if (iListener != null) {
            iListener.dead();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        if (this.f391216n) {
            FinderLiveSquareStatusEvent finderLiveSquareStatusEvent = new FinderLiveSquareStatusEvent();
            finderLiveSquareStatusEvent.f51639g.f214568a = 5L;
            finderLiveSquareStatusEvent.e();
        } else {
            FinderLiveScrollSquareStatusEvent finderLiveScrollSquareStatusEvent = new FinderLiveScrollSquareStatusEvent();
            ub ubVar = finderLiveScrollSquareStatusEvent.f51636g;
            ubVar.f214231a = 2L;
            ubVar.f214232b = true;
            finderLiveScrollSquareStatusEvent.e();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        dl0 dl0Var = this.f391213h;
        if (dl0Var != null) {
            dl0Var.c();
        }
        yc2.z0.a(yc2.z0.f434729a, String.valueOf(hashCode()), null, 2, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        dl0 dl0Var = this.f391213h;
        if (dl0Var != null) {
            dl0Var.d();
        }
        yc2.z0.a(yc2.z0.f434729a, String.valueOf(hashCode()), null, 2, null);
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        String strValueOf = String.valueOf(hashCode());
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        p0Var.qc(strValueOf, ((u5) zVar.a((AppCompatActivity) context).a(u5.class)).f391123e.f355588m.getLong(0));
    }
}
