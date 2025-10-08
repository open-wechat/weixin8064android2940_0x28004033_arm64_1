package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes14.dex */
final class zzji extends zzem {
    private final /* synthetic */ zzjh zzapx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzji(zzjh zzjhVar, zzhi zzhiVar) {
        super(zzhiVar);
        this.zzapx = zzjhVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzem
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        zzjh zzjhVar = this.zzapx;
        zzjhVar.zzab();
        zzjhVar.zzge().zzit().zzg("Session started, time", Long.valueOf(zzjhVar.zzbt().elapsedRealtime()));
        zzjhVar.zzgf().zzakk.set(false);
        zzjhVar.zzfu().zza("auto", "_s", new Bundle());
        zzjhVar.zzgf().zzakl.set(zzjhVar.zzbt().currentTimeMillis());
    }
}
