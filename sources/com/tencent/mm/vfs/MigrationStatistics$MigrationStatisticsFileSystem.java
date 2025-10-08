package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
final class MigrationStatistics$MigrationStatisticsFileSystem extends k4 implements FileSystem {
    public static final Parcelable.Creator<MigrationStatistics$MigrationStatisticsFileSystem> CREATOR = new w3();

    public MigrationStatistics$MigrationStatisticsFileSystem(v3 v3Var) {
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final long f(List list, String str, final q2 q2Var, final String[] strArr, long j16, CancellationSignal cancellationSignal, JSONArray jSONArray) {
        if (list.isEmpty()) {
            return -1L;
        }
        j65.a aVar = new j65.a() { // from class: com.tencent.mm.vfs.MigrationStatistics$MigrationStatisticsFileSystem$$b
            @Override // j65.a
            public final Iterable a(Object obj) {
                final q2 q2Var2 = q2Var;
                Iterable list2 = q2Var2.list((String) obj);
                if (list2 == null) {
                    list2 = Collections.emptyList();
                }
                final String[] strArr2 = strArr;
                return new j65.b(list2, new j65.a() { // from class: com.tencent.mm.vfs.MigrationStatistics$MigrationStatisticsFileSystem$$c
                    @Override // j65.a
                    public final Iterable a(Object obj2) {
                        x1 x1Var = (x1) obj2;
                        if (Arrays.binarySearch(strArr2, x1Var.f199918b) < 0) {
                            return null;
                        }
                        return new j65.i(Collections.singleton(x1Var), e8.o(q2Var2, x1Var.f199917a, false, null));
                    }
                });
            }
        };
        long jCurrentTimeMillis = System.currentTimeMillis();
        j65.c cVar = new j65.c(list.iterator(), aVar);
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        long jMax = 0;
        long j17 = 0;
        while (cVar.hasNext()) {
            x1 x1Var = (x1) cVar.next();
            i17++;
            if ((i17 & 15) == 0) {
                cancellationSignal.throwIfCanceled();
            }
            j17 += x1Var.f199920d;
            if (x1Var.f199922f) {
                i18++;
            } else {
                i16++;
                jMax += Math.max(0L, jCurrentTimeMillis - x1Var.f199921e);
            }
        }
        long j18 = i16 > 0 ? jMax / i16 : 0L;
        com.tencent.mm.sdk.platformtools.m2.j("VFS.MigrationStatistics", "Stat >> " + str + ": " + j17 + ", " + i16 + ", " + i18 + ", " + j18, null);
        if (j17 > j16) {
            try {
                jSONArray.put(new JSONObject().put("n", str).put("ts", j17).put("f", i16).put("d", i18).put("a", j18));
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("VFS.MigrationStatistics", e16, "Cannot append report", new Object[0]);
            }
        }
        return j17;
    }

    @Override // com.tencent.mm.vfs.k4, com.tencent.mm.vfs.q2
    public void r(CancellationSignal cancellationSignal) throws IOException {
        List listSubList;
        List listSubList2;
        List listA = q7.a(false);
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        Iterator it = ((ArrayList) listA).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            hashSet.add((String) pair.first);
            hashSet.add((String) pair.second);
            hashSet2.add((String) pair.first);
            if (Objects.equals(pair.first, pair.second) && !"ee1da3ae2100e09165c2e52382cfe79f".equals(pair.first)) {
                i16++;
            }
        }
        cancellationSignal.throwIfCanceled();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        final ArrayList arrayList4 = new ArrayList();
        final TreeMap treeMap = new TreeMap();
        final List arrayList5 = new ArrayList();
        final ArrayList arrayList6 = new ArrayList();
        Map mapC = a3.f199467a.c();
        final q2 q2VarB = new NativeFileSystem("${storage}/tencent/MicroMsg").b(mapC);
        q2 q2VarB2 = new NativeFileSystem("${extData}/MicroMsg").b(mapC);
        Iterable list = q2VarB.list("");
        if (list == null) {
            list = Collections.emptyList();
        }
        final Pattern patternCompile = Pattern.compile("[0-9a-f]{32}(temp[0-9]+)?");
        final int i17 = i16;
        int i18 = i16;
        j65.c cVar = new j65.c(list.iterator(), new j65.a() { // from class: com.tencent.mm.vfs.MigrationStatistics$MigrationStatisticsFileSystem$$a
            @Override // j65.a
            public final Iterable a(Object obj) {
                x1 x1Var = (x1) obj;
                if (!x1Var.f199922f) {
                    return Collections.singleton(x1Var);
                }
                Pattern pattern = patternCompile;
                String str = x1Var.f199918b;
                Matcher matcher = pattern.matcher(str);
                if (!matcher.matches()) {
                    if (Arrays.binarySearch(x3.f199925b, str) < 0) {
                        return null;
                    }
                    return new j65.i(Collections.singleton(x1Var), e8.o(q2VarB, x1Var.f199917a, false, null));
                }
                String strGroup = matcher.group(1);
                if (strGroup != null && !strGroup.isEmpty()) {
                    arrayList5.add(str);
                    return null;
                }
                if (hashSet.contains(str)) {
                    arrayList3.add(str);
                    if (!hashSet2.contains(str)) {
                        return null;
                    }
                    arrayList4.add(str);
                    return null;
                }
                if (i17 == 0) {
                    arrayList6.add(str);
                    return null;
                }
                treeMap.put(Long.valueOf(x1Var.f199921e), str);
                return null;
            }
        });
        int i19 = 0;
        while (cVar.hasNext()) {
            x1 x1Var = (x1) cVar.next();
            i19++;
            if ((i19 & 15) == 0) {
                cancellationSignal.throwIfCanceled();
            }
            long j16 = x1Var.f199920d;
        }
        b3 b3Var = a3.f199467a;
        String strD = e8.d(b3Var.c(), "account");
        String strD2 = e8.d(b3Var.c(), "accountSalt");
        if (strD != null && strD2 != null) {
            arrayList3.remove(strD);
            arrayList3.remove(strD2);
            arrayList4.remove(strD);
            arrayList.add(strD);
            arrayList.add(strD2);
            arrayList2.add(strD);
        }
        ArrayList arrayList7 = new ArrayList(treeMap.values());
        if (i18 >= arrayList7.size()) {
            listSubList2 = null;
            listSubList = null;
        } else {
            listSubList = arrayList7.subList(0, i18);
            listSubList2 = arrayList7.subList(i18, arrayList7.size());
        }
        JSONArray jSONArray = new JSONArray();
        String[] strArr = x3.f199924a;
        f(arrayList2, "@@Remained_NoSalt_MyAccount_C2C", q2VarB2, strArr, 262144L, cancellationSignal, jSONArray);
        f(arrayList4, "@@Remained_NoSalt_KnownAccount_C2C", q2VarB2, strArr, 262144L, cancellationSignal, jSONArray);
        f(arrayList, "@@Remained_MyAccount_C2C", q2VarB, strArr, 262144L, cancellationSignal, jSONArray);
        f(arrayList3, "@@Remained_KnownAccount_C2C", q2VarB, strArr, 262144L, cancellationSignal, jSONArray);
        if (listSubList == null) {
            f(arrayList7, "@@Remained_UnknownAccount0_C2C", q2VarB, strArr, 262144L, cancellationSignal, jSONArray);
        } else {
            f(listSubList, "@@Remained_UnknownAccount1_C2C", q2VarB, strArr, 262144L, cancellationSignal, jSONArray);
            f(listSubList2, "@@Remained_UnknownAccount2_C2C", q2VarB, strArr, 262144L, cancellationSignal, jSONArray);
        }
        f(arrayList5, "@@Remained_DroppedAccount_C2C", q2VarB, strArr, 262144L, cancellationSignal, jSONArray);
        com.tencent.mm.sdk.platformtools.r4.G().A("storage_migration_report_items", jSONArray.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this;
    }
}
