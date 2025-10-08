package xq0;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes6.dex */
public final class u3 extends View {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f426754d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(x3 x3Var, Context context) {
        super(context);
        this.f426754d = x3Var;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null || !((Boolean) this.f426754d.f426817o.invoke(motionEvent)).booleanValue()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }
}
