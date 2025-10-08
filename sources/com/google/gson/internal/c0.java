package com.google.gson.internal;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public final class c0 extends AbstractMap implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public static final Comparator f26429n = new v();

    /* renamed from: d, reason: collision with root package name */
    public final Comparator f26430d;

    /* renamed from: e, reason: collision with root package name */
    public b0 f26431e;

    /* renamed from: f, reason: collision with root package name */
    public int f26432f;

    /* renamed from: g, reason: collision with root package name */
    public int f26433g;

    /* renamed from: h, reason: collision with root package name */
    public final b0 f26434h;

    /* renamed from: i, reason: collision with root package name */
    public x f26435i;

    /* renamed from: m, reason: collision with root package name */
    public z f26436m;

    public c0() {
        Comparator comparator = f26429n;
        this.f26432f = 0;
        this.f26433g = 0;
        this.f26434h = new b0();
        this.f26430d = comparator;
    }

    public b0 a(Object obj, boolean z16) {
        int iCompareTo;
        b0 b0Var;
        b0 b0Var2 = this.f26431e;
        Comparator comparator = f26429n;
        Comparator comparator2 = this.f26430d;
        if (b0Var2 != null) {
            Comparable comparable = comparator2 == comparator ? (Comparable) obj : null;
            while (true) {
                Object obj2 = b0Var2.f26336i;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator2.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return b0Var2;
                }
                b0 b0Var3 = iCompareTo < 0 ? b0Var2.f26332e : b0Var2.f26333f;
                if (b0Var3 == null) {
                    break;
                }
                b0Var2 = b0Var3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z16) {
            return null;
        }
        b0 b0Var4 = this.f26434h;
        if (b0Var2 != null) {
            b0Var = new b0(b0Var2, obj, b0Var4, b0Var4.f26335h);
            if (iCompareTo < 0) {
                b0Var2.f26332e = b0Var;
            } else {
                b0Var2.f26333f = b0Var;
            }
            c(b0Var2, true);
        } else {
            if (comparator2 == comparator && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            b0Var = new b0(b0Var2, obj, b0Var4, b0Var4.f26335h);
            this.f26431e = b0Var;
        }
        this.f26432f++;
        this.f26433g++;
        return b0Var;
    }

    public b0 b(Map.Entry entry) {
        b0 b0VarA;
        Object key = entry.getKey();
        boolean z16 = false;
        if (key != null) {
            try {
                b0VarA = a(key, false);
            } catch (ClassCastException unused) {
            }
        } else {
            b0VarA = null;
        }
        if (b0VarA != null) {
            Object obj = b0VarA.f26337m;
            Object value = entry.getValue();
            if (obj == value || (obj != null && obj.equals(value))) {
                z16 = true;
            }
        }
        if (z16) {
            return b0VarA;
        }
        return null;
    }

    public final void c(b0 b0Var, boolean z16) {
        while (b0Var != null) {
            b0 b0Var2 = b0Var.f26332e;
            b0 b0Var3 = b0Var.f26333f;
            int i16 = b0Var2 != null ? b0Var2.f26338n : 0;
            int i17 = b0Var3 != null ? b0Var3.f26338n : 0;
            int i18 = i16 - i17;
            if (i18 == -2) {
                b0 b0Var4 = b0Var3.f26332e;
                b0 b0Var5 = b0Var3.f26333f;
                int i19 = (b0Var4 != null ? b0Var4.f26338n : 0) - (b0Var5 != null ? b0Var5.f26338n : 0);
                if (i19 == -1 || (i19 == 0 && !z16)) {
                    f(b0Var);
                } else {
                    g(b0Var3);
                    f(b0Var);
                }
                if (z16) {
                    return;
                }
            } else if (i18 == 2) {
                b0 b0Var6 = b0Var2.f26332e;
                b0 b0Var7 = b0Var2.f26333f;
                int i26 = (b0Var6 != null ? b0Var6.f26338n : 0) - (b0Var7 != null ? b0Var7.f26338n : 0);
                if (i26 == 1 || (i26 == 0 && !z16)) {
                    g(b0Var);
                } else {
                    f(b0Var2);
                    g(b0Var);
                }
                if (z16) {
                    return;
                }
            } else if (i18 == 0) {
                b0Var.f26338n = i16 + 1;
                if (z16) {
                    return;
                }
            } else {
                b0Var.f26338n = Math.max(i16, i17) + 1;
                if (!z16) {
                    return;
                }
            }
            b0Var = b0Var.f26331d;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f26431e = null;
        this.f26432f = 0;
        this.f26433g++;
        b0 b0Var = this.f26434h;
        b0Var.f26335h = b0Var;
        b0Var.f26334g = b0Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        b0 b0VarA;
        if (obj != null) {
            try {
                b0VarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        } else {
            b0VarA = null;
        }
        return b0VarA != null;
    }

    public void d(b0 b0Var, boolean z16) {
        b0 b0Var2;
        b0 b0Var3;
        int i16;
        if (z16) {
            b0 b0Var4 = b0Var.f26335h;
            b0Var4.f26334g = b0Var.f26334g;
            b0Var.f26334g.f26335h = b0Var4;
        }
        b0 b0Var5 = b0Var.f26332e;
        b0 b0Var6 = b0Var.f26333f;
        b0 b0Var7 = b0Var.f26331d;
        int i17 = 0;
        if (b0Var5 == null || b0Var6 == null) {
            if (b0Var5 != null) {
                e(b0Var, b0Var5);
                b0Var.f26332e = null;
            } else if (b0Var6 != null) {
                e(b0Var, b0Var6);
                b0Var.f26333f = null;
            } else {
                e(b0Var, null);
            }
            c(b0Var7, false);
            this.f26432f--;
            this.f26433g++;
            return;
        }
        if (b0Var5.f26338n > b0Var6.f26338n) {
            b0 b0Var8 = b0Var5.f26333f;
            while (true) {
                b0 b0Var9 = b0Var8;
                b0Var3 = b0Var5;
                b0Var5 = b0Var9;
                if (b0Var5 == null) {
                    break;
                } else {
                    b0Var8 = b0Var5.f26333f;
                }
            }
        } else {
            b0 b0Var10 = b0Var6.f26332e;
            while (true) {
                b0Var2 = b0Var6;
                b0Var6 = b0Var10;
                if (b0Var6 == null) {
                    break;
                } else {
                    b0Var10 = b0Var6.f26332e;
                }
            }
            b0Var3 = b0Var2;
        }
        d(b0Var3, false);
        b0 b0Var11 = b0Var.f26332e;
        if (b0Var11 != null) {
            i16 = b0Var11.f26338n;
            b0Var3.f26332e = b0Var11;
            b0Var11.f26331d = b0Var3;
            b0Var.f26332e = null;
        } else {
            i16 = 0;
        }
        b0 b0Var12 = b0Var.f26333f;
        if (b0Var12 != null) {
            i17 = b0Var12.f26338n;
            b0Var3.f26333f = b0Var12;
            b0Var12.f26331d = b0Var3;
            b0Var.f26333f = null;
        }
        b0Var3.f26338n = Math.max(i16, i17) + 1;
        e(b0Var, b0Var3);
    }

    public final void e(b0 b0Var, b0 b0Var2) {
        b0 b0Var3 = b0Var.f26331d;
        b0Var.f26331d = null;
        if (b0Var2 != null) {
            b0Var2.f26331d = b0Var3;
        }
        if (b0Var3 == null) {
            this.f26431e = b0Var2;
        } else if (b0Var3.f26332e == b0Var) {
            b0Var3.f26332e = b0Var2;
        } else {
            b0Var3.f26333f = b0Var2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        x xVar = this.f26435i;
        if (xVar != null) {
            return xVar;
        }
        x xVar2 = new x(this);
        this.f26435i = xVar2;
        return xVar2;
    }

    public final void f(b0 b0Var) {
        b0 b0Var2 = b0Var.f26332e;
        b0 b0Var3 = b0Var.f26333f;
        b0 b0Var4 = b0Var3.f26332e;
        b0 b0Var5 = b0Var3.f26333f;
        b0Var.f26333f = b0Var4;
        if (b0Var4 != null) {
            b0Var4.f26331d = b0Var;
        }
        e(b0Var, b0Var3);
        b0Var3.f26332e = b0Var;
        b0Var.f26331d = b0Var3;
        int iMax = Math.max(b0Var2 != null ? b0Var2.f26338n : 0, b0Var4 != null ? b0Var4.f26338n : 0) + 1;
        b0Var.f26338n = iMax;
        b0Var3.f26338n = Math.max(iMax, b0Var5 != null ? b0Var5.f26338n : 0) + 1;
    }

    public final void g(b0 b0Var) {
        b0 b0Var2 = b0Var.f26332e;
        b0 b0Var3 = b0Var.f26333f;
        b0 b0Var4 = b0Var2.f26332e;
        b0 b0Var5 = b0Var2.f26333f;
        b0Var.f26332e = b0Var5;
        if (b0Var5 != null) {
            b0Var5.f26331d = b0Var;
        }
        e(b0Var, b0Var2);
        b0Var2.f26333f = b0Var;
        b0Var.f26331d = b0Var2;
        int iMax = Math.max(b0Var3 != null ? b0Var3.f26338n : 0, b0Var5 != null ? b0Var5.f26338n : 0) + 1;
        b0Var.f26338n = iMax;
        b0Var2.f26338n = Math.max(iMax, b0Var4 != null ? b0Var4.f26338n : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        b0 b0VarA;
        if (obj != null) {
            try {
                b0VarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        } else {
            b0VarA = null;
        }
        if (b0VarA != null) {
            return b0VarA.f26337m;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        z zVar = this.f26436m;
        if (zVar != null) {
            return zVar;
        }
        z zVar2 = new z(this);
        this.f26436m = zVar2;
        return zVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        b0 b0VarA = a(obj, true);
        Object obj3 = b0VarA.f26337m;
        b0VarA.f26337m = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        b0 b0VarA;
        if (obj != null) {
            try {
                b0VarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        } else {
            b0VarA = null;
        }
        if (b0VarA != null) {
            d(b0VarA, true);
        }
        if (b0VarA != null) {
            return b0VarA.f26337m;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f26432f;
    }
}
