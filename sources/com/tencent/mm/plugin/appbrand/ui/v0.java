package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes13.dex */
public class v0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.ya f85030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Preference f85031e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f85032f;

    public v0(AppBrandAuthorizeUI appBrandAuthorizeUI, wq4.ya yaVar, Preference preference, com.tencent.mm.ui.base.preference.r rVar) {
        this.f85030d = yaVar;
        this.f85031e = preference;
        this.f85032f = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f85030d.f415025f = 1;
        ((CheckBoxPreference) this.f85031e).W(true);
        ((com.tencent.mm.ui.base.preference.h0) this.f85032f).notifyDataSetChanged();
    }
}
