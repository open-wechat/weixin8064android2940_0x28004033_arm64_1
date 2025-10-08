package com.tencent.mm.plugin.appbrand.ui;

import android.content.SharedPreferences;
import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final z2 f85133d = new z2();

    public z2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean zH = it.h();
        oh5.g gVar = d4.f84428a;
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("libiao", 4);
        kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("enable_fake_native_profile_skyline", zH);
        editorEdit.commit();
        return oh5.f0.f319900a;
    }
}
