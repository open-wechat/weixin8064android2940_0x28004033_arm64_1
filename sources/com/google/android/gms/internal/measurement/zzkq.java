package com.google.android.gms.internal.measurement;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.appbrand.jsapi.webview.t;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;

/* loaded from: classes14.dex */
public final class zzkq extends zzaby<zzkq> {
    private static volatile zzkq[] zzatg;
    public Integer zzath = null;
    public zzkn[] zzati = zzkn.zzll();
    public zzks[] zzatj = zzks.zzlo();
    public Long zzatk = null;
    public Long zzatl = null;
    public Long zzatm = null;
    public Long zzatn = null;
    public Long zzato = null;
    public String zzatp = null;
    public String zzatq = null;
    public String zzatr = null;
    public String zzafn = null;
    public Integer zzats = null;
    public String zzadt = null;
    public String zzti = null;
    public String zzth = null;
    public Long zzatt = null;
    public Long zzatu = null;
    public String zzatv = null;
    public Boolean zzatw = null;
    public String zzadl = null;
    public Long zzatx = null;
    public Integer zzaty = null;
    public String zzaek = null;
    public String zzadm = null;
    public Boolean zzatz = null;
    public zzkm[] zzaua = zzkm.zzlk();
    public String zzado = null;
    public Integer zzaub = null;
    private Integer zzauc = null;
    private Integer zzaud = null;
    public String zzaue = null;
    public Long zzauf = null;
    public Long zzaug = null;
    public String zzauh = null;
    private String zzaui = null;
    public Integer zzauj = null;

