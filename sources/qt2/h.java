package qt2;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes10.dex */
public class h implements e75.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f339842a;

    public h(a aVar) {
        this.f339842a = aVar;
    }

    @Override // e75.g
    public void a(MotionEvent motionEvent, View view) {
        a.v(this.f339842a, view);
    }

    @Override // e75.g
    public boolean b(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17, View view) {
        if (Math.abs(f16) <= 0.0f) {
            return false;
        }
        a.v(this.f339842a, view);
        return false;
    }
}
