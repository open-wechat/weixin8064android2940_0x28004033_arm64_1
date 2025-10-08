package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes7.dex */
public final class t2 {

    /* renamed from: a, reason: collision with root package name */
    public static final t2 f141332a = new t2();

    /* renamed from: b, reason: collision with root package name */
    public static String f141333b = "mmkv_multitalk_status_monitor";

    public final r4 a() {
        r4 r4VarH = r4.H(f141333b);
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return r4VarH;
    }

    public final void b() {
        if (a().getInt("mmkv_multitalk_status_notAllowRecovery", 0) == 1) {
            return;
        }
        a().remove("mmkv_multitalk_status");
        a().remove("mmkv_multitalk_status_notAllowRecovery");
        a().remove("mmkv_multitalk_member_list");
    }
}
