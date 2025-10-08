package hk1;

import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.LinkedHashSet;
import java.util.Set;
import pb3.t0;

/* loaded from: classes3.dex */
public final class o extends UIComponent {

    /* renamed from: d */
    public final Set f262377d;

    /* renamed from: e */
    public final jk1.g f262378e;

    /* renamed from: f */
    public View f262379f;

    /* renamed from: g */
    public View f262380g;

    /* renamed from: h */
    public TextView f262381h;

    /* renamed from: i */
    public final oh5.g f262382i;

    /* renamed from: m */
    public final oh5.g f262383m;

    /* renamed from: n */
    public final oh5.g f262384n;

    /* renamed from: o */
    public final oh5.g f262385o;

    /* renamed from: p */
    public final oh5.g f262386p;

    /* renamed from: q */
    public int f262387q;

    /* renamed from: r */
    public int f262388r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f262377d = new LinkedHashSet();
        this.f262378e = new jk1.g();
        this.f262382i = oh5.h.a(new b(this));
        this.f262383m = oh5.h.a(new n(this));
        this.f262384n = oh5.h.a(new i(activity));
        this.f262385o = oh5.h.a(new k(this, activity));
        this.f262386p = oh5.h.a(new j(this));
    }

    public final t0 B3() {
        return (t0) ((oh5.n) this.f262386p).getValue();
    }

    public final MvvmList C3() {
        return (MvvmList) ((oh5.n) this.f262385o).getValue();
    }

    public final WxRecyclerView getRecyclerView() {
        Object value = ((oh5.n) this.f262383m).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRecyclerView) value;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        this.f262378e.f280506d = C3();
        getRecyclerView().setLayoutManager((LinearLayoutManager) ((oh5.n) this.f262384n).getValue());
        getRecyclerView().setAdapter(B3());
        WxRecyclerView recyclerView = getRecyclerView();
        androidx.recyclerview.widget.z zVar = new androidx.recyclerview.widget.z();
        zVar.f7809c = 100L;
        zVar.f7810d = 150L;
        zVar.f7811e = 100L;
        recyclerView.setItemAnimator(zVar);
        getRecyclerView().setFlingSpeedFactor(80);
        B3().A = new c(this);
        this.f262379f = ad.b(getContext()).inflate(R.layout.kv, (ViewGroup) getRecyclerView(), false);
        View viewInflate = ad.b(getContext()).inflate(R.layout.kt, (ViewGroup) null, false);
        this.f262380g = viewInflate;
        TextView textView = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.lm0) : null;
        this.f262381h = textView;
        TextPaint paint = textView != null ? textView.getPaint() : null;
        if (paint != null) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        TextPaint paint2 = textView != null ? textView.getPaint() : null;
        if (paint2 != null) {
            paint2.setStrokeWidth(0.8f);
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI");
        View decorView = ((BizPCRecentReadUI) activity).getWindow().getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = ((Number) ((oh5.n) this.f262382i).getValue()).intValue();
        m2.j(d05.o.TAG, "layoutParams.topMargin = " + layoutParams.topMargin, null);
        ((ViewGroup) decorView).addView(this.f262380g, layoutParams);
        B3().E = new e(this);
        getRecyclerView().f(new g(this));
    }
}
