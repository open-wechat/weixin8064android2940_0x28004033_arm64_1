package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013B!\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\u0012\u0010\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderFeedLiveRecommendView;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/plugin/finder/feed/ui/am;", "Landroid/view/View;", "getEntryBgView", "Lcom/tencent/mm/view/MMPAGView;", "getClickPAG", "Landroid/content/Context;", "d", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mContext", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedLiveRecommendView extends FrameLayout implements com.tencent.mm.plugin.finder.feed.ui.am {

    /* renamed from: d, reason: from kotlin metadata */
    public Context mContext;

    /* renamed from: e */
    public View f123309e;

    /* renamed from: f */
    public TextView f123310f;

    /* renamed from: g */
    public View f123311g;

    /* renamed from: h */
    public MMPAGView f123312h;

    /* renamed from: i */
    public final HashMap f123313i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFeedLiveRecommendView(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f123313i = new HashMap();
        a(context);
    }

    public final void a(Context context) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveRecommendView", "[init]", null);
        setMContext(context);
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.ahz, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f123309e = viewInflate;
        setClipChildren(false);
        View view = this.f123309e;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById = view.findViewById(R.id.rjr);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        MMPAGView mMPAGView = (MMPAGView) viewFindViewById;
        this.f123312h = mMPAGView;
        mMPAGView.o(x52.nl.f420402a.a(s65.x5.f352678e2));
        View view2 = this.f123309e;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById2 = view2.findViewById(R.id.efp);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123311g = viewFindViewById2;
        View view3 = this.f123309e;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById3 = view3.findViewById(R.id.exc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f123310f = (TextView) viewFindViewById3;
        View view4 = this.f123311g;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("entryBg");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderFeedLiveRecommendView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view4.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/view/FinderFeedLiveRecommendView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        TextView textView = this.f123310f;
        if (textView == null) {
            kotlin.jvm.internal.o.o("entryTextView");
            throw null;
        }
        textView.setVisibility(0);
        TextView textView2 = this.f123310f;
        if (textView2 != null) {
            com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
        } else {
            kotlin.jvm.internal.o.o("entryTextView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.am
    public MMPAGView getClickPAG() {
        MMPAGView mMPAGView = this.f123312h;
        if (mMPAGView != null) {
            return mMPAGView;
        }
        kotlin.jvm.internal.o.o("clickPagView");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.am
    public View getEntryBgView() {
        View view = this.f123311g;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("entryBg");
        throw null;
    }

    public final Context getMContext() {
        Context context = this.mContext;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.o.o("mContext");
        throw null;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final void setMContext(Context context) {
        kotlin.jvm.internal.o.g(context, "<set-?>");
        this.mContext = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFeedLiveRecommendView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f123313i = new HashMap();
        a(context);
    }
}
