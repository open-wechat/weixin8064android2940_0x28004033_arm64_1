package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.weui.base.preference.CheckBoxPreference;
import java.util.HashSet;

/* loaded from: classes8.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandDebugUI f84269d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(AppBrandDebugUI appBrandDebugUI) {
        super(1);
        this.f84269d = appBrandDebugUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        kf5.g gVar = this.f84269d.A;
        HashSet hashSet = gVar.f289133g;
        if (!hashSet.contains("pref_key_prefer_packed_develop_lib")) {
            hashSet.add("pref_key_prefer_packed_develop_lib");
            gVar.notifyDataSetChanged();
        }
        int i16 = com.tencent.mm.plugin.appbrand.appcache.f8.f71145a;
        it.f204089d = !com.tencent.mm.sdk.platformtools.r4.H("__appbrand_comm_lib__prefs").getBoolean("disable_develop_lib", false);
        return oh5.f0.f319900a;
    }
}
