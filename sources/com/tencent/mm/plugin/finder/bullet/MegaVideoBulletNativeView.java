package com.tencent.mm.plugin.finder.bullet;

import ah0.v;
import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.danmaku.render.NativeDanmakuView;
import di5.a;
import e32.c0;
import e32.e1;
import e32.l0;
import e32.r0;
import e32.t0;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sf2.r1;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010*\u001a\u00020)\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u00a2\u0006\u0004\b-\u0010.B#\b\u0016\u0012\u0006\u0010*\u001a\u00020)\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u0012\u0006\u00100\u001a\u00020/\u00a2\u0006\u0004\b-\u00101J\b\u0010\u0004\u001a\u00020\u0003H\u0016R\"\u0010\b\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\"\u001a\u00020\u001d8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010(\u001a\u00020#8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\u00a8\u00062"}, d2 = {"Lcom/tencent/mm/plugin/finder/bullet/MegaVideoBulletNativeView;", "Lcom/tencent/mm/danmaku/render/NativeDanmakuView;", "Le32/c0;", "Landroid/view/View;", "getView", "", "g", "Z", "isReuse", "()Z", "setReuse", "(Z)V", "Lsf2/r1;", "h", "Lsf2/r1;", "getFeed", "()Lsf2/r1;", "setFeed", "(Lsf2/r1;)V", "feed", "Lkotlin/Function0;", "Loh5/f0;", "m", "Ldi5/a;", "getOnAfterPlaySeekListener", "()Ldi5/a;", "setOnAfterPlaySeekListener", "(Ldi5/a;)V", "onAfterPlaySeekListener", "Le32/l0;", "n", "Le32/l0;", "getBulletManager", "()Le32/l0;", "bulletManager", "Le32/e1;", "o", "Le32/e1;", "getPlayStatusListener", "()Le32/e1;", "playStatusListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class MegaVideoBulletNativeView extends NativeDanmakuView implements c0 {

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean isReuse;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public r1 feed;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f97291i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public a onAfterPlaySeekListener;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final l0 bulletManager;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final e1 playStatusListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MegaVideoBulletNativeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.bulletManager = new l0(this);
        this.playStatusListener = new r0(this);
    }

    @Override // e32.c0
    public void a(boolean z16) {
        if (getBulletManager().f218211m || this.feed == null) {
            return;
        }
        getBulletManager().f(getFeed(), z16, this.f97291i);
    }

    @Override // e32.c0
    public void b(r1 feed, LinkedList linkedList) {
        o.g(feed, "feed");
        setFeed(feed);
        this.f97291i = linkedList;
    }

    @Override // e32.c0
    public void c() {
        v.V(new t0(this));
    }

    @Override // e32.c0
    public l0 getBulletManager() {
        return this.bulletManager;
    }

    public final r1 getFeed() {
        r1 r1Var = this.feed;
        if (r1Var != null) {
            return r1Var;
        }
        o.o("feed");
        throw null;
    }

    public a getOnAfterPlaySeekListener() {
        return this.onAfterPlaySeekListener;
    }

    @Override // e32.c0
    public e1 getPlayStatusListener() {
        return this.playStatusListener;
    }

    @Override // e32.c0
    public View getView() {
        return this;
    }

    @Override // e32.c0
    public void onDetach() {
        getBulletManager().g();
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
            if (getBulletManager().c().f366092d.a(new Point((int) event.getX(), ((int) event.getY()) + ((int) getY())), 0)) {
                z16 = true;
            }
        }
        if (z16) {
            return true;
        }
        return super.onTouchEvent(event);
    }

    public final void setFeed(r1 r1Var) {
        o.g(r1Var, "<set-?>");
        this.feed = r1Var;
    }

    @Override // e32.c0
    public void setOnAfterPlaySeekListener(a aVar) {
        this.onAfterPlaySeekListener = aVar;
    }

    @Override // e32.c0
    public void setReuse(boolean z16) {
        this.isReuse = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MegaVideoBulletNativeView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.bulletManager = new l0(this);
        this.playStatusListener = new r0(this);
    }
}
