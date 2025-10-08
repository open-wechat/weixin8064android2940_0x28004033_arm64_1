package po0;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes6.dex */
public final class n extends View {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f329160d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, Context context) {
        super(context);
        this.f329160d = qVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null || !((Boolean) this.f329160d.f329168o.invoke(motionEvent)).booleanValue()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }
}
