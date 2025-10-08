package com.tencent.mm.ui.contact;

import com.tencent.mm.ui.contact.SelectContactUI;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class la implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f194071d;

    public la(SelectContactUI selectContactUI, SelectContactUI.AnonymousClass1 anonymousClass1) {
        this.f194071d = new WeakReference(selectContactUI);
    }

    @Override // java.lang.Runnable
    public void run() {
        SelectContactUI selectContactUI = (SelectContactUI) this.f194071d.get();
        if (selectContactUI == null) {
            return;
        }
        selectContactUI.moveTaskToBack(true);
    }
}
