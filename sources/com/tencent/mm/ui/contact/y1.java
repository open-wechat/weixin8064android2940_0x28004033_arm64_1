package com.tencent.mm.ui.contact;

import android.view.MenuItem;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class y1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f194304d;

    public y1(z1 z1Var) {
        this.f194304d = z1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (i16 == 0) {
            ContactRemarkInfoModUI.M6(this.f194304d.f194317d, 2);
        }
    }
}
