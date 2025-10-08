package com.tencent.mm.plugin.dbbackup;

import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.x3;
import nt0.yb;

/* loaded from: classes10.dex */
public class d implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yb f91473a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f91474b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f91475c;

    public d(b bVar, yb ybVar, ProgressDialog progressDialog, Context context) {
        this.f91473a = ybVar;
        this.f91474b = progressDialog;
        this.f91475c = context;
    }

    @Override // com.tencent.mm.plugin.dbbackup.a
    public void onResult(int i16) {
        this.f91473a.b();
        x3.h(new c(this, i16));
    }
}
