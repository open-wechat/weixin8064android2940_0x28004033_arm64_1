package com.tencent.mm.vfs;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Printer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public final class o5 {

    /* renamed from: g */
    public static final Comparator f199795g = new n5();

    /* renamed from: a */
    public final Map f199796a;

    /* renamed from: b */
    public final Map f199797b;

    /* renamed from: c */
    public final Map f199798c;

    /* renamed from: d */
    public final SortedMap f199799d;

    /* renamed from: e */
    public final Map f199800e;

    /* renamed from: f */
    public t5 f199801f;

    public o5() {
        this.f199796a = new LinkedHashMap();
        this.f199797b = new LinkedHashMap();
        this.f199798c = new LinkedHashMap();
        this.f199799d = new TreeMap(f199795g);
        this.f199800e = new LinkedHashMap();
        this.f199801f = null;
    }

    public static o5 b(Bundle bundle) {
        o5 o5Var = new o5();
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("sl");
        Bundle bundle2 = bundle.getBundle("sm");
        if (parcelableArrayList != null && bundle2 != null) {
            for (String str : bundle2.keySet()) {
                int i16 = bundle2.getInt(str);
                if (i16 >= 0 && i16 < parcelableArrayList.size()) {
                    o5Var.f199796a.put(str, new t5((SchemeResolver) parcelableArrayList.get(i16)));
                }
            }
        }
        Bundle bundle3 = bundle.getBundle("fs");
        if (bundle3 != null) {
            bundle3.setClassLoader(bundle.getClassLoader());
            for (String str2 : bundle3.keySet()) {
                o5Var.f199797b.put(str2, new t5((FileSystem) bundle3.getParcelable(str2)));
            }
        }
        Bundle bundle4 = bundle.getBundle("mfs");
        if (bundle4 != null) {
            bundle4.setClassLoader(bundle.getClassLoader());
            for (String str3 : bundle4.keySet()) {
                o5Var.f199798c.put(str3, new t5((FileSystem) bundle4.getParcelable(str3)));
            }
        }
        Bundle bundle5 = bundle.getBundle("mp");
        if (bundle5 != null) {
            bundle5.setClassLoader(bundle.getClassLoader());
            for (String str4 : bundle5.keySet()) {
                ((TreeMap) o5Var.f199799d).put(new f1(str4), bundle5.getString(str4));
            }
        }
        Bundle bundle6 = bundle.getBundle("env");
        Map map = o5Var.f199800e;
        if (bundle6 != null) {
            for (String str5 : bundle6.keySet()) {
                String[] stringArray = bundle6.getStringArray(str5);
                if (stringArray != null && stringArray.length != 0) {
                    if (stringArray.length == 1) {
                        map.put(str5, stringArray[0]);
                    } else {
                        map.put(str5, stringArray);
                    }
                }
            }
        }
        FileSystem fileSystem = (FileSystem) bundle.getParcelable("root");
        o5Var.f199801f = fileSystem == null ? null : new t5(fileSystem);
        return o5Var;
    }

    public static void c(Map map, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            if (entry.getValue() == null) {
                map.remove(entry.getKey());
            } else {
                map.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public static void e(Printer printer, Map map) {
        StringBuilder sb6 = new StringBuilder(256);
        for (Map.Entry entry : map.entrySet()) {
            sb6.setLength(0);
            sb6.append("  ");
            sb6.append(entry.getKey());
            sb6.append(" => ");
            Object value = entry.getValue();
            if (value == null) {
                sb6.append("(deleted)\n");
            } else if (value.getClass().isArray()) {
                sb6.append(Arrays.toString((Object[]) value));
            } else {
                sb6.append(entry.getValue());
            }
            printer.println(sb6.toString());
        }
    }

    public static void g(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            entry.setValue(new t5((t5) entry.getValue()));
        }
    }

    public o5 a(o5 o5Var) {
        c(this.f199796a, o5Var.f199796a);
        c(this.f199797b, o5Var.f199797b);
        c(this.f199798c, o5Var.f199798c);
        c(this.f199799d, o5Var.f199799d);
        c(this.f199800e, o5Var.f199800e);
        t5 t5Var = o5Var.f199801f;
        if (t5Var != null) {
            this.f199801f = t5Var;
        }
        return this;
    }

    public void d(Printer printer) {
        Map map = this.f199796a;
        if (!map.isEmpty()) {
            printer.println("[Scheme]");
            e(printer, map);
        }
        Map map2 = this.f199797b;
        if (!map2.isEmpty()) {
            printer.println("[FileSystems]");
            e(printer, map2);
        }
        Map map3 = this.f199798c;
        if (!map3.isEmpty()) {
            printer.println("[Maintenance-only]");
            e(printer, map3);
        }
        SortedMap sortedMap = this.f199799d;
        if (!sortedMap.isEmpty()) {
            printer.println("[Mount points]");
            e(printer, sortedMap);
        }
        Map map4 = this.f199800e;
        if (!map4.isEmpty()) {
            printer.println("[Environment]");
            e(printer, map4);
        }
        if (this.f199801f != null) {
            printer.println("[Root] " + this.f199801f);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o5)) {
            return false;
        }
        o5 o5Var = (o5) obj;
        return this.f199796a.equals(o5Var.f199796a) && this.f199797b.equals(o5Var.f199797b) && this.f199798c.equals(o5Var.f199798c) && this.f199799d.equals(o5Var.f199799d) && this.f199800e.equals(o5Var.f199800e) && e8.e(this.f199801f, o5Var.f199801f);
    }

    public o5 f() {
        o5 o5Var = new o5(this);
        g(o5Var.f199796a);
        g(o5Var.f199797b);
        g(o5Var.f199798c);
        return o5Var;
    }

    public Bundle h() {
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        Map map2 = this.f199796a;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(map2.size());
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : ((LinkedHashMap) map2).entrySet()) {
            SchemeResolver schemeResolver = (SchemeResolver) ((t5) entry.getValue()).f199873a;
            Integer numValueOf = (Integer) map.get(schemeResolver);
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(arrayList.size());
                arrayList.add(schemeResolver);
                map.put(schemeResolver, numValueOf);
            }
            bundle2.putInt((String) entry.getKey(), numValueOf.intValue());
        }
        bundle.putParcelableArrayList("sl", arrayList);
        bundle.putBundle("sm", bundle2);
        Bundle bundle3 = new Bundle();
        for (Map.Entry entry2 : ((LinkedHashMap) this.f199797b).entrySet()) {
            bundle3.putParcelable((String) entry2.getKey(), (Parcelable) ((t5) entry2.getValue()).f199873a);
        }
        bundle.putBundle("fs", bundle3);
        Bundle bundle4 = new Bundle();
        for (Map.Entry entry3 : ((LinkedHashMap) this.f199798c).entrySet()) {
            bundle4.putParcelable((String) entry3.getKey(), (Parcelable) ((t5) entry3.getValue()).f199873a);
        }
        bundle.putBundle("mfs", bundle4);
        Bundle bundle5 = new Bundle();
        for (Map.Entry entry4 : ((TreeMap) this.f199799d).entrySet()) {
            bundle5.putString(((f1) entry4.getKey()).f199607a, (String) entry4.getValue());
        }
        bundle.putBundle("mp", bundle5);
        Bundle bundle6 = new Bundle();
        for (Map.Entry entry5 : ((LinkedHashMap) this.f199800e).entrySet()) {
            Object value = entry5.getValue();
            if (value instanceof String) {
                bundle6.putStringArray((String) entry5.getKey(), new String[]{(String) value});
            } else if (value instanceof String[]) {
                bundle6.putStringArray((String) entry5.getKey(), (String[]) value);
            }
        }
        bundle.putBundle("env", bundle6);
        t5 t5Var = this.f199801f;
        bundle.putParcelable("root", t5Var == null ? null : (Parcelable) t5Var.f199873a);
        return bundle;
    }

    public int hashCode() {
        Object[] objArr = {this.f199796a, this.f199797b, this.f199798c, this.f199799d, this.f199800e, this.f199801f};
        Pattern pattern = e8.f199603a;
        return Arrays.deepHashCode(objArr);
    }

    public o5(o5 o5Var) {
        this.f199796a = new LinkedHashMap(o5Var.f199796a);
        this.f199797b = new LinkedHashMap(o5Var.f199797b);
        this.f199798c = new LinkedHashMap(o5Var.f199798c);
        this.f199799d = new TreeMap(o5Var.f199799d);
        this.f199800e = new LinkedHashMap(o5Var.f199800e);
        this.f199801f = o5Var.f199801f;
    }
}
