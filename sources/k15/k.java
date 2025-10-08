package k15;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class k extends j15.i {

    /* renamed from: e, reason: collision with root package name */
    public final Context f285675e;

    /* JADX WARN: Illegal instructions before constructor call */
    public k(Context activityContext, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? R.style.f49821jb : i16;
        kotlin.jvm.internal.o.g(activityContext, "activityContext");
        super(activityContext, i16);
        this.f285675e = activityContext;
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        Context context = this.f285675e;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            return activity.dispatchTouchEvent(event);
        }
        return false;
    }
}
