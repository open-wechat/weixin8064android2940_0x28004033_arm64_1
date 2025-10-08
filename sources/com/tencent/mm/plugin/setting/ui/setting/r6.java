package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes9.dex */
public class r6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBoxPreference f151959d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f151960e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SettingsAboutSystemUI f151961f;

    public r6(SettingsAboutSystemUI settingsAboutSystemUI, CheckBoxPreference checkBoxPreference, boolean z16) {
        this.f151961f = settingsAboutSystemUI;
        this.f151959d = checkBoxPreference;
        this.f151960e = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f151959d.W(this.f151960e);
        ((com.tencent.mm.ui.base.preference.h0) this.f151961f.f150888f).notifyDataSetChanged();
    }
}
