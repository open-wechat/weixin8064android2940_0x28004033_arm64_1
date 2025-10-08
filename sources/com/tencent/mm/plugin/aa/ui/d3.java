package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fs2.c f68409d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f68410e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68411f;

    public d3(LaunchAAUI launchAAUI, fs2.c cVar, ArrayList arrayList) {
        this.f68411f = launchAAUI;
        this.f68409d = cVar;
        this.f68410e = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        LaunchAAUI launchAAUI = this.f68411f;
        if (launchAAUI.f68339u1) {
            Dialog dialog = launchAAUI.f68337t1;
            if (dialog != null && dialog.isShowing()) {
                launchAAUI.f68337t1.dismiss();
            }
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(this.f68409d);
            launchAAUI.f68339u1 = false;
            ArrayList arrayList = this.f68410e;
            arrayList.clear();
            launchAAUI.d7(arrayList);
        }
    }
}
