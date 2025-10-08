package com.tencent.mm.vfs;

import android.util.Pair;
import com.tencent.stubs.logger.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes10.dex */
public final class r5 implements m5 {

    /* renamed from: g */
    public static final t5 f199845g = new t5(new NativeFileSystem(""));

    /* renamed from: a */
    public final o5 f199846a;

    /* renamed from: b */
    public final List f199847b;

    /* renamed from: c */
    public final t5 f199848c;

    /* renamed from: d */
    public Map f199849d = null;

    /* renamed from: e */
    public Map f199850e = null;

    /* renamed from: f */
    public List f199851f = null;

    public r5(o5 o5Var) {
        int i16;
        this.f199846a = o5Var;
        SortedMap sortedMap = o5Var.f199799d;
        Map map = o5Var.f199797b;
        Map map2 = o5Var.f199800e;
        TreeMap treeMap = (TreeMap) sortedMap;
        ArrayList arrayList = new ArrayList(treeMap.size());
        Iterator it = treeMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                q5[] q5VarArr = (q5[]) arrayList.toArray(new q5[0]);
                Arrays.sort(q5VarArr, new p5());
                for (int i17 = 1; i17 < q5VarArr.length; i17++) {
                    q5 q5Var = q5VarArr[i17];
                    String str = q5Var.f199753d;
                    int i18 = i17 - 1;
                    q5 q5Var2 = q5VarArr[i18];
                    if (str.equals(q5Var2.f199753d)) {
                        Log.w("VFS.ResolverState", "Oops, duplicated mount point detected: " + q5Var + " <=> " + q5Var2);
                        i16 = q5Var2.f199824f;
                    } else {
                        do {
                            q5 q5Var3 = q5VarArr[i18];
                            if (str.startsWith(q5Var3.f199753d) && str.charAt(q5Var3.f199753d.length()) == '/') {
                                break;
                            } else {
                                i18 = q5Var3.f199824f;
                            }
                        } while (i18 >= 0);
                        i16 = i18;
                    }
                    if (i16 >= 0) {
                        q5VarArr[i17] = new q5(q5Var.f199753d, q5Var.f199754e, i16, q5Var.f199825g);
                    }
                }
                this.f199847b = Arrays.asList(q5VarArr);
                t5 t5Var = o5Var.f199801f;
                this.f199848c = t5Var == null ? f199845g : t5Var;
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            f1 f1Var = (f1) entry.getKey();
            String str2 = (String) entry.getValue();
            t5 t5Var2 = (t5) ((LinkedHashMap) map).get(str2);
            if (t5Var2 == null) {
                throw new IllegalArgumentException("FileSystem '" + str2 + "' for mount point '" + f1Var + "' not exist.");
            }
            String[] strArrB = f1Var.b(map2);
            if (strArrB != null && strArrB.length != 0) {
                for (String str3 : strArrB) {
                    arrayList.add(new q5(str3, str2, -1, (q2) t5Var2.f199874b));
                }
            }
        }
    }

    public Map a() {
        if (this.f199850e == null) {
            this.f199850e = Collections.unmodifiableMap(this.f199846a.f199800e);
        }
        return this.f199850e;
    }

    public q2 b(String str) {
        t5 t5Var = (t5) ((LinkedHashMap) this.f199846a.f199797b).get(str);
        if (t5Var == null) {
            return null;
        }
        return (q2) t5Var.a(a(), str);
    }

    public Map c() {
        if (this.f199849d == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) this.f199846a.f199797b).entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (FileSystem) ((t5) entry.getValue()).f199873a);
            }
            this.f199849d = Collections.unmodifiableMap(linkedHashMap);
        }
        return this.f199849d;
    }

    public q2 d(String str) {
        t5 t5Var = (t5) ((LinkedHashMap) this.f199846a.f199798c).get(str);
        if (t5Var == null) {
            return null;
        }
        return (q2) t5Var.a(a(), str);
    }

    public Pair e(String str, String[] strArr) {
        q5 q5Var;
        String str2;
        q5 q5Var2;
        q2 q2Var;
        String str3 = null;
        if (str == null || str.isEmpty()) {
            return null;
        }
        String strK = e8.k(str, true, false);
        List list = this.f199847b;
        int iBinarySearch = Collections.binarySearch(list, strK);
        if (iBinarySearch >= 0) {
            q5Var2 = (q5) list.get(iBinarySearch);
            str2 = "";
        } else {
            int i16 = (-iBinarySearch) - 2;
            while (true) {
                if (i16 >= 0) {
                    q5Var = (q5) list.get(i16);
                    if (strK.startsWith(q5Var.f199753d) && strK.charAt(q5Var.f199753d.length()) == '/') {
                        break;
                    }
                    i16 = q5Var.f199824f;
                } else {
                    q5Var = null;
                    break;
                }
            }
            if (i16 >= 0) {
                strK = strK.substring(q5Var.f199753d.length() + 1);
            } else if (!strK.isEmpty() && strK.charAt(0) == '/') {
                strK = strK.substring(1);
            }
            str2 = strK;
            q5Var2 = q5Var;
        }
        if (q5Var2 == null) {
            q2Var = (q2) this.f199848c.a(a(), "(root)");
        } else {
            q2 q2Var2 = q5Var2.f199825g;
            String str4 = q5Var2.f199754e;
            if (q2Var2 == null) {
                q5Var2.f199825g = b(str4);
            }
            q2Var = q5Var2.f199825g;
            str3 = str4;
        }
        if (strArr != null) {
            strArr[0] = str3;
        }
        return new Pair(q2Var, str2);
    }

    public s5 f(String str) {
        t5 t5Var = (t5) ((LinkedHashMap) this.f199846a.f199796a).get(str);
        if (t5Var == null) {
            return null;
        }
        return (s5) t5Var.a(a(), str);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("schemes: ");
        o5 o5Var = this.f199846a;
        sb6.append(o5Var.f199796a.size());
        sb6.append(", fileSystems: ");
        sb6.append(o5Var.f199797b.size());
        sb6.append(", mountPoints: ");
        sb6.append(((TreeMap) o5Var.f199799d).size());
        sb6.append(" (");
        sb6.append(this.f199847b);
        sb6.append(" active), envVars: ");
        sb6.append(o5Var.f199800e.size());
        return sb6.toString();
    }
}
