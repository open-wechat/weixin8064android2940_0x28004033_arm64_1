package com.tencent.mm.plugin.ball.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import ki1.c;
import ki1.d;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0002B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011B#\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0010\u0010\u0014J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/ball/view/ContentFloatBallRecyclerView;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "Lki1/d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setOverScrollHorizontallyListener", "", "dockLeft", "setDockLeft", "Lcom/tencent/mm/plugin/ball/view/ContentFloatBallView;", "contentFloatBallView", "setContentFloatBallView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ContentFloatBallRecyclerView extends WxRecyclerView {

    /* renamed from: c2 */
    public boolean f87987c2;

    /* renamed from: d2 */
    public ContentFloatBallView f87988d2;

    /* renamed from: e2 */
    public d f87989e2;

    /* renamed from: f2 */
    public final int f87990f2;

    /* renamed from: g2 */
    public boolean f87991g2;

    /* renamed from: h2 */
    public float f87992h2;

    /* renamed from: i2 */
    public float f87993i2;

    /* renamed from: j2 */
    public float f87994j2;

    /* renamed from: k2 */
    public boolean f87995k2;

    /* renamed from: l2 */
    public boolean f87996l2;

    /* renamed from: m2 */
    public boolean f87997m2;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentFloatBallRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:206:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0152  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.view.ContentFloatBallRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void f1(MotionEvent motionEvent) {
        this.f87993i2 = motionEvent.getRawX();
        this.f87992h2 = motionEvent.getRawY();
        this.f87994j2 = 0.0f;
        this.f87991g2 = true;
        m2.j("MicroMsg.ContentFloatBallRecyclerView", "recordDownPos mDownX: " + this.f87993i2 + ", mDownY: " + this.f87992h2, null);
    }

    public final void g1() {
        this.f87991g2 = false;
        this.f87992h2 = 0.0f;
        this.f87993i2 = 0.0f;
        this.f87994j2 = 0.0f;
        this.f87995k2 = false;
        this.f87996l2 = false;
        this.f87997m2 = false;
    }

    public final void setContentFloatBallView(ContentFloatBallView contentFloatBallView) {
        o.g(contentFloatBallView, "contentFloatBallView");
        this.f87988d2 = contentFloatBallView;
    }

    public final void setDockLeft(boolean z16) {
        m2.j("MicroMsg.ContentFloatBallRecyclerView", "setDockLeft dockLeft: " + z16, null);
        this.f87987c2 = z16;
    }

    public final void setOverScrollHorizontallyListener(d listener) {
        o.g(listener, "listener");
        this.f87989e2 = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentFloatBallRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f87990f2 = ViewConfiguration.get(context).getScaledTouchSlop();
        f(new c(this));
    }
}
