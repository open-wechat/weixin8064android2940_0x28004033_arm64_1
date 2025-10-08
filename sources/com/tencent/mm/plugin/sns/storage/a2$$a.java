package com.tencent.mm.plugin.sns.storage;

import android.os.CancellationSignal;

/* loaded from: classes4.dex */
public final /* synthetic */ class a2$$a implements CancellationSignal.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wcdb.support.CancellationSignal f156216a;

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        this.f156216a.cancel();
    }
}
