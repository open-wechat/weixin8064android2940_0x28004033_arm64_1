package com.tencent.mapsdk.internal;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
class c {

    /* renamed from: a */
    protected HashMap<String, HashMap<String, byte[]>> f30518a = new HashMap<>();

    /* renamed from: b */
    protected HashMap<String, Object> f30519b = new HashMap<>();

    /* renamed from: e */
    private HashMap<String, Object> f30522e = new HashMap<>();

    /* renamed from: c */
    protected String f30520c = "GBK";

    /* renamed from: d */
    m f30521d = new m();

    public String a() {
        return this.f30520c;
    }

    public void b() {
        this.f30522e.clear();
    }

    public Set<String> c() {
        return Collections.unmodifiableSet(this.f30518a.keySet());
    }

    public boolean d() {
        return this.f30518a.isEmpty();
    }

    public int e() {
        return this.f30518a.size();
    }

    public byte[] f() throws UnsupportedEncodingException {
        n nVar = new n(0);
        nVar.a(this.f30520c);
        nVar.a((Map) this.f30518a, 0);
        return q.a(nVar.f31922a);
    }

    private Object d(String str, boolean z16, ClassLoader classLoader) throws ClassNotFoundException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        String strA = o.a(str);
        if (strA != null && !"".equals(strA)) {
            str = strA;
        }
        if (this.f30519b.containsKey(str)) {
            return this.f30519b.get(str);
        }
        Object objA = a.a(str, z16, classLoader);
        this.f30519b.put(str, objA);
        return objA;
    }

    public void a(String str) {
        this.f30520c = str;
    }

    public boolean b(String str) {
        return this.f30518a.containsKey(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T c(String str, boolean z16, ClassLoader classLoader) {
        String key;
        byte[] value;
        if (!this.f30518a.containsKey(str)) {
            return null;
        }
        byte[] bArr = new byte[0];
        Iterator<Map.Entry<String, byte[]>> it = this.f30518a.remove(str).entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<String, byte[]> next = it.next();
            key = next.getKey();
            value = next.getValue();
        } else {
            key = "";
            value = bArr;
        }
        try {
            Object objA = a.a(key, z16, classLoader);
            this.f30521d.a(value);
            this.f30521d.a(this.f30520c);
            return (T) this.f30521d.a((m) objA, 0, true);
        } catch (Exception e16) {
            throw new b(e16);
        }
    }

    public <T> void a(String str, T t16) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, UnsupportedEncodingException {
        if (str == null) {
            throw new IllegalArgumentException("put key can not is null");
        }
        if (t16 != null) {
            if (!(t16 instanceof Set)) {
                n nVar = new n();
                nVar.a(this.f30520c);
                nVar.a(t16, 0);
                byte[] bArrA = q.a(nVar.f31922a);
                HashMap<String, byte[]> map = new HashMap<>(1);
                ArrayList<String> arrayList = new ArrayList<>(1);
                a(arrayList, t16);
                map.put(a.a(arrayList), bArrA);
                this.f30522e.remove(str);
                this.f30518a.put(str, map);
                return;
            }
            throw new IllegalArgumentException("can not support Set");
        }
        throw new IllegalArgumentException("put value can not is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T b(String str, boolean z16, ClassLoader classLoader) {
        String key = null;
        if (!this.f30518a.containsKey(str)) {
            return null;
        }
        if (this.f30522e.containsKey(str)) {
            return (T) this.f30522e.get(str);
        }
        byte[] value = new byte[0];
        Iterator<Map.Entry<String, byte[]>> it = this.f30518a.get(str).entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<String, byte[]> next = it.next();
            key = next.getKey();
            value = next.getValue();
        }
        try {
            Object objD = d(key, z16, classLoader);
            this.f30521d.a(value);
            this.f30521d.a(this.f30520c);
            T t16 = (T) this.f30521d.a((m) objD, 0, true);
            b(str, t16);
            return t16;
        } catch (Exception e16) {
            throw new b(e16);
        }
    }

    private void b(String str, Object obj) {
        this.f30522e.put(str, obj);
    }

    public <T> T a(String str, boolean z16, ClassLoader classLoader) {
        String key = null;
        if (!this.f30518a.containsKey(str)) {
            return null;
        }
        if (this.f30522e.containsKey(str)) {
            return (T) this.f30522e.get(str);
        }
        byte[] value = new byte[0];
        Iterator<Map.Entry<String, byte[]>> it = this.f30518a.get(str).entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<String, byte[]> next = it.next();
            key = next.getKey();
            value = next.getValue();
        }
        try {
            Object objD = d(key, z16, classLoader);
            this.f30521d.a(value);
            this.f30521d.a(this.f30520c);
            T t16 = (T) this.f30521d.a((p) objD);
            b(str, t16);
            return t16;
        } catch (Exception e16) {
            throw new b(e16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T a(String str, Object obj, boolean z16, ClassLoader classLoader) {
        String key;
        byte[] value;
        if (!this.f30518a.containsKey(str)) {
            return obj;
        }
        if (this.f30522e.containsKey(str)) {
            return (T) this.f30522e.get(str);
        }
        byte[] bArr = new byte[0];
        Iterator<Map.Entry<String, byte[]>> it = this.f30518a.get(str).entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<String, byte[]> next = it.next();
            key = next.getKey();
            value = next.getValue();
        } else {
            key = "";
            value = bArr;
        }
        try {
            Object objD = d(key, z16, classLoader);
            this.f30521d.a(value);
            this.f30521d.a(this.f30520c);
            T t16 = (T) this.f30521d.a((m) objD, 0, true);
            b(str, t16);
            return t16;
        } catch (Exception unused) {
            b(str, obj);
            return obj;
        }
    }

    private void a(ArrayList<String> arrayList, Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        while (true) {
            if (obj.getClass().isArray()) {
                if (obj.getClass().getComponentType().toString().equals("byte")) {
                    if (Array.getLength(obj) > 0) {
                        arrayList.add("java.util.List");
                        obj = Array.get(obj, 0);
                    } else {
                        arrayList.add("Array");
                        arrayList.add("?");
                        return;
                    }
                } else {
                    throw new IllegalArgumentException("only byte[] is supported");
                }
            } else if (!(obj instanceof Array)) {
                if (obj instanceof List) {
                    arrayList.add("java.util.List");
                    List list = (List) obj;
                    if (list.size() > 0) {
                        obj = list.get(0);
                    } else {
                        arrayList.add("?");
                        return;
                    }
                } else if (obj instanceof Map) {
                    arrayList.add("java.util.Map");
                    Map map = (Map) obj;
                    if (map.size() > 0) {
                        Object obj2 = map.get(map.keySet().iterator().next());
                        arrayList.add(a((c) obj));
                        obj = obj2;
                    } else {
                        arrayList.add("?");
                        arrayList.add("?");
                        return;
                    }
                } else {
                    arrayList.add(a((c) obj));
                    return;
                }
            } else {
                throw new IllegalArgumentException("can not support Array, please use List");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> String a(T t16) {
        String strClassName = t16 instanceof p ? ((p) t16).className() : "";
        return "".equals(strClassName) ? t16.getClass().getName() : strClassName;
    }

    public void a(byte[] bArr) {
        this.f30521d.a(bArr);
        this.f30521d.a(this.f30520c);
        HashMap map = new HashMap(1);
        HashMap map2 = new HashMap(1);
        map2.put("", new byte[0]);
        map.put("", map2);
        this.f30518a = this.f30521d.a((Map) map, 0, false);
    }
}
