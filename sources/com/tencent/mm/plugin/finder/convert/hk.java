package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.ui.widget.FlowTextMixView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class hk extends ag {
    public final View Y;
    public final boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk(View itemView, xm2.j7 videoCore, com.tencent.mm.plugin.finder.feed.j8 contract, Intent intent) {
        super(videoCore, contract, false, 0, true, 4, null);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(videoCore, "videoCore");
        kotlin.jvm.internal.o.g(contract, "contract");
        kotlin.jvm.internal.o.g(intent, "intent");
        this.Y = itemView;
        this.Z = intent.getBooleanExtra("intent_hide_real_name_like", false);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void G0(c75.s0 holder, BaseFinderFeed baseFinderFeed) {
        sf2.r1 item = (sf2.r1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
    }

    @Override // com.tencent.mm.plugin.finder.convert.ag, c75.r
    /* renamed from: H1 */
    public void h(c75.s0 holder, sf2.r1 item, int i16, int i17, boolean z16, List list) throws Exception {
        View viewFindViewById;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        holder.n(R.id.c79).setOnClickListener(new ek(holder));
        if (!this.Z || (viewFindViewById = holder.itemView.findViewById(R.id.a_x)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderImmersiveVideoConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderImmersiveVideoConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // c75.r
    public View c(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        return this.Y;
    }

    @Override // com.tencent.mm.plugin.finder.convert.ag, com.tencent.mm.plugin.finder.convert.od, c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
        com.tencent.mm.plugin.finder.view.fq fqVar = com.tencent.mm.plugin.finder.view.fq.f124217f;
        com.tencent.mm.plugin.finder.view.k0 k0Var = new com.tencent.mm.plugin.finder.view.k0();
        k0Var.f124463a = recyclerView;
        finderMediaLayout.b(fqVar, k0Var);
        WeImageView weImageView = (WeImageView) holder.n(R.id.g99);
        if (weImageView != null) {
            weImageView.setFocusable(false);
            weImageView.setClickable(false);
            FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
            if (finderFullSeekBarLayout != null) {
                finderFullSeekBarLayout.J(weImageView, null, null);
            }
        }
        View viewN = holder.n(R.id.g1y);
        Context context = holder.f20431e;
        viewN.setPadding(0, 0, 0, (int) context.getResources().getDimension(R.dimen.f36506cn));
        viewN.setBackgroundResource(R.drawable.f38286uc);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.a8p);
        FlowTextMixView flowTextMixView = (FlowTextMixView) holder.itemView.findViewById(R.id.g9g);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        flowTextMixView.setMaxWidth((int) (((Activity) context).getBaseContext().getResources().getDisplayMetrics().widthPixels * 0.36f));
        gk gkVar = new gk(this, holder);
        if (kotlin.jvm.internal.o.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            gkVar.run();
        } else {
            holder.itemView.post(gkVar);
        }
        View viewN2 = holder.n(R.id.gbz);
        if (viewN2 != null) {
            if (!((Boolean) a20.f118939a.p0().p()).booleanValue()) {
                viewN2.setOnClickListener(fk.f97790d);
            }
            TextView textView2 = (TextView) viewN2.findViewById(R.id.lja);
            if (textView2 != null) {
                textView2.setTextSize(1, 12.0f);
            }
            TextView textView3 = (TextView) viewN2.findViewById(R.id.dtx);
            if (textView3 != null) {
                textView3.setTextSize(1, 12.0f);
                textView3.setText(dl2.c0.f214813a.g());
            }
            TextView textView4 = (TextView) viewN2.findViewById(R.id.msm);
            if (textView4 != null) {
                textView4.setTextSize(1, 12.0f);
            }
            TextView textView5 = (TextView) viewN2.findViewById(R.id.i1g);
            if (textView5 != null) {
                textView5.setTextSize(1, 12.0f);
            }
            TextView textView6 = (TextView) viewN2.findViewById(R.id.f43301ng3);
            if (textView6 != null) {
                textView6.setTextSize(1, 12.0f);
            }
            TextView textView7 = (TextView) viewN2.findViewById(R.id.c6s);
            if (textView7 != null) {
                textView7.setTextSize(1, 12.0f);
            }
        }
        TextView textView8 = (TextView) holder.n(R.id.f41976i44);
        if (textView8 != null) {
            textView8.setTextSize(1, 10.0f);
        }
        View viewN3 = holder.n(R.id.f43303ng5);
        if (viewN3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN3, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderImmersiveVideoConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderImmersiveVideoConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        r(holder);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void n0(c75.s0 holder, View view, BaseFinderFeed baseFinderFeed, MotionEvent motionEvent) {
        sf2.r1 item = (sf2.r1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("FinderImmersiveVideoConvert", "[onMediaLongClick] feedId=".concat(ah0.v.t(item.getItemId())), null);
        if (B(item)) {
            if ((item.h() == 4 || item.h() == 2) && !item.getIsPreview()) {
                a20 a20Var = a20.f118939a;
                if (((Number) ((o32.g) ((oh5.n) a20.f119307y8).getValue()).p()).intValue() == 1) {
                    com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98484f;
                    if (!j8Var.b0()) {
                        Context context = holder.f20431e;
                        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
                        i1Var.f198461i = j8Var.Y(item, i1Var);
                        i1Var.f198469q = j8Var.q0(item, holder);
                        ((fk2.f3) bv4.n0.c(fk2.f3.class)).ga(holder, item.getItemId(), item.getFeedObject());
                        tw4.g4 g4Var = new tw4.g4(context);
                        j8Var.Y(item, i1Var).onCreateMMMenu(g4Var);
                        if (com.tencent.mm.sdk.platformtools.x8.L0(g4Var.f367632d)) {
                            return;
                        }
                        view.performHapticFeedback(0, 2);
                        i1Var.u();
                        return;
                    }
                }
                view.performHapticFeedback(0, 2);
                h0(holder, item, view, 2);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void w(c75.s0 holder, BaseFinderFeed baseFinderFeed, int i16) {
        sf2.r1 item = (sf2.r1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
    }
}
