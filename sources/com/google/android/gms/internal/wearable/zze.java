package com.google.android.gms.internal.wearable;

import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* loaded from: classes11.dex */
public final class zze {
    public static zzf zza(DataMap dataMap) {
        zzg zzgVar = new zzg();
        ArrayList arrayList = new ArrayList();
        TreeSet treeSet = new TreeSet(dataMap.keySet());
        zzh[] zzhVarArr = new zzh[treeSet.size()];
        Iterator it = treeSet.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = dataMap.get(str);
            zzh zzhVar = new zzh();
            zzhVarArr[i16] = zzhVar;
            zzhVar.name = str;
            zzhVar.zzga = zza(arrayList, obj);
            i16++;
        }
        zzgVar.zzfy = zzhVarArr;
        return new zzf(zzgVar, arrayList);
    }

    private static zzi zza(List<Asset> list, Object obj) {
        zzi zziVar = new zzi();
        if (obj == null) {
            zziVar.type = 14;
            return zziVar;
        }
        zzj zzjVar = new zzj();
        zziVar.zzgc = zzjVar;
        if (obj instanceof String) {
            zziVar.type = 2;
            zzjVar.zzge = (String) obj;
        } else if (obj instanceof Integer) {
            zziVar.type = 6;
            zzjVar.zzgi = ((Integer) obj).intValue();
        } else if (obj instanceof Long) {
            zziVar.type = 5;
            zzjVar.zzgh = ((Long) obj).longValue();
        } else if (obj instanceof Double) {
            zziVar.type = 3;
            zzjVar.zzgf = ((Double) obj).doubleValue();
        } else if (obj instanceof Float) {
            zziVar.type = 4;
            zzjVar.zzgg = ((Float) obj).floatValue();
        } else if (obj instanceof Boolean) {
            zziVar.type = 8;
            zzjVar.zzgk = ((Boolean) obj).booleanValue();
        } else if (obj instanceof Byte) {
            zziVar.type = 7;
            zzjVar.zzgj = ((Byte) obj).byteValue();
        } else if (obj instanceof byte[]) {
            zziVar.type = 1;
            zzjVar.zzgd = (byte[]) obj;
        } else if (obj instanceof String[]) {
            zziVar.type = 11;
            zzjVar.zzgn = (String[]) obj;
        } else if (obj instanceof long[]) {
            zziVar.type = 12;
            zzjVar.zzgo = (long[]) obj;
        } else if (obj instanceof float[]) {
            zziVar.type = 15;
            zzjVar.zzgp = (float[]) obj;
        } else if (obj instanceof Asset) {
            zziVar.type = 13;
            list.add((Asset) obj);
            zzjVar.zzgq = list.size() - 1;
        } else {
            int i16 = 0;
            if (obj instanceof DataMap) {
                zziVar.type = 9;
                DataMap dataMap = (DataMap) obj;
                TreeSet treeSet = new TreeSet(dataMap.keySet());
                zzh[] zzhVarArr = new zzh[treeSet.size()];
                Iterator it = treeSet.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    zzh zzhVar = new zzh();
                    zzhVarArr[i16] = zzhVar;
                    zzhVar.name = str;
                    zzhVar.zzga = zza(list, dataMap.get(str));
                    i16++;
                }
                zziVar.zzgc.zzgl = zzhVarArr;
            } else {
                if (!(obj instanceof ArrayList)) {
                    String simpleName = obj.getClass().getSimpleName();
                    throw new RuntimeException(simpleName.length() != 0 ? "newFieldValueFromValue: unexpected value ".concat(simpleName) : new String("newFieldValueFromValue: unexpected value "));
                }
                zziVar.type = 10;
                ArrayList arrayList = (ArrayList) obj;
                zzi[] zziVarArr = new zzi[arrayList.size()];
                int size = arrayList.size();
                Object obj2 = null;
                int i17 = 14;
                while (i16 < size) {
                    Object obj3 = arrayList.get(i16);
                    zzi zziVarZza = zza(list, obj3);
                    int i18 = zziVarZza.type;
                    if (i18 != 14 && i18 != 2 && i18 != 6 && i18 != 9) {
                        String strValueOf = String.valueOf(obj3.getClass());
                        StringBuilder sb6 = new StringBuilder(strValueOf.length() + 130);
                        sb6.append("The only ArrayList element types supported by DataBundleUtil are String, Integer, Bundle, and null, but this ArrayList contains a ");
                        sb6.append(strValueOf);
                        throw new IllegalArgumentException(sb6.toString());
                    }
                    if (i17 == 14 && i18 != 14) {
                        obj2 = obj3;
                        i17 = i18;
                    } else if (i18 != i17) {
                        String strValueOf2 = String.valueOf(obj2.getClass());
                        String strValueOf3 = String.valueOf(obj3.getClass());
                        StringBuilder sb7 = new StringBuilder(strValueOf2.length() + 80 + strValueOf3.length());
                        sb7.append("ArrayList elements must all be of the sameclass, but this one contains a ");
                        sb7.append(strValueOf2);
                        sb7.append(" and a ");
                        sb7.append(strValueOf3);
                        throw new IllegalArgumentException(sb7.toString());
                    }
                    zziVarArr[i16] = zziVarZza;
                    i16++;
                }
                zziVar.zzgc.zzgm = zziVarArr;
            }
        }
        return zziVar;
    }

    public static DataMap zza(zzf zzfVar) {
        DataMap dataMap = new DataMap();
        for (zzh zzhVar : zzfVar.zzfw.zzfy) {
            zza(zzfVar.zzfx, dataMap, zzhVar.name, zzhVar.zzga);
        }
        return dataMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void zza(List<Asset> list, DataMap dataMap, String str, zzi zziVar) {
        int i16 = zziVar.type;
        Object objValueOf = null;
        int i17 = 14;
        if (i16 == 14) {
            dataMap.putString(str, null);
            return;
        }
        zzj zzjVar = zziVar.zzgc;
        if (i16 == 1) {
            dataMap.putByteArray(str, zzjVar.zzgd);
            return;
        }
        if (i16 == 11) {
            dataMap.putStringArray(str, zzjVar.zzgn);
            return;
        }
        if (i16 == 12) {
            dataMap.putLongArray(str, zzjVar.zzgo);
            return;
        }
        if (i16 == 15) {
            dataMap.putFloatArray(str, zzjVar.zzgp);
            return;
        }
        if (i16 == 2) {
            dataMap.putString(str, zzjVar.zzge);
            return;
        }
        if (i16 == 3) {
            dataMap.putDouble(str, zzjVar.zzgf);
            return;
        }
        if (i16 == 4) {
            dataMap.putFloat(str, zzjVar.zzgg);
            return;
        }
        if (i16 == 5) {
            dataMap.putLong(str, zzjVar.zzgh);
            return;
        }
        if (i16 == 6) {
            dataMap.putInt(str, zzjVar.zzgi);
            return;
        }
        if (i16 == 7) {
            dataMap.putByte(str, (byte) zzjVar.zzgj);
            return;
        }
        if (i16 == 8) {
            dataMap.putBoolean(str, zzjVar.zzgk);
            return;
        }
        if (i16 == 13) {
            if (list == null) {
                String strValueOf = String.valueOf(str);
                throw new RuntimeException(strValueOf.length() != 0 ? "populateBundle: unexpected type for: ".concat(strValueOf) : new String("populateBundle: unexpected type for: "));
            }
            dataMap.putAsset(str, list.get((int) zzjVar.zzgq));
            return;
        }
        int i18 = 9;
        if (i16 == 9) {
            DataMap dataMap2 = new DataMap();
            for (zzh zzhVar : zzjVar.zzgl) {
                zza(list, dataMap2, zzhVar.name, zzhVar.zzga);
            }
            dataMap.putDataMap(str, dataMap2);
            return;
        }
        if (i16 != 10) {
            StringBuilder sb6 = new StringBuilder(43);
            sb6.append("populateBundle: unexpected type ");
            sb6.append(i16);
            throw new RuntimeException(sb6.toString());
        }
        int i19 = 14;
        for (zzi zziVar2 : zzjVar.zzgm) {
            int i26 = zziVar2.type;
            if (i19 != 14) {
                if (i26 != i19) {
                    int i27 = zziVar2.type;
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 126);
                    sb7.append("The ArrayList elements should all be the same type, but ArrayList with key ");
                    sb7.append(str);
                    sb7.append(" contains items of type ");
                    sb7.append(i19);
                    sb7.append(" and ");
                    sb7.append(i27);
                    throw new IllegalArgumentException(sb7.toString());
                }
            } else if (i26 == 9 || i26 == 2 || i26 == 6) {
                i19 = i26;
            } else if (i26 != 14) {
                int i28 = zziVar2.type;
                StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 48);
                sb8.append("Unexpected TypedValue type: ");
                sb8.append(i28);
                sb8.append(" for key ");
                sb8.append(str);
                throw new IllegalArgumentException(sb8.toString());
            }
        }
        ArrayList arrayList = new ArrayList(zzjVar.zzgm.length);
        zzi[] zziVarArr = zzjVar.zzgm;
        int length = zziVarArr.length;
        int i29 = 0;
        while (i29 < length) {
            zzi zziVar3 = zziVarArr[i29];
            if (zziVar3.type == i17) {
                arrayList.add(objValueOf);
            } else if (i19 == i18) {
                DataMap dataMap3 = new DataMap();
                for (zzh zzhVar2 : zziVar3.zzgc.zzgl) {
                    zza(list, dataMap3, zzhVar2.name, zzhVar2.zzga);
                }
                arrayList.add(dataMap3);
            } else {
                if (i19 == 2) {
                    objValueOf = zziVar3.zzgc.zzge;
                } else {
                    if (i19 != 6) {
                        StringBuilder sb9 = new StringBuilder(39);
                        sb9.append("Unexpected typeOfArrayList: ");
                        sb9.append(i19);
                        throw new IllegalArgumentException(sb9.toString());
                    }
                    objValueOf = Integer.valueOf(zziVar3.zzgc.zzgi);
                }
                arrayList.add(objValueOf);
            }
            i29++;
            objValueOf = null;
            i17 = 14;
            i18 = 9;
        }
        if (i19 == i17) {
            dataMap.putStringArrayList(str, arrayList);
            return;
        }
        if (i19 == 9) {
            dataMap.putDataMapArrayList(str, arrayList);
            return;
        }
        if (i19 != 2) {
            if (i19 == 6) {
                dataMap.putIntegerArrayList(str, arrayList);
                return;
            }
            StringBuilder sb10 = new StringBuilder(39);
            sb10.append("Unexpected typeOfArrayList: ");
            sb10.append(i19);
            throw new IllegalStateException(sb10.toString());
        }
        dataMap.putStringArrayList(str, arrayList);
    }
}
