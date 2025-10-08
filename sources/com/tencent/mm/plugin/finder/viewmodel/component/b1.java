package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.FlowTextMixView;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class b1 extends ha0 implements pp2.u4 {

    /* renamed from: n */
    public static final oh5.g f125801n;

    /* renamed from: e */
    public final sf2.c f125802e;

    /* renamed from: f */
    public final HashMap f125803f;

    /* renamed from: g */
    public x0 f125804g;

    /* renamed from: h */
    public kotlinx.coroutines.q2 f125805h;

    /* renamed from: i */
    public BaseFinderFeed f125806i;

    /* renamed from: m */
    public di5.l f125807m;

    static {
        new v0(null);
        f125801n = oh5.h.a(u0.f127957d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125802e = sf2.c.f355281m;
        this.f125803f = new HashMap();
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public View B3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public sf2.c C3() {
        return this.f125802e;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void D3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderAccountUpdateInfoUIC", "hide", null);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public boolean I3(c75.s0 holder, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        return (baseFinderFeed == null || baseFinderFeed.getHasShowAccountUpdateInfo() || !P3(holder, baseFinderFeed, null)) ? false : true;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public boolean K3(sf2.c type) {
        kotlin.jvm.internal.o.g(type, "type");
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void L3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        kotlinx.coroutines.q2 q2VarD = null;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null) {
            return;
        }
        BaseFinderFeed baseFinderFeed2 = this.f125806i;
        if (baseFinderFeed2 != null && baseFinderFeed2.getItemId() == baseFinderFeed.getItemId()) {
            if (holder.f20430d == null) {
                holder.h();
            }
            kotlinx.coroutines.q2 q2Var = this.f125805h;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            kotlinx.coroutines.x0 x0Var = holder.f20430d;
            if (x0Var != null) {
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                q2VarD = kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new z0(null, baseFinderFeed, this, holder, null), 2, null);
            }
            this.f125805h = q2VarD;
        }
    }

    public final void O3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (Q3(holder)) {
            Object obj = holder.f20435i;
            BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
            StringBuilder sb6 = new StringBuilder("hideAccountUpdateInfoTips ");
            sb6.append(baseFinderFeed != null ? j42.w.h(baseFinderFeed, false, 1, null) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderAccountUpdateInfoUIC", sb6.toString(), null);
            View viewFindViewById = holder.itemView.findViewById(R.id.a8p);
            if (!(viewFindViewById instanceof TextView)) {
                viewFindViewById = null;
            }
            TextView textView = (TextView) viewFindViewById;
            if (textView != null) {
                textView.setMaxLines(getContext().getResources().getInteger(R.integer.x));
            }
            View viewFindViewById2 = holder.itemView.findViewById(R.id.g9g);
            if (!(viewFindViewById2 instanceof FlowTextMixView)) {
                viewFindViewById2 = null;
            }
            FlowTextMixView flowTextMixView = (FlowTextMixView) viewFindViewById2;
            if (flowTextMixView != null) {
                flowTextMixView.setOneLineMode(false);
            }
            View viewFindViewById3 = holder.itemView.findViewById(R.id.ggt);
            if (!(viewFindViewById3 instanceof TextView)) {
                viewFindViewById3 = null;
            }
            TextView textView2 = (TextView) viewFindViewById3;
            if (textView2 != null) {
                textView2.setVisibility(8);
                textView2.setTag(R.id.svl, Boolean.FALSE);
            }
            di5.l lVar = this.f125807m;
            if (lVar != null) {
                lVar.invoke(holder);
            }
            View viewFindViewById4 = holder.itemView.findViewById(R.id.dz5);
            FrameLayout frameLayout = (FrameLayout) (viewFindViewById4 instanceof FrameLayout ? viewFindViewById4 : null);
            if (frameLayout != null) {
                frameLayout.requestLayout();
                frameLayout.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean P3(c75.s0 r17, com.tencent.mm.plugin.finder.model.BaseFinderFeed r18, wq4.na r19) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.b1.P3(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, wq4.na):boolean");
    }

    public final boolean Q3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewFindViewById = holder.itemView.findViewById(R.id.ggt);
        if (!(viewFindViewById instanceof TextView)) {
            viewFindViewById = null;
        }
        TextView textView = (TextView) viewFindViewById;
        if (textView != null && textView.getVisibility() == 0) {
            Object tag = textView != null ? textView.getTag(R.id.svl) : null;
            if (kotlin.jvm.internal.o.b(tag instanceof Boolean ? (Boolean) tag : null, Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    public final void R3(BaseFinderFeed feed, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        androidx.lifecycle.j0 j0VarD3 = ((y42.i0) d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class)).D3(feed.getItemId());
        a1 a1Var = new a1(feed);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ah0.v.x(j0VarD3, (MMActivity) context, a1Var);
        this.f125803f.put(Integer.valueOf(holder.hashCode()), a1Var);
    }
}
