package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class dj extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ SettingsPermissionIndexUI f151500d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f151501e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(SettingsPermissionIndexUI settingsPermissionIndexUI, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f151500d = settingsPermissionIndexUI;
        this.f151501e = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Object[] objArr = {com.tencent.mm.sdk.platformtools.k2.d(), this.f151501e.f292782d, "setting", 0, 0};
        SettingsPermissionIndexUI settingsPermissionIndexUI = this.f151500d;
        String string = settingsPermissionIndexUI.getString(R.string.gbc, objArr);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        SettingsPermissionIndexUI.M6(settingsPermissionIndexUI, string);
        return oh5.f0.f319900a;
    }
}
