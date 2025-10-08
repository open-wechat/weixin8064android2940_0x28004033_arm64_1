package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011B#\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0010\u0010\u0014R*\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveTaskStageItemView;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/plugin/finder/live/view/mc;", "Lcom/tencent/mm/plugin/finder/live/view/lc;", "value", "m", "Lcom/tencent/mm/plugin/finder/live/view/lc;", "getStatus", "()Lcom/tencent/mm/plugin/finder/live/view/lc;", "setStatus", "(Lcom/tencent/mm/plugin/finder/live/view/lc;)V", "status", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveTaskStageItemView extends FrameLayout implements mc {

    /* renamed from: d, reason: collision with root package name */
    public View f109734d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f109735e;

    /* renamed from: f, reason: collision with root package name */
    public View f109736f;

    /* renamed from: g, reason: collision with root package name */
    public View f109737g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f109738h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f109739i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public lc status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveTaskStageItemView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.status = lc.f110105e;
        a(context);
    }

    public final void a(Context context) {
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.dth, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f109734d = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.f42046rv2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f109735e = textView;
        oj.n0(textView.getPaint());
        View view = this.f109734d;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.ruy);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f109736f = viewFindViewById2;
        View view2 = this.f109734d;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.ruz);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109737g = viewFindViewById3;
        View view3 = this.f109734d;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById4 = view3.findViewById(R.id.f42044rv0);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f109738h = (TextView) viewFindViewById4;
        View view4 = this.f109734d;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById5 = view4.findViewById(R.id.f42045rv1);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f109739i = (LinearLayout) viewFindViewById5;
    }

    public lc getStatus() {
        return this.status;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.mc
    public void setStatus(lc value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.status = value;
        LinearLayout linearLayout = this.f109739i;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("taskGroup");
            throw null;
        }
        int childCount = linearLayout.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            LinearLayout linearLayout2 = this.f109739i;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.o.o("taskGroup");
                throw null;
            }
            KeyEvent.Callback callbackA = g4.x1.a(linearLayout2, i16);
            mc mcVar = callbackA instanceof mc ? (mc) callbackA : null;
            if (mcVar != null) {
                mcVar.setStatus(getStatus());
            }
        }
        int iOrdinal = getStatus().ordinal();
        if (iOrdinal == 0) {
            TextView textView = this.f109735e;
            if (textView == null) {
                kotlin.jvm.internal.o.o("stageTitle");
                throw null;
            }
            textView.setTextColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
            TextView textView2 = this.f109738h;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("stageStatus");
                throw null;
            }
            textView2.setTextColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
            View view = this.f109736f;
            if (view == null) {
                kotlin.jvm.internal.o.o("dot");
                throw null;
            }
            view.setBackgroundColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
            View view2 = this.f109737g;
            if (view2 != null) {
                view2.setBackgroundColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
                return;
            } else {
                kotlin.jvm.internal.o.o("line");
                throw null;
            }
        }
        if (iOrdinal == 1) {
            TextView textView3 = this.f109738h;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("stageStatus");
                throw null;
            }
            textView3.setText(getContext().getString(R.string.mpc));
            TextView textView4 = this.f109735e;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("stageTitle");
                throw null;
            }
            textView4.setTextColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            TextView textView5 = this.f109738h;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("stageStatus");
                throw null;
            }
            textView5.setTextColor(getContext().getResources().getColor(R.color.f35394ao));
            View view3 = this.f109736f;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("dot");
                throw null;
            }
            view3.setBackgroundColor(getContext().getResources().getColor(R.color.f35394ao));
            View view4 = this.f109737g;
            if (view4 != null) {
                view4.setBackgroundColor(getContext().getResources().getColor(R.color.f35394ao));
                return;
            } else {
                kotlin.jvm.internal.o.o("line");
                throw null;
            }
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                return;
            }
            TextView textView6 = this.f109738h;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("stageStatus");
                throw null;
            }
            textView6.setText(getContext().getString(R.string.mpd));
            TextView textView7 = this.f109735e;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("stageTitle");
                throw null;
            }
            textView7.setTextColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            TextView textView8 = this.f109738h;
            if (textView8 == null) {
                kotlin.jvm.internal.o.o("stageStatus");
                throw null;
            }
            textView8.setTextColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_3));
            View view5 = this.f109736f;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("dot");
                throw null;
            }
            view5.setBackgroundColor(getContext().getResources().getColor(R.color.f35394ao));
            View view6 = this.f109737g;
            if (view6 != null) {
                view6.setBackgroundColor(getContext().getResources().getColor(R.color.f35394ao));
                return;
            } else {
                kotlin.jvm.internal.o.o("line");
                throw null;
            }
        }
        TextView textView9 = this.f109735e;
        if (textView9 == null) {
            kotlin.jvm.internal.o.o("stageTitle");
            throw null;
        }
        textView9.setTextColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
        TextView textView10 = this.f109738h;
        if (textView10 == null) {
            kotlin.jvm.internal.o.o("stageStatus");
            throw null;
        }
        textView10.setTextColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
        View view7 = this.f109736f;
        if (view7 == null) {
            kotlin.jvm.internal.o.o("dot");
            throw null;
        }
        view7.setBackgroundColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
        View view8 = this.f109737g;
        if (view8 == null) {
            kotlin.jvm.internal.o.o("line");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view8, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveTaskStageItemView", "refreshOnStatusChange", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view8, "com/tencent/mm/plugin/finder/live/view/FinderLiveTaskStageItemView", "refreshOnStatusChange", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LinearLayout linearLayout3 = this.f109739i;
        if (linearLayout3 == null) {
            kotlin.jvm.internal.o.o("taskGroup");
            throw null;
        }
        int childCount2 = linearLayout3.getChildCount();
        for (int i17 = 0; i17 < childCount2; i17++) {
            LinearLayout linearLayout4 = this.f109739i;
            if (linearLayout4 == null) {
                kotlin.jvm.internal.o.o("taskGroup");
                throw null;
            }
            KeyEvent.Callback callbackA2 = g4.x1.a(linearLayout4, i17);
            mc mcVar2 = callbackA2 instanceof mc ? (mc) callbackA2 : null;
            if (mcVar2 != null) {
                mcVar2.setStatus(lc.f110104d);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveTaskStageItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.status = lc.f110105e;
        a(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveTaskStageItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.status = lc.f110105e;
        a(context);
    }
}
