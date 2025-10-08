package j93;

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class g extends FrameLayout {

    /* renamed from: d */
    public final /* synthetic */ i f278681d;

    /* renamed from: e */
    public final /* synthetic */ View f278682e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, View view, Context context) {
        super(context);
        this.f278681d = iVar;
        this.f278682e = view;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Float fValueOf = motionEvent != null ? Float.valueOf(motionEvent.getRawX()) : null;
        Float fValueOf2 = motionEvent != null ? Float.valueOf(motionEvent.getRawY()) : null;
        this.f278681d.getClass();
        View view = this.f278682e;
        o.g(view, "view");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        RectF rectF = new RectF(iArr[0], iArr[1], r5 + view.getWidth(), iArr[1] + view.getHeight());
        if (fValueOf != null && fValueOf2 != null) {
            if (rectF.contains(fValueOf.floatValue(), fValueOf2.floatValue())) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
