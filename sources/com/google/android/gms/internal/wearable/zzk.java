package com.google.android.gms.internal.wearable;

/* loaded from: classes14.dex */
public final class zzk {
    private final byte[] buffer;
    private final int zzgr;
    private final int zzgs;
    private int zzgt;
    private int zzgu;
    private int zzgv;
    private int zzgw;
    private int zzgy;
    private int zzgx = Integer.MAX_VALUE;
    private int zzgz = 64;
    private int zzha = 67108864;

    private zzk(byte[] bArr, int i16, int i17) {
        this.buffer = bArr;
        this.zzgr = i16;
        int i18 = i17 + i16;
        this.zzgt = i18;
        this.zzgs = i18;
        this.zzgv = i16;
    }

    public static zzk zza(byte[] bArr, int i16, int i17) {
        return new zzk(bArr, 0, i17);
    }

    private final void zzh(int i16) throws zzs {
        if (i16 < 0) {
            throw zzs.zzv();
        }
        int i17 = this.zzgv;
        int i18 = i17 + i16;
        int i19 = this.zzgx;
        if (i18 > i19) {
            zzh(i19 - i17);
            throw zzs.zzu();
        }
        if (i16 > this.zzgt - i17) {
            throw zzs.zzu();
        }
        this.zzgv = i17 + i16;
    }

    private final void zzo() {
        int i16 = this.zzgt + this.zzgu;
        this.zzgt = i16;
        int i17 = this.zzgx;
        if (i16 <= i17) {
            this.zzgu = 0;
            return;
        }
        int i18 = i16 - i17;
        this.zzgu = i18;
        this.zzgt = i16 - i18;
    }

    private final byte zzq() throws zzs {
        int i16 = this.zzgv;
        if (i16 == this.zzgt) {
            throw zzs.zzu();
        }
        byte[] bArr = this.buffer;
        this.zzgv = i16 + 1;
        return bArr[i16];
    }

    public final int getPosition() {
        return this.zzgv - this.zzgr;
    }

    public final byte[] readBytes() throws zzs {
        int iZzk = zzk();
        if (iZzk < 0) {
            throw zzs.zzv();
        }
        if (iZzk == 0) {
            return zzw.zzhy;
        }
        int i16 = this.zzgt;
        int i17 = this.zzgv;
        if (iZzk > i16 - i17) {
            throw zzs.zzu();
        }
        byte[] bArr = new byte[iZzk];
        System.arraycopy(this.buffer, i17, bArr, 0, iZzk);
        this.zzgv += iZzk;
        return bArr;
    }

    public final String readString() throws zzs {
        int iZzk = zzk();
        if (iZzk < 0) {
            throw zzs.zzv();
        }
        int i16 = this.zzgt;
        int i17 = this.zzgv;
        if (iZzk > i16 - i17) {
            throw zzs.zzu();
        }
        String str = new String(this.buffer, i17, iZzk, zzr.UTF_8);
        this.zzgv += iZzk;
        return str;
    }

    public final byte[] zzb(int i16, int i17) {
        if (i17 == 0) {
            return zzw.zzhy;
        }
        byte[] bArr = new byte[i17];
        System.arraycopy(this.buffer, this.zzgr + i16, bArr, 0, i17);
        return bArr;
    }

