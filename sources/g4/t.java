package g4;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;

/* loaded from: classes10.dex */
public class t implements s {

    /* renamed from: a, reason: collision with root package name */
    public final GestureDetector f235947a;

    public t(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.f235947a = new GestureDetector(context, onGestureListener, handler);
    }
}
