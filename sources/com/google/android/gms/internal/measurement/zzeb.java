package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* loaded from: classes14.dex */
final class zzeb extends zzjq {
    public zzeb(zzjr zzjrVar) {
        super(zzjrVar);
    }

    private final Boolean zza(double d16, zzkg zzkgVar) {
        try {
            return zza(new BigDecimal(d16), zzkgVar, Math.ulp(d16));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjq
    public final boolean zzhf() {
        return false;
    }

    private final Boolean zza(long j16, zzkg zzkgVar) {
        try {
            return zza(new BigDecimal(j16), zzkgVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static Boolean zza(Boolean bool, boolean z16) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() ^ z16);
    }

    private final Boolean zza(String str, int i16, boolean z16, String str2, List<String> list, String str3) {
        boolean zStartsWith;
        if (str == null) {
            return null;
        }
        if (i16 == 6) {
            if (list == null || list.size() == 0) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z16 && i16 != 1) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i16) {
            case 1:
                try {
                    return Boolean.valueOf(Pattern.compile(str3, z16 ? 0 : 66).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    zzge().zzip().zzg("Invalid regular expression in REGEXP audience filter. expression", str3);
                    return null;
                }
            case 2:
                zStartsWith = str.startsWith(str2);
                break;
            case 3:
                zStartsWith = str.endsWith(str2);
                break;
            case 4:
                zStartsWith = str.contains(str2);
                break;
            case 5:
                zStartsWith = str.equals(str2);
                break;
            case 6:
                zStartsWith = list.contains(str);
                break;
            default:
                return null;
        }
        return Boolean.valueOf(zStartsWith);
    }

    private final Boolean zza(String str, zzkg zzkgVar) {
        if (!zzka.zzck(str)) {
            return null;
        }
        try {
            return zza(new BigDecimal(str), zzkgVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private final Boolean zza(String str, zzki zzkiVar) {
        Integer num;
        List<String> listAsList;
        Preconditions.checkNotNull(zzkiVar);
        if (str == null || (num = zzkiVar.zzash) == null || num.intValue() == 0) {
            return null;
        }
        if (zzkiVar.zzash.intValue() == 6) {
            String[] strArr = zzkiVar.zzask;
            if (strArr == null || strArr.length == 0) {
                return null;
            }
        } else if (zzkiVar.zzasi == null) {
            return null;
        }
        int iIntValue = zzkiVar.zzash.intValue();
        Boolean bool = zzkiVar.zzasj;
        boolean z16 = bool != null && bool.booleanValue();
        String upperCase = (z16 || iIntValue == 1 || iIntValue == 6) ? zzkiVar.zzasi : zzkiVar.zzasi.toUpperCase(Locale.ENGLISH);
        String[] strArr2 = zzkiVar.zzask;
        if (strArr2 == null) {
            listAsList = null;
        } else if (z16) {
            listAsList = Arrays.asList(strArr2);
        } else {
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArr2) {
                arrayList.add(str2.toUpperCase(Locale.ENGLISH));
            }
            listAsList = arrayList;
        }
        return zza(str, iIntValue, z16, upperCase, listAsList, iIntValue == 1 ? upperCase : null);
    }

    private static Boolean zza(BigDecimal bigDecimal, zzkg zzkgVar, double d16) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        Preconditions.checkNotNull(zzkgVar);
        Integer num = zzkgVar.zzarz;
        if (num != null && num.intValue() != 0) {
            if (zzkgVar.zzarz.intValue() == 4) {
                if (zzkgVar.zzasc == null || zzkgVar.zzasd == null) {
                    return null;
                }
            } else if (zzkgVar.zzasb == null) {
                return null;
            }
            int iIntValue = zzkgVar.zzarz.intValue();
            if (zzkgVar.zzarz.intValue() == 4) {
                if (zzka.zzck(zzkgVar.zzasc) && zzka.zzck(zzkgVar.zzasd)) {
                    try {
                        BigDecimal bigDecimal5 = new BigDecimal(zzkgVar.zzasc);
                        bigDecimal4 = new BigDecimal(zzkgVar.zzasd);
                        bigDecimal3 = bigDecimal5;
                        bigDecimal2 = null;
                    } catch (NumberFormatException unused) {
                    }
                }
                return null;
            }
            if (!zzka.zzck(zzkgVar.zzasb)) {
                return null;
            }
            try {
                bigDecimal2 = new BigDecimal(zzkgVar.zzasb);
                bigDecimal3 = null;
                bigDecimal4 = null;
            } catch (NumberFormatException unused2) {
            }
            if (iIntValue == 4) {
                if (bigDecimal3 == null) {
                    return null;
                }
            } else if (bigDecimal2 != null) {
            }
            if (iIntValue == 1) {
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == -1);
            }
            if (iIntValue == 2) {
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 1);
            }
            if (iIntValue == 3) {
                if (d16 == 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                }
                if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d16).multiply(new BigDecimal(2)))) == 1 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d16).multiply(new BigDecimal(2)))) == -1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            if (iIntValue == 4) {
                if (bigDecimal.compareTo(bigDecimal3) != -1 && bigDecimal.compareTo(bigDecimal4) != 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:496:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:726:0x09fa  */
    /* JADX WARN: Removed duplicated region for block: B:727:0x09fd  */
    /* JADX WARN: Removed duplicated region for block: B:730:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x0a0d  */
    /* JADX WARN: Removed duplicated region for block: B:794:0x024e A[EDGE_INSN: B:794:0x024e->B:500:0x024e BREAK  A[LOOP:3: B:494:0x022f->B:499:0x0247], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.measurement.zzkm[] zza(java.lang.String r50, com.google.android.gms.internal.measurement.zzkn[] r51, com.google.android.gms.internal.measurement.zzks[] r52) throws android.database.SQLException, java.lang.ArrayIndexOutOfBoundsException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 2968
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzeb.zza(java.lang.String, com.google.android.gms.internal.measurement.zzkn[], com.google.android.gms.internal.measurement.zzks[]):com.google.android.gms.internal.measurement.zzkm[]");
    }
}
