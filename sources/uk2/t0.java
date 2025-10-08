package uk2;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class t0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373842d;

    public t0(h1 h1Var) {
        this.f373842d = h1Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal$setupBlankArea$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "blank area down", null);
            view.getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "blank area up", null);
            view.getParent().requestDisallowInterceptTouchEvent(false);
            this.f373842d.t();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal$setupBlankArea$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
