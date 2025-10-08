package uu3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n2 {

    /* renamed from: a, reason: collision with root package name */
    public final View f375926a;

    /* renamed from: b, reason: collision with root package name */
    public final int f375927b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f375928c;

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f375929d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f375930e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f375931f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f375932g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.ui.listener.i f375933h;

    /* renamed from: i, reason: collision with root package name */
    public final o55.r f375934i;

    /* renamed from: j, reason: collision with root package name */
    public final int f375935j;

    /* renamed from: k, reason: collision with root package name */
    public final FrameLayout f375936k;

    public n2(View rootView, int i16, Context ctx, ViewGroup contentContainer, ViewGroup mainContainer, ViewGroup mVideoContainer, Object tag, com.tencent.mm.plugin.sns.ui.listener.i iVar, o55.r rVar, int i17) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(contentContainer, "contentContainer");
        kotlin.jvm.internal.o.g(mainContainer, "mainContainer");
        kotlin.jvm.internal.o.g(mVideoContainer, "mVideoContainer");
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f375926a = rootView;
        this.f375927b = i16;
        this.f375928c = ctx;
        this.f375929d = contentContainer;
        this.f375930e = mainContainer;
        this.f375931f = mVideoContainer;
        this.f375932g = tag;
        this.f375933h = iVar;
        this.f375934i = rVar;
        this.f375935j = i17;
        this.f375936k = (FrameLayout) contentContainer.findViewById(R.id.q1c);
    }

    public final ViewGroup a() {
        SnsMethodCalculate.markStartTimeMs("getContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        SnsMethodCalculate.markEndTimeMs("getContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        return this.f375929d;
    }

    public final ViewGroup b() {
        SnsMethodCalculate.markStartTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        SnsMethodCalculate.markEndTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        return this.f375931f;
    }

    public final ViewGroup c() {
        SnsMethodCalculate.markStartTimeMs("getMainContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        SnsMethodCalculate.markEndTimeMs("getMainContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        return this.f375930e;
    }

    public final int d() {
        SnsMethodCalculate.markStartTimeMs("getRootViewWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        SnsMethodCalculate.markEndTimeMs("getRootViewWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        return this.f375927b;
    }

    public final Object e() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        return this.f375932g;
    }

    public final com.tencent.mm.plugin.sns.ui.listener.i f() {
        SnsMethodCalculate.markStartTimeMs("getTimelineClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        SnsMethodCalculate.markEndTimeMs("getTimelineClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicDependedView");
        return this.f375933h;
    }
}
