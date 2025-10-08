package com.tencent.mm.plugin.appbrand.service;

import android.content.Context;
import com.eclipsesource.mmv8.snapshot.CreateSnapshotResult;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ICommLibReader f83493d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ICommLibReader iCommLibReader) {
        super(0);
        this.f83493d = iCommLibReader;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ICommLibReader iCommLibReader = this.f83493d;
        return com.tencent.mm.plugin.appbrand.jsruntime.n0.a(context, iCommLibReader != null ? iCommLibReader.i() : 0, true, com.tencent.mm.plugin.appbrand.jsruntime.u1.a(), true, null, null, false, CreateSnapshotResult.Success.INVALID_CONTEXT_INDEX, ((Boolean) d31.p.f207730c.e()).booleanValue(), !((Boolean) d31.n.f207728c.e()).booleanValue(), true, 10, null, null);
    }
}
