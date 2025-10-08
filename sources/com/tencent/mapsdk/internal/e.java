package com.tencent.mapsdk.internal;

import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public class e extends c {

    /* renamed from: e */
    protected HashMap<String, byte[]> f30662e = null;

    /* renamed from: g */
    private HashMap<String, Object> f30664g = new HashMap<>();

    /* renamed from: f */
    m f30663f = new m();

    private <T> T f(String str, T t16) {
        if (!this.f30662e.containsKey(str)) {
            return null;
        }
        if (t16 != null) {
            return (T) a(this.f30662e.remove(str), t16);
        }
        this.f30662e.remove(str);
        return null;
    }

    @Override // com.tencent.mapsdk.internal.c
    public final /* bridge */ /* synthetic */ String a() {
        return super.a();
    }

    @Override // com.tencent.mapsdk.internal.c
    public final void b() {
        this.f30664g.clear();
    }

    @Override // com.tencent.mapsdk.internal.c
    public final Set<String> c() {
        HashMap<String, byte[]> map = this.f30662e;
        return map != null ? Collections.unmodifiableSet(map.keySet()) : Collections.unmodifiableSet(this.f30518a.keySet());
    }

    @Override // com.tencent.mapsdk.internal.c
    public final boolean d() {
        HashMap<String, byte[]> map = this.f30662e;
        return map != null ? map.isEmpty() : this.f30518a.isEmpty();
    }

    @Override // com.tencent.mapsdk.internal.c
    public final int e() {
        HashMap<String, byte[]> map = this.f30662e;
        return map != null ? map.size() : this.f30518a.size();
    }

    public void g() {
        this.f30662e = new HashMap<>();
    }

    @Override // com.tencent.mapsdk.internal.c
    public final /* bridge */ /* synthetic */ String a(Object obj) {
        return super.a((e) obj);
    }

    @Override // com.tencent.mapsdk.internal.c
    public final boolean b(String str) {
        HashMap<String, byte[]> map = this.f30662e;
        return map != null ? map.containsKey(str) : this.f30518a.containsKey(str);
    }

    @Override // com.tencent.mapsdk.internal.c
    public final /* bridge */ /* synthetic */ void a(String str) {
        super.a(str);
    }

    private <T> T c(String str, T t16) {
        HashMap<String, byte[]> map = this.f30662e;
        if (map != null) {
            if (!map.containsKey(str)) {
                return null;
            }
            if (this.f30664g.containsKey(str)) {
                return (T) this.f30664g.get(str);
            }
            try {
                T t17 = (T) a(this.f30662e.get(str), t16);
                if (t17 != null) {
                    d(str, t17);
                }
                return t17;
            } catch (Exception e16) {
                throw new b(e16);
            }
        }
        if (!this.f30518a.containsKey(str)) {
            return null;
        }
        if (this.f30664g.containsKey(str)) {
            return (T) this.f30664g.get(str);
        }
        byte[] value = new byte[0];
        Iterator<Map.Entry<String, byte[]>> it = this.f30518a.get(str).entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<String, byte[]> next = it.next();
            next.getKey();
            value = next.getValue();
        }
        try {
            this.f30663f.a(value);
            this.f30663f.a(this.f30520c);
            T t18 = (T) this.f30663f.a((m) t16, 0, true);
            d(str, t18);
            return t18;
        } catch (Exception e17) {
            throw new b(e17);
        }
    }

    private void d(String str, Object obj) {
        this.f30664g.put(str, obj);
    }

    private <T> T e(String str, Object obj) {
        return (T) a(str, obj, true, null);
    }

    @Override // com.tencent.mapsdk.internal.c
    public <T> void a(String str, T t16) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, UnsupportedEncodingException {
        if (this.f30662e == null) {
            super.a(str, (String) t16);
            return;
        }
        if (str == null) {
            throw new IllegalArgumentException("put key can not is null");
        }
        if (t16 != null) {
            if (!(t16 instanceof Set)) {
                n nVar = new n();
                nVar.a(this.f30520c);
                nVar.a(t16, 0);
                this.f30662e.put(str, q.a(nVar.f31922a));
                return;
            }
            throw new IllegalArgumentException("can not support Set");
        }
        throw new IllegalArgumentException("put value can not is null");
    }

    private <T> T b(String str, T t16) {
        if (!this.f30662e.containsKey(str)) {
            return null;
        }
        if (this.f30664g.containsKey(str)) {
            return (T) this.f30664g.get(str);
        }
        try {
            T t17 = (T) a(this.f30662e.get(str), t16);
            if (t17 != null) {
                d(str, t17);
            }
            return t17;
        } catch (Exception e16) {
            throw new b(e16);
        }
    }

    private <T> T d(String str) {
        return (T) b(str, true, (ClassLoader) null);
    }

    private <T> T e(String str) {
        return (T) c(str, true, null);
    }

    @Override // com.tencent.mapsdk.internal.c
    public byte[] f() throws UnsupportedEncodingException {
        if (this.f30662e != null) {
            n nVar = new n(0);
            nVar.a(this.f30520c);
            nVar.a((Map) this.f30662e, 0);
            return q.a(nVar.f31922a);
        }
        return super.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T b(String str, T t16, Object obj) {
        return !this.f30662e.containsKey(str) ? obj : (T) c(str, t16);
    }

    @Override // com.tencent.mapsdk.internal.c
    public final <T> T b(String str, boolean z16, ClassLoader classLoader) {
        if (this.f30662e == null) {
            return (T) super.b(str, z16, classLoader);
        }
        throw new RuntimeException("data is encoded by new version, please use getByClass(String name, T proxy)");
    }

    private <T> T a(String str, T t16, T t17) {
        HashMap<String, byte[]> map = this.f30662e;
        if (map != null) {
            if (!map.containsKey(str)) {
                return t17;
            }
            if (this.f30664g.containsKey(str)) {
                return (T) this.f30664g.get(str);
            }
            try {
                T t18 = (T) a(this.f30662e.get(str), t16);
                if (t18 != null) {
                    d(str, t18);
                }
                return t18;
            } catch (Exception e16) {
                throw new b(e16);
            }
        }
        if (!this.f30518a.containsKey(str)) {
            return t17;
        }
        if (this.f30664g.containsKey(str)) {
            return (T) this.f30664g.get(str);
        }
        byte[] value = new byte[0];
        Iterator<Map.Entry<String, byte[]>> it = this.f30518a.get(str).entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<String, byte[]> next = it.next();
            next.getKey();
            value = next.getValue();
        }
        try {
            this.f30663f.a(value);
            this.f30663f.a(this.f30520c);
            T t19 = (T) this.f30663f.a((m) t16, 0, true);
            d(str, t19);
            return t19;
        } catch (Exception e17) {
            throw new b(e17);
        }
    }

    public void b(byte[] bArr) {
        this.f30663f.a(bArr);
        this.f30663f.a(this.f30520c);
        HashMap map = new HashMap(1);
        map.put("", new byte[0]);
        this.f30662e = this.f30663f.a((Map) map, 0, false);
    }

    private <T> T c(String str) {
        return (T) a(str, true, (ClassLoader) null);
    }

    @Override // com.tencent.mapsdk.internal.c
    public final <T> T c(String str, boolean z16, ClassLoader classLoader) {
        HashMap<String, byte[]> map = this.f30662e;
        if (map != null) {
            if (!map.containsKey(str)) {
                return null;
            }
            this.f30662e.remove(str);
            return null;
        }
        return (T) super.c(str, z16, classLoader);
    }

    public void c(byte[] bArr) {
        super.a(bArr);
    }

    private Object a(byte[] bArr, Object obj) {
        this.f30663f.a(bArr);
        this.f30663f.a(this.f30520c);
        return this.f30663f.a((m) obj, 0, true);
    }

    @Override // com.tencent.mapsdk.internal.c
    public final <T> T a(String str, boolean z16, ClassLoader classLoader) {
        if (this.f30662e == null) {
            return (T) super.a(str, z16, classLoader);
        }
        throw new RuntimeException("data is encoded by new version, please use getJceStruct(String name,T proxy)");
    }

    @Override // com.tencent.mapsdk.internal.c
    public final <T> T a(String str, Object obj, boolean z16, ClassLoader classLoader) {
        if (this.f30662e == null) {
            return (T) super.a(str, obj, z16, classLoader);
        }
        throw new RuntimeException("data is encoded by new version, please use getByClass(String name, T proxy, Object defaultValue)");
    }

    @Override // com.tencent.mapsdk.internal.c
    public void a(byte[] bArr) {
        try {
            super.a(bArr);
        } catch (Exception unused) {
            this.f30663f.a(bArr);
            this.f30663f.a(this.f30520c);
            HashMap map = new HashMap(1);
            map.put("", new byte[0]);
            this.f30662e = this.f30663f.a((Map) map, 0, false);
        }
    }
}
