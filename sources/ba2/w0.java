package ba2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import ea2.j;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w0 extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public final da2.b f13881h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.l f13882i;

    /* renamed from: m, reason: collision with root package name */
    public v72.t0 f13883m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f13884n;

    /* renamed from: o, reason: collision with root package name */
    public z52.h f13885o;

    /* renamed from: p, reason: collision with root package name */
    public WxRecyclerAdapter f13886p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.tencent.mm.plugin.finder.live.mic.pk.FinderLivePkGiftSelectPanelWidget$initRecyclerView$2] */
    public w0(Context context, da2.b callback, di5.l selectBlock) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(selectBlock, "selectBlock");
        this.f13881h = callback;
        this.f13882i = selectBlock;
        ArrayList arrayList = new ArrayList();
        this.f13884n = arrayList;
        v72.t0 t0Var = this.f13883m;
        if (t0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        t0Var.f379952d.setLayoutManager(new LinearLayoutManager(this.f111732d));
        n0 n0Var = new n0(new c75.s() { // from class: com.tencent.mm.plugin.finder.live.mic.pk.FinderLivePkGiftSelectPanelWidget$initRecyclerView$2
            @Override // c75.s
            public r getItemConvert(int type) {
                return new j();
            }
        }, arrayList);
        n0Var.f20416o = new o0(this);
        this.f13886p = n0Var;
        v72.t0 t0Var2 = this.f13883m;
        if (t0Var2 != null) {
            t0Var2.f379952d.setAdapter(n0Var);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public static final void w(w0 w0Var) {
        v72.t0 t0Var = w0Var.f13883m;
        if (t0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        t0Var.f379951c.setVisibility(8);
        v72.t0 t0Var2 = w0Var.f13883m;
        if (t0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        t0Var2.f379952d.setVisibility(8);
        v72.t0 t0Var3 = w0Var.f13883m;
        if (t0Var3 != null) {
            t0Var3.f379950b.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        return g();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dey;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.ljc);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.dhl;
        TextView textView = (TextView) q5.b.a(rootView, R.id.dhl);
        if (textView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) rootView;
            i16 = R.id.imn;
            ProgressBar progressBar = (ProgressBar) q5.b.a(rootView, R.id.imn);
            if (progressBar != null) {
                i16 = R.id.lqa;
                WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(rootView, R.id.lqa);
                if (wxRecyclerView != null) {
                    this.f13883m = new v72.t0(relativeLayout, textView, relativeLayout, progressBar, wxRecyclerView);
                    return;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        this.f13884n.clear();
        WxRecyclerAdapter wxRecyclerAdapter = this.f13886p;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void s() {
        a();
        this.f13882i.invoke(this.f13885o);
    }
}