    public zzkq() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public static zzkq[] zzln() {
        if (zzatg == null) {
            synchronized (zzacc.zzbxg) {
                if (zzatg == null) {
                    zzatg = new zzkq[0];
                }
            }
        }
        return zzatg;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzkq)) {
            return false;
        }
        zzkq zzkqVar = (zzkq) obj;
        Integer num = this.zzath;
        if (num == null) {
            if (zzkqVar.zzath != null) {
                return false;
            }
        } else if (!num.equals(zzkqVar.zzath)) {
            return false;
        }
        if (!zzacc.equals(this.zzati, zzkqVar.zzati) || !zzacc.equals(this.zzatj, zzkqVar.zzatj)) {
            return false;
        }
        Long l16 = this.zzatk;
        if (l16 == null) {
            if (zzkqVar.zzatk != null) {
                return false;
            }
        } else if (!l16.equals(zzkqVar.zzatk)) {
            return false;
        }
        Long l17 = this.zzatl;
        if (l17 == null) {
            if (zzkqVar.zzatl != null) {
                return false;
            }
        } else if (!l17.equals(zzkqVar.zzatl)) {
            return false;
        }
        Long l18 = this.zzatm;
        if (l18 == null) {
            if (zzkqVar.zzatm != null) {
                return false;
            }
        } else if (!l18.equals(zzkqVar.zzatm)) {
            return false;
        }
        Long l19 = this.zzatn;
        if (l19 == null) {
            if (zzkqVar.zzatn != null) {
                return false;
            }
        } else if (!l19.equals(zzkqVar.zzatn)) {
            return false;
        }
        Long l26 = this.zzato;
        if (l26 == null) {
            if (zzkqVar.zzato != null) {
                return false;
            }
        } else if (!l26.equals(zzkqVar.zzato)) {
            return false;
        }
        String str = this.zzatp;
        if (str == null) {
            if (zzkqVar.zzatp != null) {
                return false;
            }
        } else if (!str.equals(zzkqVar.zzatp)) {
            return false;
        }
        String str2 = this.zzatq;
        if (str2 == null) {
            if (zzkqVar.zzatq != null) {
                return false;
            }
        } else if (!str2.equals(zzkqVar.zzatq)) {
            return false;
        }
        String str3 = this.zzatr;
        if (str3 == null) {
            if (zzkqVar.zzatr != null) {
                return false;
            }
        } else if (!str3.equals(zzkqVar.zzatr)) {
            return false;
        }
        String str4 = this.zzafn;
        if (str4 == null) {
            if (zzkqVar.zzafn != null) {
                return false;
            }
        } else if (!str4.equals(zzkqVar.zzafn)) {
            return false;
        }
        Integer num2 = this.zzats;
        if (num2 == null) {
            if (zzkqVar.zzats != null) {
                return false;
            }
        } else if (!num2.equals(zzkqVar.zzats)) {
            return false;
        }
        String str5 = this.zzadt;
        if (str5 == null) {
            if (zzkqVar.zzadt != null) {
                return false;
            }
        } else if (!str5.equals(zzkqVar.zzadt)) {
            return false;
        }
        String str6 = this.zzti;
        if (str6 == null) {
            if (zzkqVar.zzti != null) {
                return false;
            }
        } else if (!str6.equals(zzkqVar.zzti)) {
            return false;
        }
        String str7 = this.zzth;
        if (str7 == null) {
            if (zzkqVar.zzth != null) {
                return false;
            }
        } else if (!str7.equals(zzkqVar.zzth)) {
            return false;
        }
        Long l27 = this.zzatt;
        if (l27 == null) {
            if (zzkqVar.zzatt != null) {
                return false;
            }
        } else if (!l27.equals(zzkqVar.zzatt)) {
            return false;
        }
        Long l28 = this.zzatu;
        if (l28 == null) {
            if (zzkqVar.zzatu != null) {
                return false;
            }
        } else if (!l28.equals(zzkqVar.zzatu)) {
            return false;
        }
        String str8 = this.zzatv;
        if (str8 == null) {
            if (zzkqVar.zzatv != null) {
                return false;
            }
        } else if (!str8.equals(zzkqVar.zzatv)) {
            return false;
        }
        Boolean bool = this.zzatw;
        if (bool == null) {
            if (zzkqVar.zzatw != null) {
                return false;
            }
        } else if (!bool.equals(zzkqVar.zzatw)) {
            return false;
        }
        String str9 = this.zzadl;
        if (str9 == null) {
            if (zzkqVar.zzadl != null) {
                return false;
            }
        } else if (!str9.equals(zzkqVar.zzadl)) {
            return false;
        }
        Long l29 = this.zzatx;
        if (l29 == null) {
            if (zzkqVar.zzatx != null) {
                return false;
            }
        } else if (!l29.equals(zzkqVar.zzatx)) {
            return false;
        }
        Integer num3 = this.zzaty;
        if (num3 == null) {
            if (zzkqVar.zzaty != null) {
                return false;
            }
        } else if (!num3.equals(zzkqVar.zzaty)) {
            return false;
        }
        String str10 = this.zzaek;
        if (str10 == null) {
            if (zzkqVar.zzaek != null) {
                return false;
            }
        } else if (!str10.equals(zzkqVar.zzaek)) {
            return false;
        }
        String str11 = this.zzadm;
        if (str11 == null) {
            if (zzkqVar.zzadm != null) {
                return false;
            }
        } else if (!str11.equals(zzkqVar.zzadm)) {
            return false;
        }
        Boolean bool2 = this.zzatz;
        if (bool2 == null) {
            if (zzkqVar.zzatz != null) {
                return false;
            }
        } else if (!bool2.equals(zzkqVar.zzatz)) {
            return false;
        }
        if (!zzacc.equals(this.zzaua, zzkqVar.zzaua)) {
            return false;
        }
        String str12 = this.zzado;
        if (str12 == null) {
            if (zzkqVar.zzado != null) {
                return false;
            }
        } else if (!str12.equals(zzkqVar.zzado)) {
            return false;
        }
        Integer num4 = this.zzaub;
        if (num4 == null) {
            if (zzkqVar.zzaub != null) {
                return false;
            }
        } else if (!num4.equals(zzkqVar.zzaub)) {
            return false;
        }
        Integer num5 = this.zzauc;
        if (num5 == null) {
            if (zzkqVar.zzauc != null) {
                return false;
            }
        } else if (!num5.equals(zzkqVar.zzauc)) {
            return false;
        }
        Integer num6 = this.zzaud;
        if (num6 == null) {
            if (zzkqVar.zzaud != null) {
                return false;
            }
        } else if (!num6.equals(zzkqVar.zzaud)) {
            return false;
        }
        String str13 = this.zzaue;
        if (str13 == null) {
            if (zzkqVar.zzaue != null) {
                return false;
            }
        } else if (!str13.equals(zzkqVar.zzaue)) {
            return false;
        }
        Long l36 = this.zzauf;
        if (l36 == null) {
            if (zzkqVar.zzauf != null) {
                return false;
            }
        } else if (!l36.equals(zzkqVar.zzauf)) {
            return false;
        }
        Long l37 = this.zzaug;
        if (l37 == null) {
            if (zzkqVar.zzaug != null) {
                return false;
            }
        } else if (!l37.equals(zzkqVar.zzaug)) {
            return false;
        }
        String str14 = this.zzauh;
        if (str14 == null) {
            if (zzkqVar.zzauh != null) {
                return false;
            }
        } else if (!str14.equals(zzkqVar.zzauh)) {
            return false;
        }
        String str15 = this.zzaui;
        if (str15 == null) {
            if (zzkqVar.zzaui != null) {
                return false;
            }
        } else if (!str15.equals(zzkqVar.zzaui)) {
            return false;
        }
        Integer num7 = this.zzauj;
        if (num7 == null) {
            if (zzkqVar.zzauj != null) {
                return false;
            }
        } else if (!num7.equals(zzkqVar.zzauj)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzkqVar.zzbww);
        }
        zzaca zzacaVar2 = zzkqVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        Integer num = this.zzath;
        int iHashCode = 0;
        int iHashCode2 = ((((((-1033079920) + (num == null ? 0 : num.hashCode())) * 31) + zzacc.hashCode(this.zzati)) * 31) + zzacc.hashCode(this.zzatj)) * 31;
        Long l16 = this.zzatk;
        int iHashCode3 = (iHashCode2 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.zzatl;
        int iHashCode4 = (iHashCode3 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.zzatm;
        int iHashCode5 = (iHashCode4 + (l18 == null ? 0 : l18.hashCode())) * 31;
        Long l19 = this.zzatn;
        int iHashCode6 = (iHashCode5 + (l19 == null ? 0 : l19.hashCode())) * 31;
        Long l26 = this.zzato;
        int iHashCode7 = (iHashCode6 + (l26 == null ? 0 : l26.hashCode())) * 31;
        String str = this.zzatp;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zzatq;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zzatr;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zzafn;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.zzats;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.zzadt;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.zzti;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.zzth;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l27 = this.zzatt;
        int iHashCode16 = (iHashCode15 + (l27 == null ? 0 : l27.hashCode())) * 31;
        Long l28 = this.zzatu;
        int iHashCode17 = (iHashCode16 + (l28 == null ? 0 : l28.hashCode())) * 31;
        String str8 = this.zzatv;
        int iHashCode18 = (iHashCode17 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool = this.zzatw;
        int iHashCode19 = (iHashCode18 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str9 = this.zzadl;
        int iHashCode20 = (iHashCode19 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l29 = this.zzatx;
        int iHashCode21 = (iHashCode20 + (l29 == null ? 0 : l29.hashCode())) * 31;
        Integer num3 = this.zzaty;
        int iHashCode22 = (iHashCode21 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str10 = this.zzaek;
        int iHashCode23 = (iHashCode22 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.zzadm;
        int iHashCode24 = (iHashCode23 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool2 = this.zzatz;
        int iHashCode25 = (((iHashCode24 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + zzacc.hashCode(this.zzaua)) * 31;
        String str12 = this.zzado;
        int iHashCode26 = (iHashCode25 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num4 = this.zzaub;
        int iHashCode27 = (iHashCode26 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.zzauc;
        int iHashCode28 = (iHashCode27 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.zzaud;
        int iHashCode29 = (iHashCode28 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str13 = this.zzaue;
        int iHashCode30 = (iHashCode29 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Long l36 = this.zzauf;
        int iHashCode31 = (iHashCode30 + (l36 == null ? 0 : l36.hashCode())) * 31;
        Long l37 = this.zzaug;
        int iHashCode32 = (iHashCode31 + (l37 == null ? 0 : l37.hashCode())) * 31;
        String str14 = this.zzauh;
        int iHashCode33 = (iHashCode32 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.zzaui;
        int iHashCode34 = (iHashCode33 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Integer num7 = this.zzauj;
        int iHashCode35 = (iHashCode34 + (num7 == null ? 0 : num7.hashCode())) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode = this.zzbww.hashCode();
        }
        return iHashCode35 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        Integer num = this.zzath;
        if (num != null) {
            iZza += zzabw.zzf(1, num.intValue());
        }
        zzkn[] zzknVarArr = this.zzati;
        int i16 = 0;
        if (zzknVarArr != null && zzknVarArr.length > 0) {
            int i17 = 0;
            while (true) {
                zzkn[] zzknVarArr2 = this.zzati;
                if (i17 >= zzknVarArr2.length) {
                    break;
                }
                zzkn zzknVar = zzknVarArr2[i17];
                if (zzknVar != null) {
                    iZza += zzabw.zzb(2, zzknVar);
                }
                i17++;
            }
        }
        zzks[] zzksVarArr = this.zzatj;
        if (zzksVarArr != null && zzksVarArr.length > 0) {
            int i18 = 0;
            while (true) {
                zzks[] zzksVarArr2 = this.zzatj;
                if (i18 >= zzksVarArr2.length) {
                    break;
                }
                zzks zzksVar = zzksVarArr2[i18];
                if (zzksVar != null) {
                    iZza += zzabw.zzb(3, zzksVar);
                }
                i18++;
            }
        }
        Long l16 = this.zzatk;
        if (l16 != null) {
            iZza += zzabw.zzc(4, l16.longValue());
        }
        Long l17 = this.zzatl;
        if (l17 != null) {
            iZza += zzabw.zzc(5, l17.longValue());
        }
        Long l18 = this.zzatm;
        if (l18 != null) {
            iZza += zzabw.zzc(6, l18.longValue());
        }
        Long l19 = this.zzato;
        if (l19 != null) {
            iZza += zzabw.zzc(7, l19.longValue());
        }
        String str = this.zzatp;
        if (str != null) {
            iZza += zzabw.zzc(8, str);
        }
        String str2 = this.zzatq;
        if (str2 != null) {
            iZza += zzabw.zzc(9, str2);
        }
        String str3 = this.zzatr;
        if (str3 != null) {
            iZza += zzabw.zzc(10, str3);
        }
        String str4 = this.zzafn;
        if (str4 != null) {
            iZza += zzabw.zzc(11, str4);
        }
        Integer num2 = this.zzats;
        if (num2 != null) {
            iZza += zzabw.zzf(12, num2.intValue());
        }
        String str5 = this.zzadt;
        if (str5 != null) {
            iZza += zzabw.zzc(13, str5);
        }
        String str6 = this.zzti;
        if (str6 != null) {
            iZza += zzabw.zzc(14, str6);
        }
        String str7 = this.zzth;
        if (str7 != null) {
            iZza += zzabw.zzc(16, str7);
        }
        Long l26 = this.zzatt;
        if (l26 != null) {
            iZza += zzabw.zzc(17, l26.longValue());
        }
        Long l27 = this.zzatu;
        if (l27 != null) {
            iZza += zzabw.zzc(18, l27.longValue());
        }
        String str8 = this.zzatv;
        if (str8 != null) {
            iZza += zzabw.zzc(19, str8);
        }
        Boolean bool = this.zzatw;
        if (bool != null) {
            bool.booleanValue();
            iZza += zzabw.zzaq(20) + 1;
        }
        String str9 = this.zzadl;
        if (str9 != null) {
            iZza += zzabw.zzc(21, str9);
        }
        Long l28 = this.zzatx;
        if (l28 != null) {
            iZza += zzabw.zzc(22, l28.longValue());
        }
        Integer num3 = this.zzaty;
        if (num3 != null) {
            iZza += zzabw.zzf(23, num3.intValue());
        }
        String str10 = this.zzaek;
        if (str10 != null) {
            iZza += zzabw.zzc(24, str10);
        }
        String str11 = this.zzadm;
        if (str11 != null) {
            iZza += zzabw.zzc(25, str11);
        }
        Long l29 = this.zzatn;
        if (l29 != null) {
            iZza += zzabw.zzc(26, l29.longValue());
        }
        Boolean bool2 = this.zzatz;
        if (bool2 != null) {
            bool2.booleanValue();
            iZza += zzabw.zzaq(28) + 1;
        }
        zzkm[] zzkmVarArr = this.zzaua;
        if (zzkmVarArr != null && zzkmVarArr.length > 0) {
            while (true) {
                zzkm[] zzkmVarArr2 = this.zzaua;
                if (i16 >= zzkmVarArr2.length) {
                    break;
                }
                zzkm zzkmVar = zzkmVarArr2[i16];
                if (zzkmVar != null) {
                    iZza += zzabw.zzb(29, zzkmVar);
                }
                i16++;
            }
        }
        String str12 = this.zzado;
        if (str12 != null) {
            iZza += zzabw.zzc(30, str12);
        }
        Integer num4 = this.zzaub;
        if (num4 != null) {
            iZza += zzabw.zzf(31, num4.intValue());
        }
        Integer num5 = this.zzauc;
        if (num5 != null) {
            iZza += zzabw.zzf(32, num5.intValue());
        }
        Integer num6 = this.zzaud;
        if (num6 != null) {
            iZza += zzabw.zzf(33, num6.intValue());
        }
        String str13 = this.zzaue;
        if (str13 != null) {
            iZza += zzabw.zzc(34, str13);
        }
        Long l36 = this.zzauf;
        if (l36 != null) {
            iZza += zzabw.zzc(35, l36.longValue());
        }
        Long l37 = this.zzaug;
        if (l37 != null) {
            iZza += zzabw.zzc(36, l37.longValue());
        }
        String str14 = this.zzauh;
        if (str14 != null) {
            iZza += zzabw.zzc(37, str14);
        }
        String str15 = this.zzaui;
        if (str15 != null) {
            iZza += zzabw.zzc(38, str15);
        }
        Integer num7 = this.zzauj;
        return num7 != null ? iZza + zzabw.zzf(39, num7.intValue()) : iZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzace
    public final /* synthetic */ zzace zzb(zzabv zzabvVar) throws zzacd {
        while (true) {
            int iZzuw = zzabvVar.zzuw();
            switch (iZzuw) {
                case 0:
                    return this;
                case 8:
                    this.zzath = Integer.valueOf(zzabvVar.zzuy());
                    break;
                case 18:
                    int iZzb = zzach.zzb(zzabvVar, 18);
                    zzkn[] zzknVarArr = this.zzati;
                    int length = zzknVarArr == null ? 0 : zzknVarArr.length;
                    int i16 = iZzb + length;
                    zzkn[] zzknVarArr2 = new zzkn[i16];
                    if (length != 0) {
                        System.arraycopy(zzknVarArr, 0, zzknVarArr2, 0, length);
                    }
                    while (length < i16 - 1) {
                        zzkn zzknVar = new zzkn();
                        zzknVarArr2[length] = zzknVar;
                        zzabvVar.zza(zzknVar);
                        zzabvVar.zzuw();
                        length++;
                    }
                    zzkn zzknVar2 = new zzkn();
                    zzknVarArr2[length] = zzknVar2;
                    zzabvVar.zza(zzknVar2);
                    this.zzati = zzknVarArr2;
                    break;
                case 26:
                    int iZzb2 = zzach.zzb(zzabvVar, 26);
                    zzks[] zzksVarArr = this.zzatj;
                    int length2 = zzksVarArr == null ? 0 : zzksVarArr.length;
                    int i17 = iZzb2 + length2;
                    zzks[] zzksVarArr2 = new zzks[i17];
                    if (length2 != 0) {
                        System.arraycopy(zzksVarArr, 0, zzksVarArr2, 0, length2);
                    }
                    while (length2 < i17 - 1) {
                        zzks zzksVar = new zzks();
                        zzksVarArr2[length2] = zzksVar;
                        zzabvVar.zza(zzksVar);
                        zzabvVar.zzuw();
                        length2++;
                    }
                    zzks zzksVar2 = new zzks();
                    zzksVarArr2[length2] = zzksVar2;
                    zzabvVar.zza(zzksVar2);
                    this.zzatj = zzksVarArr2;
                    break;
                case 32:
                    this.zzatk = Long.valueOf(zzabvVar.zzuz());
                    break;
                case 40:
                    this.zzatl = Long.valueOf(zzabvVar.zzuz());
                    break;
                case 48:
                    this.zzatm = Long.valueOf(zzabvVar.zzuz());
                    break;
                case 56:
                    this.zzato = Long.valueOf(zzabvVar.zzuz());
                    break;
                case 66:
                    this.zzatp = zzabvVar.readString();
                    break;
                case 74:
                    this.zzatq = zzabvVar.readString();
                    break;
                case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                    this.zzatr = zzabvVar.readString();
                    break;
                case 90:
                    this.zzafn = zzabvVar.readString();
                    break;
                case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                    this.zzats = Integer.valueOf(zzabvVar.zzuy());
                    break;
                case 106:
                    this.zzadt = zzabvVar.readString();
                    break;
                case 114:
                    this.zzti = zzabvVar.readString();
                    break;
                case 130:
                    this.zzth = zzabvVar.readString();
                    break;
                case 136:
                    this.zzatt = Long.valueOf(zzabvVar.zzuz());
                    break;
                case 144:
                    this.zzatu = Long.valueOf(zzabvVar.zzuz());
                    break;
                case 154:
                    this.zzatv = zzabvVar.readString();
                    break;
                case 160:
                    this.zzatw = Boolean.valueOf(zzabvVar.zzux());
                    break;
                case 170:
                    this.zzadl = zzabvVar.readString();
                    break;
                case 176:
                    this.zzatx = Long.valueOf(zzabvVar.zzuz());
                    break;
                case 184:
                    this.zzaty = Integer.valueOf(zzabvVar.zzuy());
                    break;
                case 194:
                    this.zzaek = zzabvVar.readString();
                    break;
                case 202:
                    this.zzadm = zzabvVar.readString();
                    break;
                case 208:
                    this.zzatn = Long.valueOf(zzabvVar.zzuz());
                    break;
                case 224:
                    this.zzatz = Boolean.valueOf(zzabvVar.zzux());
                    break;
                case 234:
                    int iZzb3 = zzach.zzb(zzabvVar, 234);
                    zzkm[] zzkmVarArr = this.zzaua;
                    int length3 = zzkmVarArr == null ? 0 : zzkmVarArr.length;
                    int i18 = iZzb3 + length3;
                    zzkm[] zzkmVarArr2 = new zzkm[i18];
                    if (length3 != 0) {
                        System.arraycopy(zzkmVarArr, 0, zzkmVarArr2, 0, length3);
                    }
                    while (length3 < i18 - 1) {
                        zzkm zzkmVar = new zzkm();
                        zzkmVarArr2[length3] = zzkmVar;
                        zzabvVar.zza(zzkmVar);
                        zzabvVar.zzuw();
                        length3++;
                    }
                    zzkm zzkmVar2 = new zzkm();
                    zzkmVarArr2[length3] = zzkmVar2;
                    zzabvVar.zza(zzkmVar2);
                    this.zzaua = zzkmVarArr2;
                    break;
                case 242:
                    this.zzado = zzabvVar.readString();
                    break;
                case 248:
                    this.zzaub = Integer.valueOf(zzabvVar.zzuy());
                    break;
                case 256:
                    this.zzauc = Integer.valueOf(zzabvVar.zzuy());
                    break;
                case CdnLogic.kGroupNoticeCDNAppType /* 264 */:
                    this.zzaud = Integer.valueOf(zzabvVar.zzuy());
                    break;
                case 274:
                    this.zzaue = zzabvVar.readString();
                    break;
                case CdnLogic.kAppTypeNewLife /* 280 */:
                    this.zzauf = Long.valueOf(zzabvVar.zzuz());
                    break;
                case 288:
                    this.zzaug = Long.valueOf(zzabvVar.zzuz());
                    break;
                case t.CTRL_INDEX /* 298 */:
                    this.zzauh = zzabvVar.readString();
                    break;
                case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET /* 306 */:
                    this.zzaui = zzabvVar.readString();
                    break;
                case 312:
                    this.zzauj = Integer.valueOf(zzabvVar.zzuy());
                    break;
                default:
                    if (!super.zza(zzabvVar, iZzuw)) {
                        return this;
                    }
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Integer num = this.zzath;
        if (num != null) {
            zzabwVar.zze(1, num.intValue());
        }
        zzkn[] zzknVarArr = this.zzati;
        int i16 = 0;
        if (zzknVarArr != null && zzknVarArr.length > 0) {
            int i17 = 0;
            while (true) {
                zzkn[] zzknVarArr2 = this.zzati;
                if (i17 >= zzknVarArr2.length) {
                    break;
                }
                zzkn zzknVar = zzknVarArr2[i17];
                if (zzknVar != null) {
                    zzabwVar.zza(2, zzknVar);
                }
                i17++;
            }
        }
        zzks[] zzksVarArr = this.zzatj;
        if (zzksVarArr != null && zzksVarArr.length > 0) {
            int i18 = 0;
            while (true) {
                zzks[] zzksVarArr2 = this.zzatj;
                if (i18 >= zzksVarArr2.length) {
                    break;
                }
                zzks zzksVar = zzksVarArr2[i18];
                if (zzksVar != null) {
                    zzabwVar.zza(3, zzksVar);
                }
                i18++;
            }
        }
        Long l16 = this.zzatk;
        if (l16 != null) {
            zzabwVar.zzb(4, l16.longValue());
        }
        Long l17 = this.zzatl;
        if (l17 != null) {
            zzabwVar.zzb(5, l17.longValue());
        }
        Long l18 = this.zzatm;
        if (l18 != null) {
            zzabwVar.zzb(6, l18.longValue());
        }
        Long l19 = this.zzato;
        if (l19 != null) {
            zzabwVar.zzb(7, l19.longValue());
        }
        String str = this.zzatp;
        if (str != null) {
            zzabwVar.zzb(8, str);
        }
        String str2 = this.zzatq;
        if (str2 != null) {
            zzabwVar.zzb(9, str2);
        }
        String str3 = this.zzatr;
        if (str3 != null) {
            zzabwVar.zzb(10, str3);
        }
        String str4 = this.zzafn;
        if (str4 != null) {
            zzabwVar.zzb(11, str4);
        }
        Integer num2 = this.zzats;
        if (num2 != null) {
            zzabwVar.zze(12, num2.intValue());
        }
        String str5 = this.zzadt;
        if (str5 != null) {
            zzabwVar.zzb(13, str5);
        }
        String str6 = this.zzti;
        if (str6 != null) {
            zzabwVar.zzb(14, str6);
        }
        String str7 = this.zzth;
        if (str7 != null) {
            zzabwVar.zzb(16, str7);
        }
        Long l26 = this.zzatt;
        if (l26 != null) {
            zzabwVar.zzb(17, l26.longValue());
        }
        Long l27 = this.zzatu;
        if (l27 != null) {
            zzabwVar.zzb(18, l27.longValue());
        }
        String str8 = this.zzatv;
        if (str8 != null) {
            zzabwVar.zzb(19, str8);
        }
        Boolean bool = this.zzatw;
        if (bool != null) {
            zzabwVar.zza(20, bool.booleanValue());
        }
        String str9 = this.zzadl;
        if (str9 != null) {
            zzabwVar.zzb(21, str9);
        }
        Long l28 = this.zzatx;
        if (l28 != null) {
            zzabwVar.zzb(22, l28.longValue());
        }
        Integer num3 = this.zzaty;
        if (num3 != null) {
            zzabwVar.zze(23, num3.intValue());
        }
        String str10 = this.zzaek;
        if (str10 != null) {
            zzabwVar.zzb(24, str10);
        }
        String str11 = this.zzadm;
        if (str11 != null) {
            zzabwVar.zzb(25, str11);
        }
        Long l29 = this.zzatn;
        if (l29 != null) {
            zzabwVar.zzb(26, l29.longValue());
        }
        Boolean bool2 = this.zzatz;
        if (bool2 != null) {
            zzabwVar.zza(28, bool2.booleanValue());
        }
        zzkm[] zzkmVarArr = this.zzaua;
        if (zzkmVarArr != null && zzkmVarArr.length > 0) {
            while (true) {
                zzkm[] zzkmVarArr2 = this.zzaua;
                if (i16 >= zzkmVarArr2.length) {
                    break;
                }
                zzkm zzkmVar = zzkmVarArr2[i16];
                if (zzkmVar != null) {
                    zzabwVar.zza(29, zzkmVar);
                }
                i16++;
            }
        }
        String str12 = this.zzado;
        if (str12 != null) {
            zzabwVar.zzb(30, str12);
        }
        Integer num4 = this.zzaub;
        if (num4 != null) {
            zzabwVar.zze(31, num4.intValue());
        }
        Integer num5 = this.zzauc;
        if (num5 != null) {
            zzabwVar.zze(32, num5.intValue());
        }
        Integer num6 = this.zzaud;
        if (num6 != null) {
            zzabwVar.zze(33, num6.intValue());
        }
        String str13 = this.zzaue;
        if (str13 != null) {
            zzabwVar.zzb(34, str13);
        }
        Long l36 = this.zzauf;
        if (l36 != null) {
            zzabwVar.zzb(35, l36.longValue());
        }
        Long l37 = this.zzaug;
        if (l37 != null) {
            zzabwVar.zzb(36, l37.longValue());
        }
        String str14 = this.zzauh;
        if (str14 != null) {
            zzabwVar.zzb(37, str14);
        }
        String str15 = this.zzaui;
        if (str15 != null) {
            zzabwVar.zzb(38, str15);
        }
        Integer num7 = this.zzauj;
        if (num7 != null) {
            zzabwVar.zze(39, num7.intValue());
        }
        super.zza(zzabwVar);
    }
}
