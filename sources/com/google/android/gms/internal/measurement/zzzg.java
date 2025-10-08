package com.google.android.gms.internal.measurement;

/* loaded from: classes11.dex */
final class zzzg extends zzze {
    private final byte[] buffer;
    private int limit;
    private int pos;
    private final boolean zzbrh;
    private int zzbri;
    private int zzbrj;
    private int zzbrk;

    /* JADX INFO: Access modifiers changed from: private */
    zzzg(byte[] bArr, int i16, int i17, boolean z16) {
        super();
        this.zzbrk = Integer.MAX_VALUE;
        this.buffer = bArr;
        this.limit = i17 + i16;
        this.pos = i16;
        this.zzbrj = i16;
        this.zzbrh = z16;
    }

    private final void zzta() {
        int i16 = this.limit + this.zzbri;
        this.limit = i16;
        int i17 = i16 - this.zzbrj;
        int i18 = this.zzbrk;
        if (i17 <= i18) {
            this.zzbri = 0;
            return;
        }
        int i19 = i17 - i18;
        this.zzbri = i19;
        this.limit = i16 - i19;
    }

    public final int zzaf(int i16) {
        if (i16 < 0) {
            throw zzzt.zztn();
        }
        int iZzsz = i16 + zzsz();
        int i17 = this.zzbrk;
        if (iZzsz > i17) {
            throw zzzt.zztm();
        }
        this.zzbrk = iZzsz;
        zzta();
        return i17;
    }

    @Override // com.google.android.gms.internal.measurement.zzze
    public final int zzsz() {
        return this.pos - this.zzbrj;
    }

    public /* synthetic */ zzzg(byte[] bArr, int i16, int i17, boolean z16, zzzf zzzfVar) {
        this(bArr, i16, i17, false);
    }
}
