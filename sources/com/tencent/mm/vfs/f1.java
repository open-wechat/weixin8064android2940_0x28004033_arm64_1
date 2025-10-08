package com.tencent.mm.vfs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public final class f1 {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f199605c = Pattern.compile("\\$\\{([A-Za-z0-9_]+)\\}");

    /* renamed from: d, reason: collision with root package name */
    public static final Comparator f199606d = new d1();

    /* renamed from: a, reason: collision with root package name */
    public final String f199607a;

    /* renamed from: b, reason: collision with root package name */
    public final e1[] f199608b;

    public f1(String str) {
        this.f199607a = str;
        if (str == null) {
            this.f199608b = null;
            return;
        }
        Matcher matcher = f199605c.matcher(str);
        if (!matcher.find()) {
            this.f199608b = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        do {
            arrayList.add(new e1(matcher.group(1), matcher.start(), matcher.end()));
        } while (matcher.find());
        e1[] e1VarArr = (e1[]) arrayList.toArray(new e1[0]);
        this.f199608b = e1VarArr;
        Arrays.sort(e1VarArr, f199606d);
    }

    public String a(Map map) {
        String str = this.f199607a;
        e1[] e1VarArr = this.f199608b;
        if (e1VarArr == null || str == null) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        int length = e1VarArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            e1 e1Var = e1VarArr[i16];
            String strD = e8.d(map, e1Var.f199588a);
            if (strD == null) {
                return null;
            }
            sb6.append((CharSequence) str, i17, e1Var.f199589b);
            sb6.append(strD);
            i16++;
            i17 = e1Var.f199590c;
        }
        sb6.append((CharSequence) str, i17, str.length());
        return sb6.toString();
    }

    public String[] b(Map map) {
        String str = this.f199607a;
        if (str == null) {
            return null;
        }
        e1[] e1VarArr = this.f199608b;
        if (e1VarArr == null) {
            return new String[]{str};
        }
        int length = e1VarArr.length;
        Object[] objArr = new Object[length];
        for (int i16 = 0; i16 < length; i16++) {
            Object obj = map.get(e1VarArr[i16].f199588a);
            if (obj == null) {
                return null;
            }
            objArr[i16] = obj;
        }
        int length2 = 1;
        for (int i17 = 0; i17 < length; i17++) {
            Object obj2 = objArr[i17];
            if (obj2 instanceof String[]) {
                length2 *= ((String[]) obj2).length;
            }
        }
        if (length2 == 0) {
            return null;
        }
        int length3 = e1VarArr.length;
        int[] iArr = new int[length3];
        String[] strArr = new String[length2];
        StringBuilder sb6 = new StringBuilder();
        for (int i18 = 0; i18 < length2; i18++) {
            int i19 = 0;
            int i26 = 0;
            while (i19 < length3) {
                e1 e1Var = e1VarArr[i19];
                Object obj3 = objArr[i19];
                sb6.append((CharSequence) str, i26, e1Var.f199589b);
                if (obj3 instanceof String) {
                    sb6.append((String) obj3);
                } else {
                    if (!(obj3 instanceof String[])) {
                        return null;
                    }
                    sb6.append(((String[]) obj3)[iArr[i19]]);
                }
                i19++;
                i26 = e1Var.f199590c;
            }
            sb6.append((CharSequence) str, i26, str.length());
            strArr[i18] = sb6.toString();
            sb6.setLength(0);
            for (int i27 = length3 - 1; i27 >= 0; i27--) {
                Object obj4 = objArr[i27];
                if (obj4 instanceof String[]) {
                    int length4 = ((String[]) obj4).length;
                    int i28 = iArr[i27] + 1;
                    iArr[i27] = i28;
                    if (i28 < length4) {
                        break;
                    }
                    iArr[i27] = 0;
                }
            }
        }
        return strArr;
    }

    public boolean equals(Object obj) {
        if (obj instanceof f1) {
            if (e8.e(this.f199607a, ((f1) obj).f199607a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f199607a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        String str = this.f199607a;
        return str == null ? "(null)" : str;
    }
}
