package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class d3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f176997d;

    /* renamed from: e */
    public final /* synthetic */ int f176998e;

    /* renamed from: f */
    public final /* synthetic */ int f176999f;

    /* renamed from: g */
    public final /* synthetic */ String f177000g;

    /* renamed from: h */
    public final /* synthetic */ Bundle f177001h;

    /* renamed from: i */
    public final /* synthetic */ o3 f177002i;

    public d3(o3 o3Var, int i16, int i17, int i18, String str, Bundle bundle) {
        this.f177002i = o3Var;
        this.f176997d = i16;
        this.f176998e = i17;
        this.f176999f = i18;
        this.f177000g = str;
        this.f177001h = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            t3 t3Var = this.f177002i.f177313f;
            int i16 = this.f176997d;
            int i17 = this.f176998e;
            int i18 = this.f176999f;
            String str = this.f177000g;
            Bundle bundle = this.f177001h;
            if (bundle == null) {
                bundle = new Bundle();
            }
            t3.D(t3Var, i16, i17, i18, str, bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWebViewClient", e16.getMessage(), null);
        }
    }
}
