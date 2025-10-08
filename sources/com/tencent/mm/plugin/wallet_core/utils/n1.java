package com.tencent.mm.plugin.wallet_core.utils;

import android.view.MenuItem;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.di4;
import wq4.g86;
import wq4.jh5;
import wq4.z76;

/* loaded from: classes4.dex */
public class n1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di4 f170916d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1 f170917e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f170918f;

    public n1(di4 di4Var, w1 w1Var, MMActivity mMActivity) {
        this.f170916d = di4Var;
        this.f170917e = w1Var;
        this.f170918f = mMActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        LinkedList linkedList;
        g86 g86Var = this.f170916d.f397371e;
        ArrayList arrayList = new ArrayList();
        if (g86Var != null && (linkedList = g86Var.f399719d) != null && !linkedList.isEmpty()) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(((z76) it.next()).f415808h);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            jh5 jh5Var = (jh5) it5.next();
            MMActivity mMActivity = this.f170918f;
            w1 w1Var = this.f170917e;
            if (w1Var == null || w1Var.a(jh5Var, menuItem)) {
                y1.c(mMActivity, jh5Var, null);
            } else {
                y1.c(mMActivity, jh5Var, null);
                w1Var.b(jh5Var, menuItem);
            }
        }
        return false;
    }
}
