package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class cj extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ SettingsPermissionIndexUI f151456d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f151457e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(SettingsPermissionIndexUI settingsPermissionIndexUI, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f151456d = settingsPermissionIndexUI;
        this.f151457e = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Object[] objArr = {"infopage", this.f151457e.f292782d};
        SettingsPermissionIndexUI settingsPermissionIndexUI = this.f151456d;
        String string = settingsPermissionIndexUI.getString(R.string.gba, objArr);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        SettingsPermissionIndexUI.M6(settingsPermissionIndexUI, string);
        return oh5.f0.f319900a;
    }
}
