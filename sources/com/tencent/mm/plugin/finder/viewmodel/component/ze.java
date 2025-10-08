package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import wq4.cr4;

/* loaded from: classes2.dex */
public final class ze extends pe implements pp2.l6 {

    /* renamed from: m, reason: collision with root package name */
    public final sf2.c f128493m;

    /* renamed from: n, reason: collision with root package name */
    public cr4 f128494n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f128493m = sf2.c.f355276e;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public View B3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.g1p);
        if (viewN != null) {
            return viewN;
        }
        ViewStub viewStub = (ViewStub) holder.n(R.id.g1q);
        View viewInflate = viewStub != null ? viewStub.inflate() : null;
        if (viewInflate != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneUIC", "getContentView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneUIC", "getContentView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public sf2.c C3() {
        return this.f128493m;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.pe
    public void Q3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.Q3(holder);
        View viewB3 = B3(holder);
        if (viewB3 == null) {
            return;
        }
        Context context = holder.f20431e;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity == null) {
            return;
        }
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null) {
            return;
        }
        TextView textView = (TextView) holder.n(R.id.kmi);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        String string = context.getResources().getString(R.string.f2b);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = "";
        ah0.v.x(((y42.i0) ((oh5.n) this.f127388h).getValue()).N3(baseFinderFeed.getItemId()), mMActivity, new ve(this, textView, h0Var, string));
        cr4 cr4Var = this.f128494n;
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedRingtoneUIC", String.valueOf(cr4Var != null ? cr4Var.getString(1) : null), null);
        TextView textView2 = (TextView) holder.n(R.id.mnl);
        kotlin.jvm.internal.o.d(textView2);
        com.tencent.mm.ui.sj.a(textView2);
        View viewN = holder.n(R.id.mnk);
        textView2.setTextSize(0, getContext().getResources().getDimension(R.dimen.f36443b3));
        textView2.setOnClickListener(new xe(this, baseFinderFeed, holder, viewN, textView2));
        if (com.tencent.mm.plugin.finder.assist.a6.f96519a.b(baseFinderFeed)) {
            viewN.setBackgroundColor(getContext().getResources().getColor(R.color.a9e));
            textView2.setText(getContext().getResources().getString(R.string.f2c));
            textView2.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_3));
        } else {
            viewN.setBackgroundColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
            textView2.setText(getContext().getResources().getString(R.string.f4x));
            textView2.setTextColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        }
        TextView textView3 = (TextView) holder.n(R.id.m59);
        String strO = com.tencent.mm.plugin.finder.assist.w2.o(baseFinderFeed.getFeedObject().field_finderObject.getRingtone_count(), false);
        textView3.setTextSize(0, getContext().getResources().getDimension(R.dimen.f36600f9));
        textView3.setText(getContext().getResources().getString(R.string.f2a, strO));
        float dimension = getContext().getResources().getDimension(R.dimen.f36550dv);
        kotlin.jvm.internal.o.e(viewN, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
        ((RoundedCornerFrameLayout) viewN).b(dimension, dimension, dimension, dimension);
        viewN.invalidate();
        s65.a1.h(viewB3, new ye(this, baseFinderFeed));
    }
}
