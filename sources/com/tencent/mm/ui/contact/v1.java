package com.tencent.mm.ui.contact;

import android.view.MenuItem;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class v1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f194264d;

    public v1(w1 w1Var) {
        this.f194264d = w1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (i16 == 0) {
            ContactRemarkInfoModUI.M6(this.f194264d.f194281d, 1);
        }
    }
}
