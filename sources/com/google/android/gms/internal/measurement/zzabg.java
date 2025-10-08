package com.google.android.gms.internal.measurement;

/* loaded from: classes11.dex */
final class zzabg {
    public static String zza(zzyw zzywVar) {
        String str;
        zzabh zzabhVar = new zzabh(zzywVar);
        StringBuilder sb6 = new StringBuilder(zzabhVar.size());
        for (int i16 = 0; i16 < zzabhVar.size(); i16++) {
            int iZzae = zzabhVar.zzae(i16);
            if (iZzae == 34) {
                str = "\\\"";
            } else if (iZzae == 39) {
                str = "\\'";
            } else if (iZzae != 92) {
                switch (iZzae) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (iZzae < 32 || iZzae > 126) {
                            sb6.append('\\');
                            sb6.append((char) (((iZzae >>> 6) & 3) + 48));
                            sb6.append((char) (((iZzae >>> 3) & 7) + 48));
                            iZzae = (iZzae & 7) + 48;
                        }
                        sb6.append((char) iZzae);
                        continue;
                        break;
                }
            } else {
                str = "\\\\";
            }
            sb6.append(str);
        }
        return sb6.toString();
    }
}
