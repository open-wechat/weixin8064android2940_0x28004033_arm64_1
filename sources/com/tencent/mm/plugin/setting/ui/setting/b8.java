package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.Arrays;
import wq4.ni6;

/* loaded from: classes4.dex */
public final class b8 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsAuthUI f151413d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f151414e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ni6 f151415f;

    public b8(SettingsAuthUI settingsAuthUI, int i16, ni6 ni6Var) {
        this.f151413d = settingsAuthUI;
        this.f151414e = i16;
        this.f151415f = ni6Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        if (menuItem.getItemId() == 1) {
            SettingsAuthUI settingsAuthUI = this.f151413d;
            settingsAuthUI.f150944t = this.f151414e;
            mp3.f fVar = mp3.f.f306155a;
            ni6 ni6Var = this.f151415f;
            fVar.a(202, ni6Var);
            settingsAuthUI.getClass();
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) settingsAuthUI.getContext(), 1, true);
            String string = settingsAuthUI.getResources().getString(R.string.ipe);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            Object[] objArr = new Object[1];
            String str = ni6Var.f405678e;
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            String str2 = String.format(string, Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            i1Var.q(str2, 17, is4.a.b(settingsAuthUI, 14));
            i1Var.f198461i = new l8(settingsAuthUI);
            i1Var.f198469q = new m8(ni6Var, settingsAuthUI);
            i1Var.u();
        }
    }
}
