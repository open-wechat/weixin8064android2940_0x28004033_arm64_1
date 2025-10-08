package com.tencent.mm.plugin.finder.live.controller.gamependant;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import is4.a;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/controller/gamependant/GamePendantContainer;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class GamePendantContainer extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f105721d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f105722e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f105723f;

    /* renamed from: g, reason: collision with root package name */
    public float f105724g;

    /* renamed from: h, reason: collision with root package name */
    public float f105725h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamePendantContainer(Context context) {
        super(context);
        o.g(context, "context");
        this.f105721d = "Finder.GamePendantContainer";
        this.f105722e = new ArrayList();
        this.f105723f = new ArrayList();
        this.f105724g = -1.0f;
        this.f105725h = -1.0f;
    }

    public final RectF a(RectF rectF) {
        o.g(rectF, "<this>");
        return new RectF(a.a(getContext(), rectF.left), a.a(getContext(), rectF.top), a.a(getContext(), rectF.right), a.a(getContext(), rectF.bottom));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.controller.gamependant.GamePendantContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z16) {
        super.requestDisallowInterceptTouchEvent(z16);
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.requestDisallowInterceptTouchEvent(z16);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamePendantContainer(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f105721d = "Finder.GamePendantContainer";
        this.f105722e = new ArrayList();
        this.f105723f = new ArrayList();
        this.f105724g = -1.0f;
        this.f105725h = -1.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamePendantContainer(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f105721d = "Finder.GamePendantContainer";
        this.f105722e = new ArrayList();
        this.f105723f = new ArrayList();
        this.f105724g = -1.0f;
        this.f105725h = -1.0f;
    }
}
