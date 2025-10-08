package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.wearable.ChannelIOException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public final class zzbj extends InputStream {
    private final InputStream zzcv;
    private volatile zzav zzcw;

    public zzbj(InputStream inputStream) {
        this.zzcv = (InputStream) Preconditions.checkNotNull(inputStream);
    }

    private final int zza(int i16) throws ChannelIOException {
        zzav zzavVar;
        if (i16 != -1 || (zzavVar = this.zzcw) == null) {
            return i16;
        }
        throw new ChannelIOException("Channel closed unexpectedly before stream was finished", zzavVar.zzg, zzavVar.zzcj);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.zzcv.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zzcv.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i16) {
        this.zzcv.mark(i16);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.zzcv.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() {
        return zza(this.zzcv.read());
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        this.zzcv.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j16) {
        return this.zzcv.skip(j16);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return zza(this.zzcv.read(bArr));
    }

    public final void zza(zzav zzavVar) {
        this.zzcw = (zzav) Preconditions.checkNotNull(zzavVar);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i16, int i17) {
        return zza(this.zzcv.read(bArr, i16, i17));
    }
}
