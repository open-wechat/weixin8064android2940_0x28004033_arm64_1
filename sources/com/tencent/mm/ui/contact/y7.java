package com.tencent.mm.ui.contact;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.contact.OpenIMAddressUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class y7 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ OpenIMAddressUI.OpenIMAddressUIFragment f194311d;

    public y7(OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment) {
        this.f194311d = openIMAddressUIFragment;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment = this.f194311d;
            openIMAddressUIFragment.hideVKB();
            openIMAddressUIFragment.f193599m = (int) motionEvent.getRawX();
            openIMAddressUIFragment.f193600n = (int) motionEvent.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
