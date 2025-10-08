package com.tencent.mm.plugin.finder.replay.bullet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.View;
import java.util.List;
import kotlin.Metadata;
import yj2.e;
import yj2.o;
import yj2.p;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014B#\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u0013\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016R\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/finder/replay/bullet/LiveDanmakuSurfaceView;", "Landroid/view/SurfaceView;", "Lyj2/p;", "Landroid/view/View;", "getView", "anchor", "Loh5/f0;", "setAnchorView", "getAnchorView", "", "d", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class LiveDanmakuSurfaceView extends SurfaceView implements p {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String TAG;

    /* renamed from: e, reason: collision with root package name */
    public o f118016e;

    /* renamed from: f, reason: collision with root package name */
    public View f118017f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveDanmakuSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.TAG = "LiveDanmakuSurfaceView";
    }

    @Override // yj2.p
    public void e(o manager, List list) {
        kotlin.jvm.internal.o.g(manager, "manager");
        this.f118016e = manager;
        if (((e) manager).f437301g) {
            return;
        }
        manager.d(list);
    }

    @Override // yj2.p
    /* renamed from: getAnchorView, reason: from getter */
    public View getF118017f() {
        return this.f118017f;
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // yj2.p
    public View getView() {
        return this;
    }

    @Override // yj2.p
    public void onDetach() {
        o oVar = this.f118016e;
        if (oVar != null) {
            oVar.onDetach();
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        onDetach();
    }

    @Override // yj2.p
    public void setAnchorView(View anchor) {
        kotlin.jvm.internal.o.g(anchor, "anchor");
        this.f118017f = anchor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveDanmakuSurfaceView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.TAG = "LiveDanmakuSurfaceView";
    }
}
