package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class k6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Activity f177208d;

    /* renamed from: e */
    public final /* synthetic */ l6 f177209e;

    /* renamed from: f */
    public final /* synthetic */ int f177210f;

    /* renamed from: g */
    public final /* synthetic */ Bundle f177211g;

    public k6(Activity activity, l6 l6Var, int i16, Bundle bundle) {
        this.f177208d = activity;
        this.f177209e = l6Var;
        this.f177210f = i16;
        this.f177211g = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WeakReference weakReference;
        com.tencent.mm.plugin.webview.core.t0 t0Var;
        d0 d0Var;
        if (this.f177208d.isFinishing()) {
        }
        l6 l6Var = this.f177209e;
        com.tencent.mm.plugin.webview.core.q0 q0Var = (com.tencent.mm.plugin.webview.core.q0) l6Var.f177221e.get();
        if (q0Var == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        int i16 = this.f177210f;
        if (i16 == 3003 || i16 == 3004) {
            hashSet.add("menuItem:share:appMessage");
            hashSet.add("menuItem:share:timeline");
            hashSet.add("menuItem:copyUrl");
        } else {
            Bundle bundle = this.f177211g;
            if (bundle == null) {
                return;
            }
            ArrayList<String> stringArrayList = bundle.getStringArrayList("menu_item_list");
            if (stringArrayList == null || stringArrayList.size() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PreloadWebViewStubCallback", "setMenuItemsVisible menuItems is null or nil.", null);
                return;
            } else {
                hashSet.addAll(stringArrayList);
                hashSet.remove("menuItem:exposeArticle");
            }
        }
        String url = q0Var.f171880a.getUrl();
        if (url == null || (weakReference = l6Var.f177223g) == null || (t0Var = (com.tencent.mm.plugin.webview.core.t0) weakReference.get()) == null || (d0Var = ((n4) t0Var).f177292s) == null) {
            return;
        }
        HashMap map = d0Var.f176991g;
        Object sparseBooleanArray = map.get(url);
        HashMap map2 = d0Var.f176992h;
        boolean z16 = false;
        switch (i16) {
            case 3001:
            case 3003:
                if (sparseBooleanArray == null) {
                    sparseBooleanArray = new SparseBooleanArray();
                    map.put(url, sparseBooleanArray);
                    if (((SparseBooleanArray) d0Var.f176991g.get(url)) == null) {
                        d0Var.f176991g.put(url, new SparseBooleanArray());
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) map2.get((String) it.next());
                    if (num == null) {
                        num = -1;
                    }
                    kotlin.jvm.internal.o.d(num);
                    int iIntValue = num.intValue();
                    if (iIntValue > 0) {
                        ((SparseBooleanArray) sparseBooleanArray).put(iIntValue, true);
                    }
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var = d0Var.f176985a;
                if (i1Var != null && i1Var.i()) {
                    z16 = true;
                }
                if (z16) {
                    d0Var.h();
                    break;
                }
                break;
            case 3002:
            case 3004:
                if (sparseBooleanArray != null) {
                    Iterator it5 = hashSet.iterator();
                    while (it5.hasNext()) {
                        Integer num2 = (Integer) map2.get((String) it5.next());
                        if (num2 == null) {
                            num2 = -1;
                        }
                        kotlin.jvm.internal.o.d(num2);
                        int iIntValue2 = num2.intValue();
                        if (iIntValue2 > 0) {
                            ((SparseBooleanArray) sparseBooleanArray).delete(iIntValue2);
                        }
                    }
                    com.tencent.mm.ui.widget.dialog.i1 i1Var2 = d0Var.f176985a;
                    if (i1Var2 != null && i1Var2.i()) {
                        z16 = true;
                    }
                    if (z16) {
                        d0Var.h();
                        break;
                    }
                }
                break;
        }
    }
}
