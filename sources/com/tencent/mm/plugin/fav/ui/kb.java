package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class kb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ lb f95556d;

    public kb(lb lbVar) {
        this.f95556d = lbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95556d.f95582g.dismiss();
    }

    public String toString() {
        return super.toString() + "|batchDelFavItems";
    }
}
