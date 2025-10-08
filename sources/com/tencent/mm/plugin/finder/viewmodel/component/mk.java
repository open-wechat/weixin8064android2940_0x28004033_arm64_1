package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class mk implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f127113d;

    public mk(fl flVar) {
        this.f127113d = flVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$registerTabClick$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            AppCompatActivity activity = this.f127113d.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            FinderHomeTabFragment finderHomeTabFragmentE3 = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).E3(35);
            if (finderHomeTabFragmentE3 != null) {
                finderHomeTabFragmentE3.Y();
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$registerTabClick$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
