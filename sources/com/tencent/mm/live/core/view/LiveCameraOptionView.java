package com.tencent.mm.live.core.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wi0.b;
import wi0.c;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0002B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/live/core/view/LiveCameraOptionView;", "Landroid/widget/RelativeLayout;", "Lwi0/b;", "callback", "Loh5/f0;", "setTouchCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LiveCameraOptionView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public b f64601d;

    /* renamed from: e, reason: collision with root package name */
    public long f64602e;

    /* renamed from: f, reason: collision with root package name */
    public float f64603f;

    /* renamed from: g, reason: collision with root package name */
    public int f64604g;

    /* renamed from: h, reason: collision with root package name */
    public final LiveCameraFocusView f64605h;

    /* renamed from: i, reason: collision with root package name */
    public GestureDetector f64606i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCameraOptionView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f64603f = -1.0f;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        LiveCameraFocusView liveCameraFocusView = new LiveCameraFocusView(context2);
        liveCameraFocusView.a(a.b(liveCameraFocusView.getContext(), 120), a.b(liveCameraFocusView.getContext(), 120), liveCameraFocusView.getContext().getResources().getColor(R.color.aaq));
        this.f64605h = liveCameraFocusView;
        addView(liveCameraFocusView);
        GestureDetector gestureDetector = new GestureDetector(getContext(), new c(this));
        this.f64606i = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.live.core.view.LiveCameraOptionView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setTouchCallback(b callback) {
        o.g(callback, "callback");
        this.f64601d = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCameraOptionView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f64603f = -1.0f;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        LiveCameraFocusView liveCameraFocusView = new LiveCameraFocusView(context2);
        liveCameraFocusView.a(a.b(liveCameraFocusView.getContext(), 120), a.b(liveCameraFocusView.getContext(), 120), liveCameraFocusView.getContext().getResources().getColor(R.color.aaq));
        this.f64605h = liveCameraFocusView;
        addView(liveCameraFocusView);
        GestureDetector gestureDetector = new GestureDetector(getContext(), new c(this));
        this.f64606i = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
    }
}
