package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B#\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u000f\u0010\u0013R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveInputLayout;", "Landroid/widget/LinearLayout;", "Lkotlin/Function0;", "Loh5/f0;", "f", "Ldi5/a;", "getOnSingleTouListener", "()Ldi5/a;", "setOnSingleTouListener", "(Ldi5/a;)V", "onSingleTouListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLiveInputLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public float f109620d;

    /* renamed from: e, reason: collision with root package name */
    public float f109621e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public di5.a onSingleTouListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final di5.a getOnSingleTouListener() {
        return this.onSingleTouListener;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        di5.a aVar;
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        boolean z16 = false;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f109620d = motionEvent.getRawY();
            this.f109621e = motionEvent.getRawX();
        } else {
            if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
                float fAbs = Math.abs(motionEvent.getRawY() - this.f109620d);
                float fAbs2 = Math.abs(motionEvent.getRawX() - this.f109621e);
                if (((float) Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2))) < ViewConfiguration.getTouchSlop()) {
                    z16 = true;
                }
            }
        }
        if (z16 && (aVar = this.onSingleTouListener) != null) {
            aVar.invoke();
        }
        return true;
    }

    public final void setOnSingleTouListener(di5.a aVar) {
        this.onSingleTouListener = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveInputLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
