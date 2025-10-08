package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes13.dex */
public class w0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.ya f85064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Preference f85065e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f85066f;

    public w0(AppBrandAuthorizeUI appBrandAuthorizeUI, wq4.ya yaVar, Preference preference, com.tencent.mm.ui.base.preference.r rVar) {
        this.f85064d = yaVar;
        this.f85065e = preference;
        this.f85066f = rVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f85064d.f415025f = 1;
        ((CheckBoxPreference) this.f85065e).W(true);
        ((com.tencent.mm.ui.base.preference.h0) this.f85066f).notifyDataSetChanged();
    }
}
