package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f84931d;

    /* renamed from: e */
    public final /* synthetic */ w f84932e;

    public v(w wVar, ArrayList arrayList) {
        this.f84932e = wVar;
        this.f84931d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f84932e;
        LoadMoreRecyclerView loadMoreRecyclerView = wVar.f84939e.f84784w;
        if (loadMoreRecyclerView != null) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (g4.a1.b(loadMoreRecyclerView)) {
                if (wVar.f84939e.f84784w.D0()) {
                    wVar.f84939e.B.obtainMessage(2, this).sendToTarget();
                } else {
                    AppBrandLauncherRecentsList.W(wVar.f84939e, this.f84931d);
                }
            }
        }
    }
}
