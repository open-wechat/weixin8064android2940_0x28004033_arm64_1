package com.tencent.mm.ui.contact;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.contact.AddressUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class i implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f193859d;

    public i(AddressUI.AddressUIFragment addressUIFragment) {
        this.f193859d = addressUIFragment;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$14", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            AddressUI.AddressUIFragment addressUIFragment = this.f193859d;
            addressUIFragment.hideVKB();
            addressUIFragment.I = (int) motionEvent.getRawX();
            addressUIFragment.f193376J = (int) motionEvent.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$14", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
