package com.tencent.liteapp.framework.dynamic_module;

import com.tencent.kinda.framework.widget.base.MMKProgressDialogImpl;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f27513a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static volatile MMKProgressDialogImpl f27514b;

    public final synchronized void a(boolean z16) {
        m2.j("MicroMsg.PayLoadingManager", "showPayLoading " + z16, null);
        if (z16 && f27514b != null) {
            m2.j("MicroMsg.PayLoadingManager", "Loading dialog already showing, skipping", null);
            return;
        }
        if (!z16 && f27514b == null) {
            m2.j("MicroMsg.PayLoadingManager", "Loading dialog already hidden, skipping", null);
            return;
        }
        if (z16) {
            f27514b = new MMKProgressDialogImpl();
            new a();
            MMKProgressDialogImpl mMKProgressDialogImpl = f27514b;
            if (mMKProgressDialogImpl != null) {
                mMKProgressDialogImpl.showPayGlobalLoading(true);
            }
            m2.j("MicroMsg.PayLoadingManager", "Payment loading dialog shown", null);
        } else {
            MMKProgressDialogImpl mMKProgressDialogImpl2 = f27514b;
            if (mMKProgressDialogImpl2 != null) {
                mMKProgressDialogImpl2.dismiss();
            }
            f27514b = null;
            m2.j("MicroMsg.PayLoadingManager", "Payment loading dialog dismissed", null);
        }
    }
}
