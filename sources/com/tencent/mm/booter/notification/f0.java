package com.tencent.mm.booter.notification;

import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.LauncherUI;

/* loaded from: classes9.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f60573d;

    public f0(int i16) {
        this.f60573d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f60573d;
        try {
            Bundle bundle = new Bundle();
            bundle.putString("package", a3.f181961b);
            bundle.putString("class", LauncherUI.class.getName());
            bundle.putInt("badgenumber", i16);
            h0.f60581d = a3.f181960a.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, bundle) != null;
            m2.j("MicroMsg.BusinessNotification", "huawei badge: %d, %b", Integer.valueOf(i16), Boolean.valueOf(h0.f60581d));
        } catch (Exception e16) {
            m2.j("MicroMsg.BusinessNotification", "no huawei badge", null);
            m2.e("MicroMsg.BusinessNotification", "no badge" + e16.toString(), null);
            h0.f60581d = false;
        }
    }
}
