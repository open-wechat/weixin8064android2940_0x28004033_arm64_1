package com.tencent.mm.view.manager;

/* loaded from: classes10.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f200318d;

    /* renamed from: e */
    public final /* synthetic */ SmileyPanelManager$9 f200319e;

    public n(SmileyPanelManager$9 smileyPanelManager$9, String str) {
        this.f200319e = smileyPanelManager$9;
        this.f200318d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f200319e.f200263d.c(this.f200318d);
    }
}
