package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
public final class zzfe extends zzhh {
    private static final AtomicReference<String[]> zzaij = new AtomicReference<>();
    private static final AtomicReference<String[]> zzaik = new AtomicReference<>();
    private static final AtomicReference<String[]> zzail = new AtomicReference<>();

    public zzfe(zzgl zzglVar) {
        super(zzglVar);
    }

    private final boolean zzil() {
        return this.zzacw.zzge().isLoggable(3);
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    public final String zza(zzep zzepVar) {
        if (zzepVar == null) {
            return null;
        }
        if (!zzil()) {
            return zzepVar.toString();
        }
        return "Event{appId='" + zzepVar.zzti + "', name='" + zzbj(zzepVar.name) + "', params=" + zzb(zzepVar.zzafq) + "}";
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzab() {
        super.zzab();
    }

    public final String zzb(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!zzil()) {
            return bundle.toString();
        }
        StringBuilder sb6 = new StringBuilder();
        for (String str : bundle.keySet()) {
            sb6.append(sb6.length() != 0 ? ", " : "Bundle[{");
            sb6.append(zzbk(str));
            sb6.append("=");
            sb6.append(bundle.get(str));
        }
        sb6.append("}]");
        return sb6.toString();
    }

    public final String zzbj(String str) {
        if (str == null) {
            return null;
        }
        return !zzil() ? str : zza(str, AppMeasurement.Event.zzacy, AppMeasurement.Event.zzacx, zzaij);
    }

    public final String zzbk(String str) {
        if (str == null) {
            return null;
        }
        return !zzil() ? str : zza(str, AppMeasurement.Param.zzada, AppMeasurement.Param.zzacz, zzaik);
    }

    public final String zzbl(String str) {
        if (str == null) {
            return null;
        }
        if (!zzil()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return zza(str, AppMeasurement.UserProperty.zzadc, AppMeasurement.UserProperty.zzadb, zzail);
        }
        return "experiment_id(" + str + ")";
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Clock zzbt() {
        return super.zzbt();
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

    @Override // com.google.android.gms.internal.measurement.zzhh
    public final boolean zzhf() {
        return false;
    }

    private final String zzb(zzer zzerVar) {
        if (zzerVar == null) {
            return null;
        }
        return !zzil() ? zzerVar.toString() : zzb(zzerVar.zzif());
    }

    public final String zza(zzke zzkeVar) {
        if (zzkeVar == null) {
            return "null";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append("\nevent_filter {\n");
        zza(sb6, 0, "filter_id", zzkeVar.zzarp);
        zza(sb6, 0, "event_name", zzbj(zzkeVar.zzarq));
        zza(sb6, 1, "event_count_filter", zzkeVar.zzart);
        sb6.append("  filters {\n");
        for (zzkf zzkfVar : zzkeVar.zzarr) {
            zza(sb6, 2, zzkfVar);
        }
        zza(sb6, 1);
        sb6.append("}\n}\n");
        return sb6.toString();
    }

    public final String zza(zzkh zzkhVar) {
        if (zzkhVar == null) {
            return "null";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append("\nproperty_filter {\n");
        zza(sb6, 0, "filter_id", zzkhVar.zzarp);
        zza(sb6, 0, "property_name", zzbl(zzkhVar.zzasf));
        zza(sb6, 1, zzkhVar.zzasg);
        sb6.append("}\n");
        return sb6.toString();
    }

    public final String zzb(zzeu zzeuVar) {
        if (zzeuVar == null) {
            return null;
        }
        if (!zzil()) {
            return zzeuVar.toString();
        }
        return "origin=" + zzeuVar.origin + ",name=" + zzbj(zzeuVar.name) + ",params=" + zzb(zzeuVar.zzafq);
    }

    public final String zza(zzkp zzkpVar) {
        zzkq[] zzkqVarArr;
        int i16;
        zzkq[] zzkqVarArr2;
        int i17;
        zzfe zzfeVar = this;
        StringBuilder sb6 = new StringBuilder();
        sb6.append("\nbatch {\n");
        zzkq[] zzkqVarArr3 = zzkpVar.zzatf;
        if (zzkqVarArr3 != null) {
            int length = zzkqVarArr3.length;
            int i18 = 0;
            while (i18 < length) {
                zzkq zzkqVar = zzkqVarArr3[i18];
                if (zzkqVar != null) {
                    zza(sb6, 1);
                    sb6.append("bundle {\n");
                    zza(sb6, 1, "protocol_version", zzkqVar.zzath);
                    zza(sb6, 1, "platform", zzkqVar.zzatp);
                    zza(sb6, 1, "gmp_version", zzkqVar.zzatt);
                    zza(sb6, 1, "uploading_gmp_version", zzkqVar.zzatu);
                    zza(sb6, 1, "config_version", zzkqVar.zzauf);
                    zza(sb6, 1, "gmp_app_id", zzkqVar.zzadm);
                    zza(sb6, 1, ConstantsKinda.INTENT_LITEAPP_APPID, zzkqVar.zzti);
                    zza(sb6, 1, "app_version", zzkqVar.zzth);
                    zza(sb6, 1, "app_version_major", zzkqVar.zzaub);
                    zza(sb6, 1, "firebase_instance_id", zzkqVar.zzado);
                    zza(sb6, 1, "dev_cert_hash", zzkqVar.zzatx);
                    zza(sb6, 1, "app_store", zzkqVar.zzadt);
                    zza(sb6, 1, "upload_timestamp_millis", zzkqVar.zzatk);
                    zza(sb6, 1, "start_timestamp_millis", zzkqVar.zzatl);
                    zza(sb6, 1, "end_timestamp_millis", zzkqVar.zzatm);
                    zza(sb6, 1, "previous_bundle_start_timestamp_millis", zzkqVar.zzatn);
                    zza(sb6, 1, "previous_bundle_end_timestamp_millis", zzkqVar.zzato);
                    zza(sb6, 1, "app_instance_id", zzkqVar.zzadl);
                    zza(sb6, 1, "resettable_device_id", zzkqVar.zzatv);
                    zza(sb6, 1, TPDownloadProxyEnum.USER_DEVICE_ID, zzkqVar.zzaue);
                    zza(sb6, 1, "limited_ad_tracking", zzkqVar.zzatw);
                    zza(sb6, 1, TPDownloadProxyEnum.USER_OS_VERSION, zzkqVar.zzatq);
                    zza(sb6, 1, TPDownloadProxyEnum.USER_DEVICE_MODEL, zzkqVar.zzatr);
                    zza(sb6, 1, "user_default_language", zzkqVar.zzafn);
                    zza(sb6, 1, "time_zone_offset_minutes", zzkqVar.zzats);
                    zza(sb6, 1, "bundle_sequential_index", zzkqVar.zzaty);
                    zza(sb6, 1, "service_upload", zzkqVar.zzatz);
                    zza(sb6, 1, "health_monitor", zzkqVar.zzaek);
                    Long l16 = zzkqVar.zzaug;
                    if (l16 != null && l16.longValue() != 0) {
                        zza(sb6, 1, "android_id", zzkqVar.zzaug);
                    }
                    Integer num = zzkqVar.zzauj;
                    if (num != null) {
                        zza(sb6, 1, "retry_counter", num);
                    }
                    zzks[] zzksVarArr = zzkqVar.zzatj;
                    int i19 = 2;
                    if (zzksVarArr != null) {
                        int length2 = zzksVarArr.length;
                        int i26 = 0;
                        while (i26 < length2) {
                            zzks zzksVar = zzksVarArr[i26];
                            if (zzksVar != null) {
                                zza(sb6, i19);
                                sb6.append("user_property {\n");
                                zzkqVarArr2 = zzkqVarArr3;
                                i17 = length;
                                zza(sb6, 2, "set_timestamp_millis", zzksVar.zzaun);
                                zza(sb6, 2, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, zzfeVar.zzbl(zzksVar.name));
                                zza(sb6, 2, "string_value", zzksVar.zzajf);
                                zza(sb6, 2, "int_value", zzksVar.zzate);
                                zza(sb6, 2, "double_value", zzksVar.zzarc);
                                zza(sb6, 2);
                                sb6.append("}\n");
                            } else {
                                zzkqVarArr2 = zzkqVarArr3;
                                i17 = length;
                            }
                            i26++;
                            zzkqVarArr3 = zzkqVarArr2;
                            length = i17;
                            i19 = 2;
                        }
                    }
                    zzkqVarArr = zzkqVarArr3;
                    i16 = length;
                    zzkm[] zzkmVarArr = zzkqVar.zzaua;
                    if (zzkmVarArr != null) {
                        for (zzkm zzkmVar : zzkmVarArr) {
                            if (zzkmVar != null) {
                                zza(sb6, 2);
                                sb6.append("audience_membership {\n");
                                zza(sb6, 2, "audience_id", zzkmVar.zzarl);
                                zza(sb6, 2, "new_audience", zzkmVar.zzasy);
                                zza(sb6, 2, "current_data", zzkmVar.zzasw);
                                zza(sb6, 2, "previous_data", zzkmVar.zzasx);
                                zza(sb6, 2);
                                sb6.append("}\n");
                            }
                        }
                    }
                    zzkn[] zzknVarArr = zzkqVar.zzati;
                    if (zzknVarArr != null) {
                        int length3 = zzknVarArr.length;
                        int i27 = 0;
                        while (i27 < length3) {
                            zzkn zzknVar = zzknVarArr[i27];
                            if (zzknVar != null) {
                                zza(sb6, 2);
                                sb6.append("event {\n");
                                zza(sb6, 2, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, zzfeVar.zzbj(zzknVar.name));
                                zza(sb6, 2, "timestamp_millis", zzknVar.zzatb);
                                zza(sb6, 2, "previous_timestamp_millis", zzknVar.zzatc);
                                zza(sb6, 2, "count", zzknVar.count);
                                zzko[] zzkoVarArr = zzknVar.zzata;
                                if (zzkoVarArr != null) {
                                    int length4 = zzkoVarArr.length;
                                    int i28 = 0;
                                    while (i28 < length4) {
                                        zzko zzkoVar = zzkoVarArr[i28];
                                        if (zzkoVar != null) {
                                            zza(sb6, 3);
                                            sb6.append("param {\n");
                                            zza(sb6, 3, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, zzfeVar.zzbk(zzkoVar.name));
                                            zza(sb6, 3, "string_value", zzkoVar.zzajf);
                                            zza(sb6, 3, "int_value", zzkoVar.zzate);
                                            zza(sb6, 3, "double_value", zzkoVar.zzarc);
                                            zza(sb6, 3);
                                            sb6.append("}\n");
                                        }
                                        i28++;
                                        zzfeVar = this;
                                    }
                                }
                                zza(sb6, 2);
                                sb6.append("}\n");
                            }
                            i27++;
                            zzfeVar = this;
                        }
                    }
                    zza(sb6, 1);
                    sb6.append("}\n");
                } else {
                    zzkqVarArr = zzkqVarArr3;
                    i16 = length;
                }
                i18++;
                zzfeVar = this;
                zzkqVarArr3 = zzkqVarArr;
                length = i16;
            }
        }
        sb6.append("}\n");
        return sb6.toString();
    }

    private static String zza(String str, String[] strArr, String[] strArr2, AtomicReference<String[]> atomicReference) {
        String str2;
        Preconditions.checkNotNull(strArr);
        Preconditions.checkNotNull(strArr2);
        Preconditions.checkNotNull(atomicReference);
        Preconditions.checkArgument(strArr.length == strArr2.length);
        for (int i16 = 0; i16 < strArr.length; i16++) {
            if (zzka.zzs(str, strArr[i16])) {
                synchronized (atomicReference) {
                    String[] strArr3 = atomicReference.get();
                    if (strArr3 == null) {
                        strArr3 = new String[strArr2.length];
                        atomicReference.set(strArr3);
                    }
                    if (strArr3[i16] == null) {
                        strArr3[i16] = strArr2[i16] + "(" + strArr[i16] + ")";
                    }
                    str2 = strArr3[i16];
                }
                return str2;
            }
        }
        return str;
    }

    private static void zza(StringBuilder sb6, int i16) {
        for (int i17 = 0; i17 < i16; i17++) {
            sb6.append("  ");
        }
    }

    private final void zza(StringBuilder sb6, int i16, zzkf zzkfVar) {
        String str;
        if (zzkfVar == null) {
            return;
        }
        zza(sb6, i16);
        sb6.append("filter {\n");
        zza(sb6, i16, "complement", zzkfVar.zzarx);
        zza(sb6, i16, "param_name", zzbk(zzkfVar.zzary));
        int i17 = i16 + 1;
        zzki zzkiVar = zzkfVar.zzarv;
        if (zzkiVar != null) {
            zza(sb6, i17);
            sb6.append("string_filter");
            sb6.append(" {\n");
            Integer num = zzkiVar.zzash;
            if (num != null) {
                switch (num.intValue()) {
                    case 1:
                        str = "REGEXP";
                        break;
                    case 2:
                        str = "BEGINS_WITH";
                        break;
                    case 3:
                        str = "ENDS_WITH";
                        break;
                    case 4:
                        str = "PARTIAL";
                        break;
                    case 5:
                        str = "EXACT";
                        break;
                    case 6:
                        str = "IN_LIST";
                        break;
                    default:
                        str = "UNKNOWN_MATCH_TYPE";
                        break;
                }
                zza(sb6, i17, "match_type", str);
            }
            zza(sb6, i17, "expression", zzkiVar.zzasi);
            zza(sb6, i17, "case_sensitive", zzkiVar.zzasj);
            if (zzkiVar.zzask.length > 0) {
                zza(sb6, i17 + 1);
                sb6.append("expression_list {\n");
                for (String str2 : zzkiVar.zzask) {
                    zza(sb6, i17 + 2);
                    sb6.append(str2);
                    sb6.append("\n");
                }
                sb6.append("}\n");
            }
            zza(sb6, i17);
            sb6.append("}\n");
        }
        zza(sb6, i17, "number_filter", zzkfVar.zzarw);
        zza(sb6, i16);
        sb6.append("}\n");
    }

    private final void zza(StringBuilder sb6, int i16, String str, zzkg zzkgVar) {
        if (zzkgVar == null) {
            return;
        }
        zza(sb6, i16);
        sb6.append(str);
        sb6.append(" {\n");
        Integer num = zzkgVar.zzarz;
        if (num != null) {
            int iIntValue = num.intValue();
            zza(sb6, i16, "comparison_type", iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? "UNKNOWN_COMPARISON_TYPE" : "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN");
        }
        zza(sb6, i16, "match_as_float", zzkgVar.zzasa);
        zza(sb6, i16, "comparison_value", zzkgVar.zzasb);
        zza(sb6, i16, "min_comparison_value", zzkgVar.zzasc);
        zza(sb6, i16, "max_comparison_value", zzkgVar.zzasd);
        zza(sb6, i16);
        sb6.append("}\n");
    }

    private static void zza(StringBuilder sb6, int i16, String str, zzkr zzkrVar) {
        if (zzkrVar == null) {
            return;
        }
        zza(sb6, 3);
        sb6.append(str);
        sb6.append(" {\n");
        int i17 = 0;
        if (zzkrVar.zzaul != null) {
            zza(sb6, 4);
            sb6.append("results: ");
            long[] jArr = zzkrVar.zzaul;
            int length = jArr.length;
            int i18 = 0;
            int i19 = 0;
            while (i18 < length) {
                Long lValueOf = Long.valueOf(jArr[i18]);
                int i26 = i19 + 1;
                if (i19 != 0) {
                    sb6.append(", ");
                }
                sb6.append(lValueOf);
                i18++;
                i19 = i26;
            }
            sb6.append('\n');
        }
        if (zzkrVar.zzauk != null) {
            zza(sb6, 4);
            sb6.append("status: ");
            long[] jArr2 = zzkrVar.zzauk;
            int length2 = jArr2.length;
            int i27 = 0;
            while (i17 < length2) {
                Long lValueOf2 = Long.valueOf(jArr2[i17]);
                int i28 = i27 + 1;
                if (i27 != 0) {
                    sb6.append(", ");
                }
                sb6.append(lValueOf2);
                i17++;
                i27 = i28;
            }
            sb6.append('\n');
        }
        zza(sb6, 3);
        sb6.append("}\n");
    }

    private static void zza(StringBuilder sb6, int i16, String str, Object obj) {
        if (obj == null) {
            return;
        }
        zza(sb6, i16 + 1);
        sb6.append(str);
        sb6.append(": ");
        sb6.append(obj);
        sb6.append('\n');
    }
}
