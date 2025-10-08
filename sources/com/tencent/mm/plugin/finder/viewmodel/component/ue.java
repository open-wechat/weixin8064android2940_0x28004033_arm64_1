package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import wq4.cr4;

/* loaded from: classes2.dex */
public final class ue extends pe implements pp2.k6 {

    /* renamed from: m, reason: collision with root package name */
    public final sf2.c f128012m;

    /* renamed from: n, reason: collision with root package name */
    public cr4 f128013n;

    /* renamed from: o, reason: collision with root package name */
    public int f128014o;

    /* renamed from: p, reason: collision with root package name */
    public final HashSet f128015p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f128012m = sf2.c.f355276e;
        this.f128014o = com.tencent.mm.ui.qg.a(getContext()).f196354a;
        this.f128015p = new HashSet();
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public View B3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.g1n);
        if (viewN != null) {
            return viewN;
        }
        ViewStub viewStub = (ViewStub) holder.n(R.id.g1o);
        return viewStub != null ? viewStub.inflate() : null;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public sf2.c C3() {
        return this.f128012m;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.pe
    public void Q3(c75.s0 holder) {
        View viewB3;
        int i16;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.Q3(holder);
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed != null && j42.w.a(baseFinderFeed)) {
            Context context = holder.f20431e;
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity == null || (viewB3 = B3(holder)) == null) {
                return;
            }
            hj2.c cVar = hj2.c.f262138a;
            int iHashCode = holder.hashCode();
            hj2.a aVar = hj2.a.f262131x;
            if (!cVar.c(iHashCode, aVar) || ((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.R().p()).booleanValue()) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBubbleUIC", "onBindView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewB3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBubbleUIC", "onBindView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LAST_REMIND_TIME_LONG_SYNC, Long.valueOf(System.currentTimeMillis()));
            TextView textView = (TextView) holder.n(R.id.kmh);
            kotlin.jvm.internal.o.d(textView);
            com.tencent.mm.ui.sj.a(textView);
            View viewN = holder.n(R.id.f42960m53);
            String string = context.getResources().getString(R.string.f2b);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewB3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBubbleUIC", "onBindView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBubbleUIC", "onBindView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            h0Var.f292782d = "";
            ah0.v.x(((y42.i0) ((oh5.n) this.f127388h).getValue()).N3(baseFinderFeed.getItemId()), mMActivity, new qe(this, textView, h0Var, viewB3, viewN, baseFinderFeed, string));
            TextView textView2 = (TextView) holder.n(R.id.mnj);
            kotlin.jvm.internal.o.d(textView2);
            com.tencent.mm.ui.sj.a(textView2);
            WeImageView weImageView = (WeImageView) holder.n(R.id.f42958m51);
            View viewN2 = holder.n(R.id.f42957m50);
            viewN2.setOnClickListener(new se(this, baseFinderFeed, holder));
            if (com.tencent.mm.plugin.finder.assist.a6.f96519a.b(baseFinderFeed)) {
                weImageView.setVisibility(0);
                textView2.setText(getContext().getResources().getString(R.string.f2c));
                viewN2.setBackgroundResource(R.drawable.f38454z7);
                textView2.setTextColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
                i16 = 8;
            } else {
                i16 = 8;
                weImageView.setVisibility(8);
                textView2.setText(getContext().getResources().getString(R.string.f48));
                textView2.setTextColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
                viewN2.setBackgroundResource(R.drawable.f38454z7);
            }
            TextView textView3 = (TextView) holder.n(R.id.m58);
            String strO = com.tencent.mm.plugin.finder.assist.w2.o(baseFinderFeed.getFeedObject().field_finderObject.getRingtone_count(), false);
            if (baseFinderFeed.getFeedObject().field_finderObject.getRingtone_count() >= 1) {
                textView3.setVisibility(0);
            } else {
                textView3.setVisibility(i16);
            }
            textView3.setTextSize(0, getContext().getResources().getDimension(R.dimen.f36600f9));
            textView3.setText(getContext().getResources().getString(R.string.f2a, strO));
            s65.a1.h(viewB3, new te(this, baseFinderFeed));
            cVar.e(holder, viewB3, aVar, false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(getContext());
        int i16 = this.f128014o;
        int i17 = pgVarA.f196354a;
        if (i17 != i16) {
            this.f128014o = i17;
            double d16 = i17 * 0.6d;
            for (View view : this.f128015p) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (O3(view) > d16) {
                    layoutParams.width = (int) d16;
                } else {
                    layoutParams.width = -2;
                }
                view.setLayoutParams(layoutParams);
                view.requestLayout();
            }
        }
    }
}
