package r54;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class w implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f342602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f342603e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f342604f;

    public w(a0 a0Var, int i16) {
        this.f342603e = a0Var;
        this.f342604f = i16;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ImageView imageView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic$init$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        a0 a0Var = this.f342603e;
        String str = a0Var.f342459v1;
        Objects.toString(view);
        if (motionEvent != null) {
            motionEvent.getAction();
        }
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        int i16 = this.f342604f;
        boolean z16 = false;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            float x16 = motionEvent.getX();
            if (x16 >= 0.0f && x16 < i16) {
                z16 = true;
            }
            this.f342602d = z16;
            ie0.a.i(z16, this, "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic$init$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return z16;
        }
        if (numValueOf == null || numValueOf.intValue() != 1) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic$init$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        float x17 = motionEvent.getX();
        if (x17 >= 0.0f && x17 < i16 && this.f342602d) {
            z16 = true;
        }
        if (z16 && (imageView = a0Var.B) != null) {
            imageView.performClick();
        }
        ie0.a.i(z16, this, "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic$init$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}
