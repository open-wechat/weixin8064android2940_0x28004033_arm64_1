package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes14.dex */
final class zzic implements Runnable {
    private final /* synthetic */ String val$name;
    private final /* synthetic */ String zzanh;
    private final /* synthetic */ String zzanj;
    private final /* synthetic */ zzhk zzanw;
    private final /* synthetic */ long zzany;
    private final /* synthetic */ Bundle zzaoe;
    private final /* synthetic */ boolean zzaof;
    private final /* synthetic */ boolean zzaog;
    private final /* synthetic */ boolean zzaoh;

    public zzic(zzhk zzhkVar, String str, String str2, long j16, Bundle bundle, boolean z16, boolean z17, boolean z18, String str3) {
        this.zzanw = zzhkVar;
        this.zzanh = str;
        this.val$name = str2;
        this.zzany = j16;
        this.zzaoe = bundle;
        this.zzaof = z16;
        this.zzaog = z17;
        this.zzaoh = z18;
        this.zzanj = str3;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.zzanw.zzb(this.zzanh, this.val$name, this.zzany, this.zzaoe, this.zzaof, this.zzaog, this.zzaoh, this.zzanj);
    }
}
