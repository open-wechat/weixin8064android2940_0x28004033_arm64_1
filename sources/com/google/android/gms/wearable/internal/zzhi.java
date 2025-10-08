package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes11.dex */
final class zzhi implements Runnable {
    private final /* synthetic */ Uri zzco;
    private final /* synthetic */ boolean zzcp;
    private final /* synthetic */ String zzcs;
    private final /* synthetic */ BaseImplementation.ResultHolder zzfh;
    private final /* synthetic */ zzhg zzfi;

    public zzhi(zzhg zzhgVar, Uri uri, BaseImplementation.ResultHolder resultHolder, boolean z16, String str) {
        this.zzfi = zzhgVar;
        this.zzco = uri;
        this.zzfh = resultHolder;
        this.zzcp = z16;
        this.zzcs = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        BaseImplementation.ResultHolder resultHolder;
        Status status;
        Log.isLoggable("WearableClient", 2);
        if ("file".equals(this.zzco.getScheme())) {
            File file = new File(this.zzco.getPath());
            try {
                ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, (this.zzcp ? TPMediaCodecProfileLevel.HEVCHighTierLevel62 : 0) | Build.SUPPORT_SEND_MUSIC_VIDEO_MESSAGE);
                try {
                    try {
                        ((zzep) this.zzfi.getService()).zza(new zzhf(this.zzfh), this.zzcs, parcelFileDescriptorOpen);
                        try {
                            return;
                        } catch (IOException unused) {
                            return;
                        }
                    } catch (RemoteException unused2) {
                        this.zzfh.setFailedResult(new Status(8));
                        try {
                            parcelFileDescriptorOpen.close();
                            return;
                        } catch (IOException unused3) {
                            return;
                        }
                    }
                } finally {
                    try {
                        parcelFileDescriptorOpen.close();
                    } catch (IOException unused4) {
                    }
                }
            } catch (FileNotFoundException unused5) {
                new StringBuilder(String.valueOf(file).length() + 49);
                resultHolder = this.zzfh;
                status = new Status(13);
            }
        } else {
            resultHolder = this.zzfh;
            status = new Status(10, "Channel.receiveFile used with non-file URI");
        }
        resultHolder.setFailedResult(status);
    }
}
