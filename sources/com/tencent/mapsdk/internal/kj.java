package com.tencent.mapsdk.internal;

import java.util.HashMap;

/* loaded from: classes11.dex */
public final class kj<Key, Value> {

    /* renamed from: a, reason: collision with root package name */
    private int f31525a;

    /* renamed from: b, reason: collision with root package name */
    private kj<Key, Value>.a f31526b;

    /* renamed from: c, reason: collision with root package name */
    private kj<Key, Value>.a f31527c;

    /* renamed from: d, reason: collision with root package name */
    private HashMap<Key, kj<Key, Value>.a> f31528d = new HashMap<>();

    public class a {

        /* renamed from: a, reason: collision with root package name */
        Key f31529a;

        /* renamed from: b, reason: collision with root package name */
        Value f31530b;

        /* renamed from: c, reason: collision with root package name */
        kj<Key, Value>.a f31531c;

        /* renamed from: d, reason: collision with root package name */
        kj<Key, Value>.a f31532d;

        public /* synthetic */ a(kj kjVar, Object obj, Object obj2, byte b16) {
            this(obj, obj2);
        }

        private a(Key key, Value value) {
            this.f31529a = key;
            this.f31530b = value;
        }
    }

    private kj(int i16) {
        this.f31525a = i16;
    }

    private void a(Key key, Value value) {
        if (this.f31528d.containsKey(key)) {
            kj<Key, Value>.a aVar = this.f31526b;
            while (true) {
                if (aVar == null) {
                    aVar = null;
                    break;
                } else if (aVar.f31529a.equals(key)) {
                    break;
                } else {
                    aVar = aVar.f31532d;
                }
            }
            if (aVar != null) {
                a((a) aVar);
                return;
            }
            return;
        }
        if (this.f31528d.size() >= this.f31525a) {
            a();
        }
        kj<Key, Value>.a aVar2 = new a(this, key, value, (byte) 0);
        kj<Key, Value>.a aVar3 = this.f31527c;
        if (aVar3 == null) {
            this.f31527c = aVar2;
            this.f31526b = aVar2;
        } else {
            aVar3.f31532d = aVar2;
            aVar2.f31531c = aVar3;
            this.f31527c = aVar2;
        }
        this.f31528d.put(key, aVar2);
    }

    private boolean b(Key key) {
        return this.f31528d.remove(key) != null;
    }

    private boolean c() {
        return this.f31528d.isEmpty();
    }

    private int d() {
        return this.f31528d.size();
    }

    private void e() {
        this.f31528d.clear();
        this.f31527c = null;
        this.f31526b = null;
    }

    public final String toString() {
        StringBuilder sb6 = new StringBuilder("header: \n");
        kj<Key, Value>.a aVar = this.f31526b;
        if (aVar.f31531c != null) {
            System.out.println("header\u7684pre\u4e0d\u4e3aNULL!");
        }
        while (aVar != null) {
            sb6.append(aVar.f31529a + "->");
            aVar = aVar.f31532d;
        }
        sb6.append("\ntail: \n");
        kj<Key, Value>.a aVar2 = this.f31527c;
        if (aVar2.f31532d != null) {
            System.out.println("tail\u7684next\u4e0d\u4e3aNULL!");
        }
        while (aVar2 != null) {
            sb6.append(aVar2.f31529a + "<-");
            aVar2 = aVar2.f31531c;
        }
        sb6.append("\n");
        return sb6.toString();
    }

    private boolean b() {
        return a();
    }

    private kj<Key, Value>.a c(Key key) {
        for (kj<Key, Value>.a aVar = this.f31526b; aVar != null; aVar = aVar.f31532d) {
            if (aVar.f31529a.equals(key)) {
                return aVar;
            }
        }
        return null;
    }

    private boolean a() {
        kj<Key, Value>.a aVar = this.f31526b;
        kj<Key, Value>.a aVar2 = aVar.f31532d;
        this.f31526b = aVar2;
        aVar2.f31531c = null;
        Key key = aVar.f31529a;
        return (key == null || this.f31528d.remove(key) == null) ? false : true;
    }

    private Value a(Key key) {
        kj<Key, Value>.a aVar = this.f31528d.get(key);
        if (aVar == null) {
            return null;
        }
        a((a) aVar);
        return aVar.f31530b;
    }

    private void a(kj<Key, Value>.a aVar) {
        kj<Key, Value>.a aVar2;
        if (aVar == null || (aVar2 = this.f31527c) == aVar) {
            return;
        }
        kj<Key, Value>.a aVar3 = this.f31526b;
        if (aVar3 == aVar) {
            kj<Key, Value>.a aVar4 = aVar3.f31532d;
            this.f31526b = aVar4;
            aVar4.f31531c = null;
        } else {
            kj<Key, Value>.a aVar5 = aVar.f31531c;
            aVar5.f31532d = aVar.f31532d;
            aVar.f31532d.f31531c = aVar5;
        }
        aVar2.f31532d = aVar;
        aVar.f31531c = aVar2;
        this.f31527c = aVar;
        aVar.f31532d = null;
    }
}
