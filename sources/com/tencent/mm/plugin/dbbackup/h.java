package com.tencent.mm.plugin.dbbackup;

import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class h implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f91497a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f91498b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f91499c;

    public h(b bVar, ProgressDialog progressDialog, long j16, Context context) {
        this.f91497a = progressDialog;
        this.f91498b = j16;
        this.f91499c = context;
    }

    @Override // com.tencent.mm.plugin.dbbackup.a
    public void onResult(int i16) {
        x3.h(new g(this, i16));
    }
}
