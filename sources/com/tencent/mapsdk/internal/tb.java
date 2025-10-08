package com.tencent.mapsdk.internal;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.tmsqmsp.oaid2.IVendorCallback;
import com.tencent.tmsqmsp.oaid2.VendorManager;

/* loaded from: classes15.dex */
public final class tb {

    /* renamed from: a, reason: collision with root package name */
    private static final String f32996a = "TMS-Oaid";

    /* renamed from: b, reason: collision with root package name */
    private static String f32997b = "";

    /* renamed from: c, reason: collision with root package name */
    private static boolean f32998c = true;

    /* renamed from: d, reason: collision with root package name */
    private static IVendorCallback f32999d = new IVendorCallback() { // from class: com.tencent.mapsdk.internal.tb.1
        @Override // com.tencent.tmsqmsp.oaid2.IVendorCallback
        public final void onResult(boolean z16, String str, String str2) {
            boolean unused = tb.f32998c = z16;
            if (z16) {
                String unused2 = tb.f32997b = str2;
            }
        }
    };

    public static String a(Context context) {
        if (!f32998c) {
            return "undefined";
        }
        if (!TextUtils.isEmpty(f32997b) && f32998c) {
            return f32997b;
        }
        try {
            new VendorManager().getVendorInfo(context, f32999d);
        } catch (Exception unused) {
        }
        return f32997b;
    }
}
