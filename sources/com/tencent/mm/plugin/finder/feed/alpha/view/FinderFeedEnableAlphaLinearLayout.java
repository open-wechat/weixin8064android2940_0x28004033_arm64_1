package com.tencent.mm.plugin.finder.feed.alpha.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s42.f;
import yc0.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB!\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\r\u0010\u0011J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/alpha/view/FinderFeedEnableAlphaLinearLayout;", "Landroid/widget/LinearLayout;", "Ls42/f;", "", "clickable", "Loh5/f0;", "setAlphaClickable", "", "getEnableAlpha", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedEnableAlphaLinearLayout extends LinearLayout implements f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f100413d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f100414e;

    /* renamed from: f, reason: collision with root package name */
    public float f100415f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFeedEnableAlphaLinearLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f100413d = true;
        this.f100414e = true;
        this.f100415f = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, a.f433691a, 0, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f100414e = typedArrayObtainStyledAttributes.getBoolean(0, true);
    }

    @Override // s42.f
    /* renamed from: getEnableAlpha, reason: from getter */
    public float getF100415f() {
        return this.f100415f;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f100413d) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // s42.f
    public void setAlphaClickable(boolean z16) {
        this.f100413d = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFeedEnableAlphaLinearLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f100413d = true;
        this.f100414e = true;
        this.f100415f = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, a.f433691a, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f100414e = typedArrayObtainStyledAttributes.getBoolean(0, true);
    }
}
