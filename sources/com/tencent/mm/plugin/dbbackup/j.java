package com.tencent.mm.plugin.dbbackup;

import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class j implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f91502a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f91503b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f91504c;

    public j(b bVar, ProgressDialog progressDialog, long j16, Context context) {
        this.f91502a = progressDialog;
        this.f91503b = j16;
        this.f91504c = context;
    }

    @Override // com.tencent.mm.plugin.dbbackup.a
    public void onResult(int i16) {
        x3.h(new i(this, i16));
    }
}
