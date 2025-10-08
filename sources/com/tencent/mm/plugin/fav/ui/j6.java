package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes3.dex */
public class j6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavTagEditUI f95529d;

    public j6(FavTagEditUI favTagEditUI) {
        this.f95529d = favTagEditUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavTagEditUI favTagEditUI = this.f95529d;
        favTagEditUI.f94871h.q();
        favTagEditUI.showVKB();
    }
}
