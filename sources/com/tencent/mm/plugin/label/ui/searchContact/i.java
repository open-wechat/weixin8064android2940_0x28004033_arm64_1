package com.tencent.mm.plugin.label.ui.searchContact;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import dv0.j0;
import java.util.List;
import rd5.t0;
import rg0.j1;
import tw4.e1;
import tw4.t4;

/* loaded from: classes.dex */
public final class i implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactManagerUI f134881d;

    public i(ContactManagerUI contactManagerUI) {
        this.f134881d = contactManagerUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            ContactManagerUI contactManagerUI = this.f134881d;
            ContactDataItemList contactDataItemListL6 = contactManagerUI.L6();
            kotlin.jvm.internal.o.d(contactDataItemListL6);
            List list = contactDataItemListL6.A;
            if (list == null || list.isEmpty()) {
                m2.s("MicroMsg.Label.ContactLabelManagerUI", "cpan[doDeleteScene] can not do scene. lable is null", null);
                return;
            }
            j0 j0Var = new j0(list, 1, 2, contactManagerUI.f134828e);
            j1.n().f345592b.g(j0Var);
            contactManagerUI.f134837q = e1.P(contactManagerUI.getContext(), contactManagerUI.getString(R.string.f46545yv), contactManagerUI.getString(R.string.f45844e2), true, true, new j(j0Var));
            String actionInfo = "" + list.size();
            kotlin.jvm.internal.o.g(actionInfo, "actionInfo");
            ((t0) t0.f344539d).g(new k(4L, actionInfo));
        }
    }
}
