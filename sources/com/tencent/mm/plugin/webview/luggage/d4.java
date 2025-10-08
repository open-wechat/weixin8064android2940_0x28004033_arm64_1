package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class d4 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f172132a;

    /* renamed from: b, reason: collision with root package name */
    public final String f172133b;

    /* renamed from: c, reason: collision with root package name */
    public final String f172134c;

    /* renamed from: d, reason: collision with root package name */
    public final String f172135d;

    /* renamed from: e, reason: collision with root package name */
    public final String f172136e;

    /* renamed from: f, reason: collision with root package name */
    public final String f172137f;

    /* renamed from: g, reason: collision with root package name */
    public final String f172138g;

    /* renamed from: h, reason: collision with root package name */
    public final String f172139h = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);

    public d4(Bundle bundle) {
        this.f172132a = bundle.getBoolean("close_window_confirm_dialog_switch");
        this.f172133b = bundle.getString("close_window_confirm_dialog_title_cn");
        this.f172134c = bundle.getString("close_window_confirm_dialog_title_eng");
        this.f172135d = bundle.getString("close_window_confirm_dialog_ok_cn");
        this.f172136e = bundle.getString("close_window_confirm_dialog_ok_eng");
        this.f172137f = bundle.getString("close_window_confirm_dialog_cancel_cn");
        this.f172138g = bundle.getString("close_window_confirm_dialog_cancel_eng");
    }
}
