package com.tencent.mm.plugin.dbbackup;

import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class f implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f91487a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f91488b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f91489c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f91490d;

    public f(b bVar, ProgressDialog progressDialog, boolean z16, long j16, Context context) {
        this.f91487a = progressDialog;
        this.f91488b = z16;
        this.f91489c = j16;
        this.f91490d = context;
    }

    @Override // com.tencent.mm.plugin.dbbackup.a
    public void onResult(int i16) {
        x3.h(new e(this, i16));
    }
}
