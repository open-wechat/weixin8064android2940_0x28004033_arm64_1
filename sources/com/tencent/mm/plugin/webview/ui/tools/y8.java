package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class y8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f177489d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f177490e;

    /* renamed from: f */
    public final /* synthetic */ n7 f177491f;

    public y8(n7 n7Var, int i16, Bundle bundle) {
        this.f177491f = n7Var;
        this.f177489d = i16;
        this.f177490e = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        n7 n7Var = this.f177491f;
        if (n7Var.f175795e.get() != null) {
            WeakReference weakReference = n7Var.f175795e;
            if (((WebViewUI) weakReference.get()).isFinishing() || ((WebViewUI) weakReference.get()).f173760g == null) {
                return;
            }
            StringBuilder sb6 = new StringBuilder("setMenuItemsVisible, actionCode = ");
            int i16 = this.f177489d;
            sb6.append(i16);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewStubCallbackAIDLStub", sb6.toString(), null);
            HashSet hashSet = new HashSet();
            String url = ((WebViewUI) weakReference.get()).f173760g.getUrl();
            if (i16 == 3003 || i16 == 3004) {
                hashSet.add("menuItem:share:brand");
                hashSet.add("menuItem:share:appMessage");
                hashSet.add("menuItem:share:dataMessage");
                hashSet.add("menuItem:share:timeline");
                hashSet.add("menuItem:favorite");
                hashSet.add("menuItem:profile");
                hashSet.add("menuItem:addContact");
                hashSet.add("menuItem:copyUrl");
                hashSet.add("menuItem:openWithSafari");
                hashSet.add("menuItem:share:email");
                hashSet.add("menuItem:delete");
                hashSet.add("menuItem:editTag");
                hashSet.add("menuItem:readMode");
                hashSet.add("menuItem:originPage");
                hashSet.add("menuItem:share:qq");
                hashSet.add("menuItem:share:weiboApp");
                hashSet.add("menuItem:share:QZone");
                hashSet.add("menuItem:share:facebook");
                hashSet.add("menuItem:share:enterprise");
                hashSet.add("menuItem:share:wework");
                hashSet.add("menuItem:share:wework_LOCAL");
                hashSet.add("menuItem:share:weread");
                hashSet.add("menuItem:addShortcut");
                hashSet.add("menuItem:haoKan");
                hashSet.add("menuItem:cancelHaoKan");
                hashSet.add("menuItem:recentRead");
                hashSet.add("menuItem:underline");
            } else {
                Bundle bundle = this.f177490e;
                if (bundle == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewStubCallbackAIDLStub", "setMenuItemsVisible data is null.", null);
                }
                ArrayList<String> stringArrayList = bundle.getStringArrayList("menu_item_list");
                if (stringArrayList == null || stringArrayList.size() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewStubCallbackAIDLStub", "setMenuItemsVisible menuItems is null or nil.", null);
                    return;
                }
                hashSet.addAll(stringArrayList);
                hashSet.remove("menuItem:exposeArticle");
                hashSet.remove("menuItem:keepTop");
                hashSet.remove("menuItem:cancelKeepTop");
                if (i16 != 3001) {
                    hashSet.remove("menuItem:profile");
                }
                hashSet.remove("menuItem:addContact");
                if (!((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).o(url)) {
                    hashSet.remove("menuItem:setFont");
                    hashSet.remove("menuItem:refresh");
                }
            }
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) ((HashMap) ((WebViewUI) weakReference.get()).f173764h2.f173836b).get(url);
            switch (i16) {
                case 3001:
                case 3003:
                    if (sparseBooleanArray == null) {
                        sparseBooleanArray = new SparseBooleanArray();
                        ((HashMap) ((WebViewUI) weakReference.get()).f173764h2.f173836b).put(url, sparseBooleanArray);
                        ((WebViewUI) weakReference.get()).f173764h2.z(url, n7Var.j());
                    }
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        int iJ1 = com.tencent.mm.sdk.platformtools.x8.j1((Integer) ((HashMap) ((WebViewUI) weakReference.get()).f173764h2.f173837c).get(it.next()), -1);
                        if (iJ1 >= 0) {
                            sparseBooleanArray.put(iJ1, true);
                        }
                    }
                    a6 a6Var = ((WebViewUI) weakReference.get()).f173764h2;
                    if (a6Var.A()) {
                        a6Var.f0();
                        break;
                    }
                    break;
                case 3002:
                case 3004:
                    if (sparseBooleanArray != null) {
                        Iterator it5 = hashSet.iterator();
                        while (it5.hasNext()) {
                            int iJ12 = com.tencent.mm.sdk.platformtools.x8.j1((Integer) ((HashMap) ((WebViewUI) weakReference.get()).f173764h2.f173837c).get(it5.next()), -1);
                            if (iJ12 >= 0) {
                                sparseBooleanArray.delete(iJ12);
                            }
                        }
                        a6 a6Var2 = ((WebViewUI) weakReference.get()).f173764h2;
                        if (a6Var2.A()) {
                            a6Var2.f0();
                            break;
                        }
                    }
                    break;
            }
        }
    }
}
