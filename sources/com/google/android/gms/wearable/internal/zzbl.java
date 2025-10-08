package com.google.android.gms.wearable.internal;

import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.wearable.ChannelIOException;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes11.dex */
public final class zzbl extends OutputStream {
    private volatile zzav zzcw;
    private final OutputStream zzcy;

    public zzbl(OutputStream outputStream) {
        this.zzcy = (OutputStream) Preconditions.checkNotNull(outputStream);
    }

    private final IOException zza(IOException iOException) {
        zzav zzavVar = this.zzcw;
        if (zzavVar == null) {
            return iOException;
        }
        Log.isLoggable("ChannelOutputStream", 2);
        return new ChannelIOException("Channel closed unexpectedly before stream was finished", zzavVar.zzg, zzavVar.zzcj);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            this.zzcy.close();
        } catch (IOException e16) {
            throw zza(e16);
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        try {
            this.zzcy.flush();
        } catch (IOException e16) {
            throw zza(e16);
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i16) throws IOException {
        try {
            this.zzcy.write(i16);
        } catch (IOException e16) {
            throw zza(e16);
        }
    }

    public final void zzc(zzav zzavVar) {
        this.zzcw = zzavVar;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        try {
            this.zzcy.write(bArr);
        } catch (IOException e16) {
            throw zza(e16);
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i16, int i17) throws IOException {
        try {
            this.zzcy.write(bArr, i16, i17);
        } catch (IOException e16) {
            throw zza(e16);
        }
    }
}
