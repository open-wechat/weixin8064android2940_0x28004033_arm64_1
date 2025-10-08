package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;

/* loaded from: classes11.dex */
final class zzd extends DialogRedirect {
    private final /* synthetic */ int val$requestCode;
    private final /* synthetic */ Intent zzsh;
    private final /* synthetic */ LifecycleFragment zzsi;

    public zzd(Intent intent, LifecycleFragment lifecycleFragment, int i16) {
        this.zzsh = intent;
        this.zzsi = lifecycleFragment;
        this.val$requestCode = i16;
    }

    @Override // com.google.android.gms.common.internal.DialogRedirect
    public final void redirect() {
        Intent intent = this.zzsh;
        if (intent != null) {
            this.zzsi.startActivityForResult(intent, this.val$requestCode);
        }
    }
}
