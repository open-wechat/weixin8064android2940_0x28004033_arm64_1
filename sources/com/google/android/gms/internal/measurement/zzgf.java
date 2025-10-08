package com.google.android.gms.internal.measurement;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.measurement.AppMeasurement;
import java.io.IOException;
import java.util.Map;
import oa.a;
import t0.b;

/* loaded from: classes14.dex */
public final class zzgf extends zzjq implements zzeh {
    private static int zzalf = 65535;
    private static int zzalg = 2;
    private final Map<String, Map<String, String>> zzalh;
    private final Map<String, Map<String, Boolean>> zzali;
    private final Map<String, Map<String, Boolean>> zzalj;
    private final Map<String, zzkk> zzalk;
    private final Map<String, Map<String, Integer>> zzall;
    private final Map<String, String> zzalm;

    public zzgf(zzjr zzjrVar) {
        super(zzjrVar);
        this.zzalh = new b();
        this.zzali = new b();
        this.zzalj = new b();
        this.zzalk = new b();
        this.zzalm = new b();
        this.zzall = new b();
    }

    private final zzkk zza(String str, byte[] bArr) {
        if (bArr == null) {
            return new zzkk();
        }
        zzabv zzabvVarZza = zzabv.zza(bArr, 0, bArr.length);
        zzkk zzkkVar = new zzkk();
        try {
            zzkkVar.zzb(zzabvVarZza);
            zzge().zzit().zze("Parsed config. version, gmp_app_id", zzkkVar.zzasp, zzkkVar.zzadm);
            return zzkkVar;
        } catch (IOException e16) {
            zzge().zzip().zze("Unable to merge remote config. appId", zzfg.zzbm(str), e16);
            return new zzkk();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzab() {
        super.zzab();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Clock zzbt() {
        return super.zzbt();
    }

    public final zzkk zzbu(String str) {
        zzch();
        zzab();
        Preconditions.checkNotEmpty(str);
        zzbt(str);
        return this.zzalk.get(str);
    }

    public final String zzbv(String str) {
        zzab();
        return this.zzalm.get(str);
    }

    public final void zzbw(String str) {
        zzab();
        this.zzalm.put(str, null);
    }

    public final void zzbx(String str) {
        zzab();
        this.zzalk.remove(str);
    }

    public final boolean zzby(String str) {
        return "1".equals(zze(str, "measurement.upload.blacklist_internal"));
    }

    public final boolean zzbz(String str) {
        return "1".equals(zze(str, "measurement.upload.blacklist_public"));
    }

    @Override // com.google.android.gms.internal.measurement.zzeh
    public final String zze(String str, String str2) throws Throwable {
        zzab();
        zzbt(str);
        Map<String, String> map = this.zzalh.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzfr() {
        super.zzfr();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzfs() {
        super.zzfs();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzdu zzft() {
        return super.zzft();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzhk zzfu() {
        return super.zzfu();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfb zzfv() {
        return super.zzfv();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzeo zzfw() {
        return super.zzfw();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzii zzfx() {
        return super.zzfx();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzif zzfy() {
        return super.zzfy();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfc zzfz() {
        return super.zzfz();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfe zzga() {
        return super.zzga();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzka zzgb() {
        return super.zzgb();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzjh zzgc() {
        return super.zzgc();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ zzgg zzgd() {
        return super.zzgd();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ zzfg zzge() {
        return super.zzge();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfr zzgf() {
        return super.zzgf();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzef zzgg() {
        return super.zzgg();
    }

    @Override // com.google.android.gms.internal.measurement.zzjq
    public final boolean zzhf() {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzjp
    public final /* bridge */ /* synthetic */ zzeb zziw() {
        return super.zziw();
    }

    @Override // com.google.android.gms.internal.measurement.zzjp
    public final /* bridge */ /* synthetic */ zzei zzix() {
        return super.zzix();
    }

    public final boolean zzn(String str, String str2) throws Throwable {
        Boolean bool;
        zzab();
        zzbt(str);
        if (zzby(str) && zzka.zzci(str2)) {
            return true;
        }
        if (zzbz(str) && zzka.zzcc(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.zzali.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean zzo(String str, String str2) throws Throwable {
        Boolean bool;
        zzab();
        zzbt(str);
        if (a.ECOMMERCE_PURCHASE.equals(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.zzalj.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final int zzp(String str, String str2) throws Throwable {
        Integer num;
        zzab();
        zzbt(str);
        Map<String, Integer> map = this.zzall.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    private static Map<String, String> zza(zzkk zzkkVar) {
        zzkl[] zzklVarArr;
        b bVar = new b();
        if (zzkkVar != null && (zzklVarArr = zzkkVar.zzasr) != null) {
            for (zzkl zzklVar : zzklVarArr) {
                if (zzklVar != null) {
                    bVar.put(zzklVar.zzny, zzklVar.value);
                }
            }
        }
        return bVar;
    }

    private final void zzbt(String str) throws Throwable {
        zzch();
        zzab();
        Preconditions.checkNotEmpty(str);
        if (this.zzalk.get(str) == null) {
            byte[] bArrZzbe = zzix().zzbe(str);
            if (bArrZzbe != null) {
                zzkk zzkkVarZza = zza(str, bArrZzbe);
                this.zzalh.put(str, zza(zzkkVarZza));
                zza(str, zzkkVarZza);
                this.zzalk.put(str, zzkkVarZza);
                this.zzalm.put(str, null);
                return;
            }
            this.zzalh.put(str, null);
            this.zzali.put(str, null);
            this.zzalj.put(str, null);
            this.zzalk.put(str, null);
            this.zzalm.put(str, null);
            this.zzall.put(str, null);
        }
    }

    private final void zza(String str, zzkk zzkkVar) {
        zzkj[] zzkjVarArr;
        b bVar = new b();
        b bVar2 = new b();
        b bVar3 = new b();
        if (zzkkVar != null && (zzkjVarArr = zzkkVar.zzass) != null) {
            for (zzkj zzkjVar : zzkjVarArr) {
                if (TextUtils.isEmpty(zzkjVar.name)) {
                    zzge().zzip().log("EventConfig contained null event name");
                } else {
                    String strZzak = AppMeasurement.Event.zzak(zzkjVar.name);
                    if (!TextUtils.isEmpty(strZzak)) {
                        zzkjVar.name = strZzak;
                    }
                    bVar.put(zzkjVar.name, zzkjVar.zzasm);
                    bVar2.put(zzkjVar.name, zzkjVar.zzasn);
                    Integer num = zzkjVar.zzaso;
                    if (num != null) {
                        if (num.intValue() < zzalg || zzkjVar.zzaso.intValue() > zzalf) {
                            zzge().zzip().zze("Invalid sampling rate. Event name, sample rate", zzkjVar.name, zzkjVar.zzaso);
                        } else {
                            bVar3.put(zzkjVar.name, zzkjVar.zzaso);
                        }
                    }
                }
            }
        }
        this.zzali.put(str, bVar);
        this.zzalj.put(str, bVar2);
        this.zzall.put(str, bVar3);
    }

    public final boolean zza(String str, byte[] bArr, String str2) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        byte[] bArr2;
        zzch();
        zzab();
        Preconditions.checkNotEmpty(str);
        zzkk zzkkVarZza = zza(str, bArr);
        int i16 = 0;
        if (zzkkVarZza == null) {
            return false;
        }
        zza(str, zzkkVarZza);
        this.zzalk.put(str, zzkkVarZza);
        this.zzalm.put(str, str2);
        this.zzalh.put(str, zza(zzkkVarZza));
        zzeb zzebVarZziw = zziw();
        zzkd[] zzkdVarArr = zzkkVarZza.zzast;
        Preconditions.checkNotNull(zzkdVarArr);
        int length = zzkdVarArr.length;
        int i17 = 0;
        while (i17 < length) {
            zzkd zzkdVar = zzkdVarArr[i17];
            zzke[] zzkeVarArr = zzkdVar.zzarn;
            int length2 = zzkeVarArr.length;
            int i18 = i16;
            while (i18 < length2) {
                zzke zzkeVar = zzkeVarArr[i18];
                String strZzak = AppMeasurement.Event.zzak(zzkeVar.zzarq);
                if (strZzak != null) {
                    zzkeVar.zzarq = strZzak;
                }
                zzkf[] zzkfVarArr = zzkeVar.zzarr;
                int length3 = zzkfVarArr.length;
                for (int i19 = i16; i19 < length3; i19++) {
                    zzkf zzkfVar = zzkfVarArr[i19];
                    String strZzak2 = AppMeasurement.Param.zzak(zzkfVar.zzary);
                    if (strZzak2 != null) {
                        zzkfVar.zzary = strZzak2;
                    }
                }
                i18++;
                i16 = 0;
            }
            for (zzkh zzkhVar : zzkdVar.zzarm) {
                String strZzak3 = AppMeasurement.UserProperty.zzak(zzkhVar.zzasf);
                if (strZzak3 != null) {
                    zzkhVar.zzasf = strZzak3;
                }
            }
            i17++;
            i16 = 0;
        }
        zzebVarZziw.zzix().zza(str, zzkdVarArr);
        try {
            zzkkVarZza.zzast = null;
            int iZzvm = zzkkVarZza.zzvm();
            bArr2 = new byte[iZzvm];
            zzkkVarZza.zza(zzabw.zzb(bArr2, 0, iZzvm));
        } catch (IOException e16) {
            zzge().zzip().zze("Unable to serialize reduced-size config. Storing full config instead. appId", zzfg.zzbm(str), e16);
            bArr2 = bArr;
        }
        zzei zzeiVarZzix = zzix();
        Preconditions.checkNotEmpty(str);
        zzeiVarZzix.zzab();
        zzeiVarZzix.zzch();
        new ContentValues().put("remote_config", bArr2);
        try {
            if (zzeiVarZzix.getWritableDatabase().update("apps", r0, "app_id = ?", new String[]{str}) != 0) {
                return true;
            }
            zzeiVarZzix.zzge().zzim().zzg("Failed to update remote config (got 0). appId", zzfg.zzbm(str));
            return true;
        } catch (SQLiteException e17) {
            zzeiVarZzix.zzge().zzim().zze("Error storing remote config. appId", zzfg.zzbm(str), e17);
            return true;
        }
    }
}
