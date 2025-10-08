package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class u0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.ya f85006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f85007e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Preference f85008f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f85009g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f85010h;

    public u0(AppBrandAuthorizeUI appBrandAuthorizeUI, wq4.ya yaVar, String str, Preference preference, com.tencent.mm.ui.base.preference.r rVar) {
        this.f85010h = appBrandAuthorizeUI;
        this.f85006d = yaVar;
        this.f85007e = str;
        this.f85008f = preference;
        this.f85009g = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f85006d.f415025f = 2;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.f85007e);
        t0 t0Var = new t0(this);
        String[] strArr = AppBrandAuthorizeUI.Y;
        this.f85010h.c7(arrayList, t0Var);
    }
}
