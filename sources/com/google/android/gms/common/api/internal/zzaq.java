package com.google.android.gms.common.api.internal;

import com.google.android.gms.signin.internal.BaseSignInCallbacks;
import com.google.android.gms.signin.internal.SignInResponse;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
final class zzaq extends BaseSignInCallbacks {
    private final WeakReference<zzaj> zzhw;

    public zzaq(zzaj zzajVar) {
        this.zzhw = new WeakReference<>(zzajVar);
    }

    @Override // com.google.android.gms.signin.internal.BaseSignInCallbacks, com.google.android.gms.signin.internal.ISignInCallbacks
    public final void onSignInComplete(SignInResponse signInResponse) {
        zzaj zzajVar = this.zzhw.get();
        if (zzajVar == null) {
            return;
        }
        zzajVar.zzhf.zza(new zzar(this, zzajVar, zzajVar, signInResponse));
    }
}
