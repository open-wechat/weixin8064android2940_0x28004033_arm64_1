package com.tencent.mm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.textstatus.ui.LongTextView;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB'\b\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\b \u0010!R\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001f\u0010\f\u001a\u00060\bR\u00020\u00008BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00168F\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/ui/ProfileDispatchTouchEventLayout;", "Landroid/widget/RelativeLayout;", "Lcom/tencent/mm/ui/widget/listview/PullDownListView;", "i", "Loh5/g;", "getPullDownListView", "()Lcom/tencent/mm/ui/widget/listview/PullDownListView;", "pullDownListView", "Lcom/tencent/mm/ui/ig;", "m", "getGestureListener", "()Lcom/tencent/mm/ui/ig;", "gestureListener", "Landroid/view/GestureDetector;", "n", "getGestureDetector", "()Landroid/view/GestureDetector;", "gestureDetector", "Lcom/tencent/mm/plugin/textstatus/ui/LongTextView;", "getCurStatusLongTextView", "()Lcom/tencent/mm/plugin/textstatus/ui/LongTextView;", "curStatusLongTextView", "Landroid/view/View;", "getBackPreviewContent", "()Landroid/view/View;", "backPreviewContent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ProfileDispatchTouchEventLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f185458d;

    /* renamed from: e, reason: collision with root package name */
    public final float f185459e;

    /* renamed from: f, reason: collision with root package name */
    public final float f185460f;

    /* renamed from: g, reason: collision with root package name */
    public float f185461g;

    /* renamed from: h, reason: collision with root package name */
    public float f185462h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final oh5.g pullDownListView;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final oh5.g gestureListener;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final oh5.g gestureDetector;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileDispatchTouchEventLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    private final LongTextView getCurStatusLongTextView() {
        com.tencent.mm.plugin.textstatus.ui.c2 c2VarI3;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j64.e eVar = (j64.e) zVar.a((AppCompatActivity) context).e(j64.e.class);
        if (eVar == null || (c2VarI3 = eVar.I3()) == null) {
            return null;
        }
        return c2VarI3.f163931o;
    }

    private final GestureDetector getGestureDetector() {
        return (GestureDetector) ((oh5.n) this.gestureDetector).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ig getGestureListener() {
        return (ig) ((oh5.n) this.gestureListener).getValue();
    }

    private final PullDownListView getPullDownListView() {
        return (PullDownListView) ((oh5.n) this.pullDownListView).getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean z16 = ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).f277665m;
        GestureDetector gestureDetector = getGestureDetector();
        ArrayList arrayList = new ArrayList();
        arrayList.add(event);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/ui/ProfileDispatchTouchEventLayout", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/ui/ProfileDispatchTouchEventLayout", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (z16) {
            if (getGestureListener().f195751d) {
                LongTextView curStatusLongTextView = getCurStatusLongTextView();
                if (curStatusLongTextView != null ? kotlin.jvm.internal.o.b(curStatusLongTextView.c(), Boolean.TRUE) : false) {
                    LongTextView curStatusLongTextView2 = getCurStatusLongTextView();
                    if (curStatusLongTextView2 != null ? curStatusLongTextView2.dispatchTouchEvent(event) : false) {
                        event.getAction();
                        return true;
                    }
                }
                boolean zDispatchTouchEvent = super.dispatchTouchEvent(event);
                event.getAction();
                if (zDispatchTouchEvent) {
                    return zDispatchTouchEvent;
                }
                PullDownListView pullDownListView = getPullDownListView();
                boolean zDispatchTouchEvent2 = pullDownListView != null ? pullDownListView.dispatchTouchEvent(event) : false;
                event.getAction();
                return zDispatchTouchEvent2;
            }
            View backPreviewContent = getBackPreviewContent();
            if (backPreviewContent != null) {
                boolean zDispatchTouchEvent3 = backPreviewContent.dispatchTouchEvent(event);
                event.getAction();
                if (zDispatchTouchEvent3) {
                    return true;
                }
            }
        }
        boolean zDispatchTouchEvent4 = super.dispatchTouchEvent(event);
        event.getAction();
        return zDispatchTouchEvent4;
    }

    public final View getBackPreviewContent() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        WeakReference weakReference = ((j64.e) zVar.a((AppCompatActivity) context).a(j64.e.class)).f277662g;
        if (weakReference != null) {
            return (ViewGroup) weakReference.get();
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        return super.onInterceptTouchEvent(ev5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileDispatchTouchEventLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f185458d = "MicroMsg.ProfileDispatchTouchEventLayout";
        this.f185459e = 50.0f;
        this.f185460f = 50.0f;
        this.pullDownListView = oh5.h.a(new lg(context));
        this.gestureListener = oh5.h.a(new kg(this));
        this.gestureDetector = oh5.h.a(new jg(context, this));
    }
}
