package com.tencent.mm.ui.contact;

import android.view.View;
import com.tencent.mm.ui.contact.AddressUI;

/* loaded from: classes7.dex */
public class x implements tw4.b6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f194290a;

    public x(AddressUI.AddressUIFragment addressUIFragment) {
        this.f194290a = addressUIFragment;
    }

    @Override // tw4.b6
    public int a(View view) {
        AddressUI.AddressUIFragment addressUIFragment;
        View view2 = view;
        while (true) {
            try {
                View view3 = (View) view2.getParent();
                addressUIFragment = this.f194290a;
                if (view3 == null || view3.equals(addressUIFragment.f193377o)) {
                    break;
                }
                view2 = view3;
            } catch (ClassCastException unused) {
                return -1;
            }
        }
        if (view2.getParent() == null) {
            return -1;
        }
        return addressUIFragment.f193377o.getPositionForView(view);
    }
}
