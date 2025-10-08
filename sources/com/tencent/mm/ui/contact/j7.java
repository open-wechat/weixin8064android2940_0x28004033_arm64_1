package com.tencent.mm.ui.contact;

import com.tencent.mm.ui.contact.OpenIMAddressUI;

/* loaded from: classes7.dex */
public class j7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenIMAddressUI.OpenIMAddressUIFragment f194043d;

    public j7(OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment) {
        this.f194043d = openIMAddressUIFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f194043d.f193594e.setSelection(0);
    }
}
