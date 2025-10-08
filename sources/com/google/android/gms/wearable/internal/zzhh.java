package com.google.android.gms.wearable.internal;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
final class zzhh implements Callable<Boolean> {
    private final /* synthetic */ byte[] zzee;
    private final /* synthetic */ ParcelFileDescriptor zzfg;

    public zzhh(zzhg zzhgVar, ParcelFileDescriptor parcelFileDescriptor, byte[] bArr) {
        this.zzfg = parcelFileDescriptor;
        this.zzee = bArr;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: zzd */
    public final Boolean call() throws IOException {
        if (Log.isLoggable("WearableClient", 3)) {
            new StringBuilder(String.valueOf(this.zzfg).length() + 36);
        }
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(this.zzfg);
        try {
            try {
                autoCloseOutputStream.write(this.zzee);
                autoCloseOutputStream.flush();
                if (Log.isLoggable("WearableClient", 3)) {
                    new StringBuilder(String.valueOf(this.zzfg).length() + 27);
                }
                return Boolean.TRUE;
            } catch (IOException unused) {
                new StringBuilder(String.valueOf(this.zzfg).length() + 36);
                try {
                    if (Log.isLoggable("WearableClient", 3)) {
                        new StringBuilder(String.valueOf(this.zzfg).length() + 24);
                    }
                    autoCloseOutputStream.close();
                } catch (IOException unused2) {
                }
                return Boolean.FALSE;
            }
        } finally {
            try {
                if (Log.isLoggable("WearableClient", 3)) {
                    new StringBuilder(String.valueOf(this.zzfg).length() + 24);
                }
                autoCloseOutputStream.close();
            } catch (IOException unused3) {
            }
        }
    }
}
