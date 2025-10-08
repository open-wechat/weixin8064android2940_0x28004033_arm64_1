package tw4;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.base.MMOverScrollView;

/* loaded from: classes4.dex */
public final class a5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMOverScrollView f367565d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f367566e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f367567f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ PointF f367568g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(MMOverScrollView mMOverScrollView, MotionEvent motionEvent, View view, PointF pointF) {
        super(0);
        this.f367565d = mMOverScrollView;
        this.f367566e = motionEvent;
        this.f367567f = view;
        this.f367568g = pointF;
    }

    @Override // di5.a
    public Object invoke() {
        MMOverScrollView mMOverScrollView = this.f367565d;
        if (!mMOverScrollView.f185907o) {
            mMOverScrollView.f185907o = true;
            MotionEvent motionEvent = this.f367566e;
            int action = motionEvent.getAction();
            motionEvent.setAction(3);
            super/*android.view.View*/.dispatchTouchEvent(motionEvent);
            View view = this.f367567f;
            if (view != null) {
                mMOverScrollView.b(view, motionEvent, this.f367568g);
            }
            motionEvent.setAction(action);
        }
        return oh5.f0.f319900a;
    }
}