    public final void zzc(int i16) throws zzs {
        if (this.zzgw != i16) {
            throw new zzs("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final boolean zzd(int i16) throws zzs {
        int iZzj;
        int i17 = i16 & 7;
        if (i17 == 0) {
            zzk();
            return true;
        }
        if (i17 == 1) {
            zzn();
            return true;
        }
        if (i17 == 2) {
            zzh(zzk());
            return true;
        }
        if (i17 != 3) {
            if (i17 == 4) {
                return false;
            }
            if (i17 != 5) {
                throw new zzs("Protocol message tag had invalid wire type.");
            }
            zzm();
            return true;
        }
        do {
            iZzj = zzj();
            if (iZzj == 0) {
                break;
            }
        } while (zzd(iZzj));
        zzc(((i16 >>> 3) << 3) | 4);
        return true;
    }

    public final int zze(int i16) throws zzs {
        if (i16 < 0) {
            throw zzs.zzv();
        }
        int i17 = i16 + this.zzgv;
        int i18 = this.zzgx;
        if (i17 > i18) {
            throw zzs.zzu();
        }
        this.zzgx = i17;
        zzo();
        return i18;
    }

    public final void zzf(int i16) {
        this.zzgx = i16;
        zzo();
    }

    public final void zzg(int i16) {
        zzc(i16, this.zzgw);
    }

    public final int zzj() throws zzs {
        if (this.zzgv == this.zzgt) {
            this.zzgw = 0;
            return 0;
        }
        int iZzk = zzk();
        this.zzgw = iZzk;
        if (iZzk != 0) {
            return iZzk;
        }
        throw new zzs("Protocol message contained an invalid tag (zero).");
    }

    public final int zzk() throws zzs {
        int i16;
        byte bZzq = zzq();
        if (bZzq >= 0) {
            return bZzq;
        }
        int i17 = bZzq & 127;
        byte bZzq2 = zzq();
        if (bZzq2 >= 0) {
            i16 = bZzq2 << 7;
        } else {
            i17 |= (bZzq2 & 127) << 7;
            byte bZzq3 = zzq();
            if (bZzq3 >= 0) {
                i16 = bZzq3 << 14;
            } else {
                i17 |= (bZzq3 & 127) << 14;
                byte bZzq4 = zzq();
                if (bZzq4 < 0) {
                    int i18 = i17 | ((bZzq4 & 127) << 21);
                    byte bZzq5 = zzq();
                    int i19 = i18 | (bZzq5 << 28);
                    if (bZzq5 >= 0) {
                        return i19;
                    }
                    for (int i26 = 0; i26 < 5; i26++) {
                        if (zzq() >= 0) {
                            return i19;
                        }
                    }
                    throw zzs.zzw();
                }
                i16 = bZzq4 << 21;
            }
        }
        return i17 | i16;
    }

    public final long zzl() throws zzs {
        long j16 = 0;
        for (int i16 = 0; i16 < 64; i16 += 7) {
            j16 |= (r3 & 127) << i16;
            if ((zzq() & 128) == 0) {
                return j16;
            }
        }
        throw zzs.zzw();
    }

    public final int zzm() throws zzs {
        return (zzq() & 255) | ((zzq() & 255) << 8) | ((zzq() & 255) << 16) | ((zzq() & 255) << 24);
    }

    public final long zzn() throws zzs {
        return ((zzq() & 255) << 8) | (zzq() & 255) | ((zzq() & 255) << 16) | ((zzq() & 255) << 24) | ((zzq() & 255) << 32) | ((zzq() & 255) << 40) | ((zzq() & 255) << 48) | ((zzq() & 255) << 56);
    }

    public final int zzp() {
        int i16 = this.zzgx;
        if (i16 == Integer.MAX_VALUE) {
            return -1;
        }
        return i16 - this.zzgv;
    }

    public final void zza(zzt zztVar) throws zzs {
        int iZzk = zzk();
        if (this.zzgy >= this.zzgz) {
            throw new zzs("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iZze = zze(iZzk);
        this.zzgy++;
        zztVar.zza(this);
        zzc(0);
        this.zzgy--;
        zzf(iZze);
    }

    public final void zzc(int i16, int i17) {
        int i18 = this.zzgv;
        int i19 = this.zzgr;
        if (i16 > i18 - i19) {
            int i26 = this.zzgv - this.zzgr;
            StringBuilder sb6 = new StringBuilder(50);
            sb6.append("Position ");
            sb6.append(i16);
            sb6.append(" is beyond current ");
            sb6.append(i26);
            throw new IllegalArgumentException(sb6.toString());
        }
        if (i16 >= 0) {
            this.zzgv = i19 + i16;
            this.zzgw = i17;
        } else {
            StringBuilder sb7 = new StringBuilder(24);
            sb7.append("Bad position ");
            sb7.append(i16);
            throw new IllegalArgumentException(sb7.toString());
        }
    }
}
