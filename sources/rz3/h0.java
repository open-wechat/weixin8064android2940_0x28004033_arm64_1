package rz3;

import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class h0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveRecyclerView f351187d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f351188e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f351189f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f351190g;

    public h0(ImproveRecyclerView improveRecyclerView, int i16, int i17, int i18) {
        this.f351187d = improveRecyclerView;
        this.f351188e = i16;
        this.f351189f = i17;
        this.f351190g = i18;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        SnsMethodCalculate.markStartTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView$safeForceScrollToPosition$2");
        ImproveRecyclerView improveRecyclerView = this.f351187d;
        improveRecyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        improveRecyclerView.postDelayed(new g0(improveRecyclerView, this.f351188e, this.f351189f, this.f351190g), 5L);
        SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView$safeForceScrollToPosition$2");
    }
}
