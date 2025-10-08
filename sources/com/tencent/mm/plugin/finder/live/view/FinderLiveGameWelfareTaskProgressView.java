package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import wq4.sy2;
import x52.nl;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveGameWelfareTaskProgressView;", "Landroid/widget/RelativeLayout;", "Lwq4/sy2;", "getShowingTask", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FinderLiveGameWelfareTaskProgressView extends RelativeLayout {

    /* renamed from: r */
    public static final /* synthetic */ int f109558r = 0;

    /* renamed from: d */
    public final kotlinx.coroutines.x0 f109559d;

    /* renamed from: e */
    public kotlinx.coroutines.q2 f109560e;

    /* renamed from: f */
    public kotlinx.coroutines.q2 f109561f;

    /* renamed from: g */
    public final RelativeLayout f109562g;

    /* renamed from: h */
    public final ViewGroup f109563h;

    /* renamed from: i */
    public final ViewGroup f109564i;

    /* renamed from: m */
    public final MMPAGView f109565m;

    /* renamed from: n */
    public final TextView f109566n;

    /* renamed from: o */
    public final List f109567o;

    /* renamed from: p */
    public sy2 f109568p;

    /* renamed from: q */
    public FinderLiveGameWelfareTaskProgressItemView f109569q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveGameWelfareTaskProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109559d = kotlinx.coroutines.y0.b();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ard, (ViewGroup) this, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f109563h = viewGroup;
        addView(viewGroup);
        View viewFindViewById = viewGroup.findViewById(R.id.nyt);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109562g = (RelativeLayout) viewFindViewById;
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.arb, (ViewGroup) this, false);
        kotlin.jvm.internal.o.e(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate2;
        this.f109564i = viewGroup2;
        viewGroup2.setVisibility(8);
        MMPAGView mMPAGView = new MMPAGView(context);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        mMPAGView.o(nl.f420402a.a(s65.x5.S1));
        mMPAGView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        mMPAGView.setScaleMode(1);
        AssetManager assets = context.getAssets();
        kotlin.jvm.internal.o.f(assets, "getAssets(...)");
        mMPAGView.k(assets, "small_lottery_amin.pag");
        mMPAGView.setRepeatCount(1);
        this.f109565m = mMPAGView;
        TextView textView = (TextView) viewGroup2.findViewById(R.id.ezg);
        this.f109566n = textView;
        if (textView != null) {
            textView.setTextSize(10.0f);
        }
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.findViewById(R.id.gpp);
        viewGroup3.setVisibility(0);
        viewGroup3.addView(mMPAGView);
        viewGroup2.setTranslationY(-is4.a.b(context, 16));
        addView(viewGroup2);
        this.f109567o = new ArrayList();
    }

    public final void a() {
        ViewGroup viewGroup = this.f109564i;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("bubbleRoot");
            throw null;
        }
        viewGroup.setVisibility(8);
        MMPAGView mMPAGView = this.f109565m;
        if (mMPAGView != null) {
            mMPAGView.n();
        }
        ViewGroup viewGroup2 = this.f109563h;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("contentRoot");
            throw null;
        }
    }

    /* renamed from: getShowingTask, reason: from getter */
    public final sy2 getF109568p() {
        return this.f109568p;
    }
}
