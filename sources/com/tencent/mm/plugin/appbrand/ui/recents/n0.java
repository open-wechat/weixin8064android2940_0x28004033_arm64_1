package com.tencent.mm.plugin.appbrand.ui.recents;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public class n0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f84899d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f84900e;

    /* renamed from: f */
    public final /* synthetic */ p0 f84901f;

    public n0(p0 p0Var, ArrayList arrayList, ArrayList arrayList2) {
        this.f84901f = p0Var;
        this.f84899d = arrayList;
        this.f84900e = arrayList2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandLauncherRecentsList.V(this.f84901f.f84908d, this.f84899d, this.f84900e, true);
    }
}
