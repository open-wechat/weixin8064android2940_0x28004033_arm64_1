package com.tencent.mm.plugin.appbrand.jsapi.nfc;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static String f77528a = null;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f77529b = true;

    /* renamed from: c, reason: collision with root package name */
    public static final v0 f77530c = new b();

    public static void a(String str, int i16, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        m2.j("MicroMsg.HCEEventLogic", "HCEEventLogic sendHCEEventToMM appId: %s, eventType: %d", str, Integer.valueOf(i16));
        new HCEEventLogic$SendHCEEventToMMTask(str, i16, bundle, null).d();
    }
}
