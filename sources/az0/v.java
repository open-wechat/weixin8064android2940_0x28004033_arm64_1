package az0;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class v implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f10440d;

    public v(w wVar) {
        this.f10440d = wVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/player/component/LivePhotoThumbViewPc$buildView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 1) {
            w wVar = this.f10440d;
            if (wVar.f10444i && wVar.f10446k) {
                ((p) wVar.a(p.class)).h();
                wVar.f10446k = false;
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/player/component/LivePhotoThumbViewPc$buildView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
