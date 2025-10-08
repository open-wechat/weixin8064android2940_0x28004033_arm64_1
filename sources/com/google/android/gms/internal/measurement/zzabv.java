package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzabv {
    private final byte[] buffer;
    private int zzbri;
    private final int zzbwp;
    private final int zzbwq;
    private int zzbwr;
    private int zzbws;
    private int zzbwt;
    private int zzbwu;
    private int zzbrk = Integer.MAX_VALUE;
    private int zzbrd = 64;
    private int zzbre = 67108864;

    private zzabv(byte[] bArr, int i16, int i17) {
        this.buffer = bArr;
        this.zzbwp = i16;
        int i18 = i17 + i16;
        this.zzbwr = i18;
        this.zzbwq = i18;
        this.zzbws = i16;
    }

    public static zzabv zza(byte[] bArr, int i16, int i17) {
        return new zzabv(bArr, 0, i17);
    }

    private final void zzan(int i16) throws zzacd {
        if (i16 < 0) {
            throw zzacd.zzvi();
        }
        int i17 = this.zzbws;
        int i18 = i17 + i16;
        int i19 = this.zzbrk;
        if (i18 > i19) {
            zzan(i19 - i17);
            throw zzacd.zzvh();
        }
        if (i16 > this.zzbwr - i17) {
            throw zzacd.zzvh();
        }
        this.zzbws = i17 + i16;
    }

    public static zzabv zzi(byte[] bArr) {
        return zza(bArr, 0, bArr.length);
    }

    private final void zzta() {
        int i16 = this.zzbwr + this.zzbri;
        this.zzbwr = i16;
        int i17 = this.zzbrk;
        if (i16 <= i17) {
            this.zzbri = 0;
            return;
        }
        int i18 = i16 - i17;
        this.zzbri = i18;
        this.zzbwr = i16 - i18;
    }

    private final byte zzvd() throws zzacd {
        int i16 = this.zzbws;
        if (i16 == this.zzbwr) {
            throw zzacd.zzvh();
        }
        byte[] bArr = this.buffer;
        this.zzbws = i16 + 1;
        return bArr[i16];
    }

    public final int getPosition() {
        return this.zzbws - this.zzbwp;
    }

    public final String readString() throws zzacd {
        int iZzuy = zzuy();
        if (iZzuy < 0) {
            throw zzacd.zzvi();
        }
        int i16 = this.zzbwr;
        int i17 = this.zzbws;
        if (iZzuy > i16 - i17) {
            throw zzacd.zzvh();
        }
        String str = new String(this.buffer, i17, iZzuy, zzacc.UTF_8);
        this.zzbws += iZzuy;
        return str;
    }

    public final int zzaf(int i16) throws zzacd {
        if (i16 < 0) {
            throw zzacd.zzvi();
        }
        int i17 = i16 + this.zzbws;
        int i18 = this.zzbrk;
        if (i17 > i18) {
            throw zzacd.zzvh();
        }
        this.zzbrk = i17;
        zzta();
        return i18;
    }

    public final void zzaj(int i16) throws zzacd {
        if (this.zzbwt != i16) {
            throw new zzacd("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final boolean zzak(int i16) throws zzacd {
        int iZzuw;
        int i17 = i16 & 7;
        if (i17 == 0) {
            zzuy();
            return true;
        }
        if (i17 == 1) {
            zzvb();
            return true;
        }
        if (i17 == 2) {
            zzan(zzuy());
            return true;
        }
        if (i17 != 3) {
            if (i17 == 4) {
                return false;
            }
            if (i17 != 5) {
                throw new zzacd("Protocol message tag had invalid wire type.");
            }
            zzva();
            return true;
        }
        do {
            iZzuw = zzuw();
            if (iZzuw == 0) {
                break;
            }
        } while (zzak(iZzuw));
        zzaj(((i16 >>> 3) << 3) | 4);
        return true;
    }

    public final void zzal(int i16) {
        this.zzbrk = i16;
        zzta();
    }

    public final void zzam(int i16) {
        zzd(i16, this.zzbwt);
    }

    public final byte[] zzc(int i16, int i17) {
        if (i17 == 0) {
            return zzach.zzbxs;
        }
        byte[] bArr = new byte[i17];
        System.arraycopy(this.buffer, this.zzbwp + i16, bArr, 0, i17);
        return bArr;
    }

    public final void zzd(int i16, int i17) {
        int i18 = this.zzbws;
        int i19 = this.zzbwp;
        if (i16 > i18 - i19) {
            int i26 = this.zzbws - this.zzbwp;
            StringBuilder sb6 = new StringBuilder(50);
            sb6.append("Position ");
            sb6.append(i16);
            sb6.append(" is beyond current ");
            sb6.append(i26);
            throw new IllegalArgumentException(sb6.toString());
        }
        if (i16 >= 0) {
            this.zzbws = i19 + i16;
            this.zzbwt = i17;
        } else {
            StringBuilder sb7 = new StringBuilder(24);
            sb7.append("Bad position ");
            sb7.append(i16);
            throw new IllegalArgumentException(sb7.toString());
        }
    }

    public final int zzuw() throws zzacd {
        if (this.zzbws == this.zzbwr) {
            this.zzbwt = 0;
            return 0;
        }
        int iZzuy = zzuy();
        this.zzbwt = iZzuy;
        if (iZzuy != 0) {
            return iZzuy;
        }
        throw new zzacd("Protocol message contained an invalid tag (zero).");
    }

    public final boolean zzux() {
        return zzuy() != 0;
    }

    public final int zzuy() throws zzacd {
        int i16;
        byte bZzvd = zzvd();
        if (bZzvd >= 0) {
            return bZzvd;
        }
        int i17 = bZzvd & 127;
        byte bZzvd2 = zzvd();
        if (bZzvd2 >= 0) {
            i16 = bZzvd2 << 7;
        } else {
            i17 |= (bZzvd2 & 127) << 7;
            byte bZzvd3 = zzvd();
            if (bZzvd3 >= 0) {
                i16 = bZzvd3 << 14;
            } else {
                i17 |= (bZzvd3 & 127) << 14;
                byte bZzvd4 = zzvd();
                if (bZzvd4 < 0) {
                    int i18 = i17 | ((bZzvd4 & 127) << 21);
                    byte bZzvd5 = zzvd();
                    int i19 = i18 | (bZzvd5 << 28);
                    if (bZzvd5 >= 0) {
                        return i19;
                    }
                    for (int i26 = 0; i26 < 5; i26++) {
                        if (zzvd() >= 0) {
                            return i19;
                        }
                    }
                    throw zzacd.zzvj();
                }
                i16 = bZzvd4 << 21;
            }
        }
        return i17 | i16;
    }

    public final long zzuz() throws zzacd {
        long j16 = 0;
        for (int i16 = 0; i16 < 64; i16 += 7) {
            j16 |= (r3 & 127) << i16;
            if ((zzvd() & 128) == 0) {
                return j16;
            }
        }
        throw zzacd.zzvj();
    }

    public final int zzva() throws zzacd {
        return (zzvd() & 255) | ((zzvd() & 255) << 8) | ((zzvd() & 255) << 16) | ((zzvd() & 255) << 24);
    }

    public final long zzvb() throws zzacd {
        return ((zzvd() & 255) << 8) | (zzvd() & 255) | ((zzvd() & 255) << 16) | ((zzvd() & 255) << 24) | ((zzvd() & 255) << 32) | ((zzvd() & 255) << 40) | ((zzvd() & 255) << 48) | ((zzvd() & 255) << 56);
    }

    public final int zzvc() {
        int i16 = this.zzbrk;
        if (i16 == Integer.MAX_VALUE) {
            return -1;
        }
        return i16 - this.zzbws;
    }

    public final void zza(zzace zzaceVar) throws zzacd {
        int iZzuy = zzuy();
        if (this.zzbwu >= this.zzbrd) {
            throw zzacd.zzvk();
        }
        int iZzaf = zzaf(iZzuy);
        this.zzbwu++;
        zzaceVar.zzb(this);
        zzaj(0);
        this.zzbwu--;
        zzal(iZzaf);
    }

    public final void zza(zzace zzaceVar, int i16) throws zzacd {
        int i17 = this.zzbwu;
        if (i17 >= this.zzbrd) {
            throw zzacd.zzvk();
        }
        this.zzbwu = i17 + 1;
        zzaceVar.zzb(this);
        zzaj((i16 << 3) | 4);
        this.zzbwu--;
    }
}
