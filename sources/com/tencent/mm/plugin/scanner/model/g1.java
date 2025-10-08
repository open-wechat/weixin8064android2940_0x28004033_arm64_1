package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes4.dex */
public final class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f149547d;

    public g1(String str) {
        this.f149547d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f149547d;
        if (str.length() > 0) {
            h1 h1Var = h1.f149559a;
            Integer numA = h1.a(h1Var, str, "(.*close=[0-9]+)", "close");
            r4 r4Var = h1.f149567i;
            if (r4Var != null) {
                r4Var.putBoolean("scan_config_disable_scan_product", numA != null && numA.intValue() > 0);
            }
            Integer numA2 = h1.a(h1Var, str, "(time_interval=[0-9]+)", "time_interval");
            if (numA2 == null || numA2.intValue() < 1000) {
                r4 r4Var2 = h1.f149567i;
                if (r4Var2 != null) {
                    r4Var2.remove("scan_config_request_time_interval");
                }
            } else {
                r4 r4Var3 = h1.f149567i;
                if (r4Var3 != null) {
                    r4Var3.putInt("scan_config_request_time_interval", numA2.intValue());
                }
            }
            Integer numA3 = h1.a(h1Var, str, "(upload_timeout=[0-9]+)", "upload_timeout");
            if (numA3 == null || numA3.intValue() < 5000) {
                r4 r4Var4 = h1.f149567i;
                if (r4Var4 != null) {
                    r4Var4.remove("scan_config_upload_timeout");
                }
            } else {
                r4 r4Var5 = h1.f149567i;
                if (r4Var5 != null) {
                    r4Var5.putInt("scan_config_upload_timeout", numA3.intValue());
                }
            }
            Integer numA4 = h1.a(h1Var, str, "(retrieval_timeout=[0-9]+)", "retrieval_timeout");
            if (numA4 == null || numA4.intValue() < 5000) {
                r4 r4Var6 = h1.f149567i;
                if (r4Var6 != null) {
                    r4Var6.remove("scan_config_retrieval_timeout");
                }
            } else {
                r4 r4Var7 = h1.f149567i;
                if (r4Var7 != null) {
                    r4Var7.putInt("scan_config_retrieval_timeout", numA4.intValue());
                }
            }
            Integer numA5 = h1.a(h1Var, str, "(wait_max_frame=[0-9]+)", "wait_max_frame");
            if (numA5 != null) {
                r4 r4Var8 = h1.f149567i;
                if (r4Var8 != null) {
                    r4Var8.putInt("scan_config_server_detect_frame_count", numA5.intValue());
                }
            } else {
                r4 r4Var9 = h1.f149567i;
                if (r4Var9 != null) {
                    r4Var9.remove("scan_config_server_detect_frame_count");
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanFastFocusEngineManager", "updateScanProductServerConfig closeScanProduct: %s, requestInterval: %s, uploadTimeout: %s, retrievalTimeout: %s, serverDetectFrame: %s", numA, numA2, numA3, numA4, numA5);
        }
    }
}
