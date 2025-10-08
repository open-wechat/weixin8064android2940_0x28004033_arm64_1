package com.tencent.mm.ui.contact;

import android.view.MenuItem;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class s1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f194223d;

    public s1(t1 t1Var) {
        this.f194223d = t1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (i16 == 0) {
            ContactRemarkInfoModUI.M6(this.f194223d.f194239d, 0);
        }
    }
}
