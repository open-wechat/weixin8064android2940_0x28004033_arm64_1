package com.tencent.mm.plugin.finder.live.convert.danmaku;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.danmaku.render.NativeDanmakuView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sf2.f1;
import t72.k;
import t72.p;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0004\b\u001e\u0010\u001fB#\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010!\u001a\u00020 \u00a2\u0006\u0004\b\u001e\u0010\"J\b\u0010\u0004\u001a\u00020\u0003H\u0016R\"\u0010\b\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006#"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/convert/danmaku/FinderLiveFeedDanmakuNativeView;", "Lcom/tencent/mm/danmaku/render/NativeDanmakuView;", "Lt72/k;", "Landroid/view/View;", "getView", "", "g", "Z", "isReuse", "()Z", "setReuse", "(Z)V", "Lsf2/f1;", "h", "Lsf2/f1;", "getFeed", "()Lsf2/f1;", "setFeed", "(Lsf2/f1;)V", "feed", "Lt72/p;", "i", "Lt72/p;", "getBulletManager", "()Lt72/p;", "bulletManager", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class FinderLiveFeedDanmakuNativeView extends NativeDanmakuView implements k {

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isReuse;

    /* renamed from: h, reason: from kotlin metadata */
    public f1 feed;

    /* renamed from: i, reason: from kotlin metadata */
    public final p bulletManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedDanmakuNativeView(Context context) {
        super(context);
        o.g(context, "context");
        this.bulletManager = new p(this);
    }

    @Override // t72.k
    public void d(f1 feed) {
        o.g(feed, "feed");
        setFeed(feed);
    }

    @Override // t72.k
    public p getBulletManager() {
        return this.bulletManager;
    }

    public final f1 getFeed() {
        f1 f1Var = this.feed;
        if (f1Var != null) {
            return f1Var;
        }
        o.o("feed");
        throw null;
    }

    @Override // t72.k
    public View getView() {
        return this;
    }

    @Override // t72.k
    public void onAttach() {
        if (getBulletManager().f362023d || this.feed == null) {
            return;
        }
        getBulletManager().b(getFeed());
    }

    @Override // t72.k
    public void onDetach() {
        getBulletManager().c();
    }

    @Override // com.tencent.mm.danmaku.render.NativeDanmakuView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.isReuse) {
            return;
        }
        onDetach();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        boolean z16 = false;
        if (event.getAction() == 0) {
            if (getBulletManager().a().f366092d.a(new Point((int) event.getX(), ((int) event.getY()) + ((int) getY())), 0)) {
                z16 = true;
            }
        }
        if (z16) {
            return true;
        }
        return super.onTouchEvent(event);
    }

    public final void setFeed(f1 f1Var) {
        o.g(f1Var, "<set-?>");
        this.feed = f1Var;
    }

    public void setReuse(boolean z16) {
        this.isReuse = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedDanmakuNativeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.bulletManager = new p(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedDanmakuNativeView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.bulletManager = new p(this);
    }
}
