package com.tencent.mm.plugin.finder.replay.bullet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.Metadata;
import yj2.e;
import yj2.o;
import yj2.p;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB#\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\r\u0010\u0011J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/replay/bullet/LiveDanmakuTextureView;", "Landroid/view/TextureView;", "Lyj2/p;", "Landroid/view/View;", "getView", "anchor", "Loh5/f0;", "setAnchorView", "getAnchorView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class LiveDanmakuTextureView extends TextureView implements p {

    /* renamed from: d, reason: collision with root package name */
    public o f118018d;

    /* renamed from: e, reason: collision with root package name */
    public View f118019e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveDanmakuTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // yj2.p
    public void e(o manager, List list) {
        kotlin.jvm.internal.o.g(manager, "manager");
        this.f118018d = manager;
        if (((e) manager).f437301g) {
            return;
        }
        manager.d(list);
    }

    @Override // yj2.p
    /* renamed from: getAnchorView, reason: from getter */
    public View getF118019e() {
        return this.f118019e;
    }

    @Override // yj2.p
    public View getView() {
        return this;
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2.j("LiveDanmakuTextureView", "onAttachedToWindow", null);
    }

    @Override // yj2.p
    public void onDetach() {
        o oVar = this.f118018d;
        if (oVar != null) {
            oVar.onDetach();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        onDetach();
        m2.j("LiveDanmakuTextureView", "onDetachedFromWindow", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.o.g(r8, r0)
            int r0 = r8.getAction()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L3a
            yj2.o r0 = r7.f118018d
            if (r0 == 0) goto L36
            to.p r0 = r0.b()
            if (r0 == 0) goto L36
            android.graphics.Point r3 = new android.graphics.Point
            float r4 = r8.getX()
            int r4 = (int) r4
            float r5 = r8.getY()
            int r5 = (int) r5
            float r6 = r7.getY()
            int r6 = (int) r6
            int r5 = r5 + r6
            r3.<init>(r4, r5)
            to.j r0 = r0.f366092d
            boolean r0 = r0.a(r3, r2)
            if (r0 != r1) goto L36
            r0 = r1
            goto L37
        L36:
            r0 = r2
        L37:
            if (r0 == 0) goto L3a
            r2 = r1
        L3a:
            if (r2 == 0) goto L3d
            goto L41
        L3d:
            boolean r1 = super.onTouchEvent(r8)
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.replay.bullet.LiveDanmakuTextureView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // yj2.p
    public void setAnchorView(View anchor) {
        kotlin.jvm.internal.o.g(anchor, "anchor");
        this.f118019e = anchor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveDanmakuTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
