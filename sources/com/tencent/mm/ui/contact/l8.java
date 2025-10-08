package com.tencent.mm.ui.contact;

import android.view.MenuItem;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class l8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ OpenIMSelectContactUI f194070d;

    public l8(OpenIMSelectContactUI openIMSelectContactUI) {
        this.f194070d = openIMSelectContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        OpenIMSelectContactUI openIMSelectContactUI = this.f194070d;
        boolean zD = h5.d(openIMSelectContactUI.M, 8192);
        openIMSelectContactUI.getClass();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = openIMSelectContactUI.I.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (zD || !nt0.b2.K(str)) {
                hashSet.add(str);
            } else {
                ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                List listN = nt0.s1.n(str);
                if (listN != null) {
                    Iterator it5 = listN.iterator();
                    while (it5.hasNext()) {
                        hashSet.add((String) it5.next());
                    }
                }
            }
        }
        arrayList.addAll(hashSet);
        arrayList.remove(nt0.w1.s());
        ArrayList arrayList2 = new ArrayList(openIMSelectContactUI.f193608J);
        arrayList2.removeAll(arrayList);
        openIMSelectContactUI.n7(arrayList, arrayList2);
        return true;
    }
}
