package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;

/* loaded from: classes3.dex */
public class qa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f95697d;

    public qa(pa paVar, Dialog dialog) {
        this.f95697d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95697d.dismiss();
    }

    public String toString() {
        return super.toString() + "|batchAddFavTags";
    }
}
