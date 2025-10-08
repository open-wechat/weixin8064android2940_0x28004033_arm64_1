package com.google.android.gms.auth;

import android.os.IBinder;
import java.util.List;

/* loaded from: classes11.dex */
final class zzj implements zzm<List<AccountChangeEvent>> {
    private final /* synthetic */ String zzu;
    private final /* synthetic */ int zzv;

    public zzj(String str, int i16) {
        this.zzu = str;
        this.zzv = i16;
    }

    @Override // com.google.android.gms.auth.zzm
    public final /* synthetic */ List<AccountChangeEvent> zze(IBinder iBinder) {
        return ((AccountChangeEventsResponse) zzg.zzd(com.google.android.gms.internal.auth.zzi.zzd(iBinder).zzd(new AccountChangeEventsRequest().setAccountName(this.zzu).setEventIndex(this.zzv)))).getEvents();
    }
}
