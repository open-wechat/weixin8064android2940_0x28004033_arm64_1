package com.tencent.mm.plugin.appbrand.ui;

import android.content.SharedPreferences;
import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final y2 f85114d = new y2();

    public y2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = false;
        if (d4.g()) {
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("libiao", 4);
            kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
            z16 = sharedPreferences.getBoolean("enable_fake_native_profile_skyline", false);
        }
        it.f204089d = z16;
        return oh5.f0.f319900a;
    }
}
