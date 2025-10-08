package lh2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class o implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ NearbyPersonV1UIC f298161d;

    public o(NearbyPersonV1UIC nearbyPersonV1UIC) {
        this.f298161d = nearbyPersonV1UIC;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        rw4.g gVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC$initContentView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        h hVar = this.f298161d.f115159n;
        if (hVar != null && hVar != null && (gVar = hVar.f298140e) != null) {
            gVar.c(motionEvent);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC$initContentView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
