package jx1;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import h65.j;
import java.util.LinkedList;
import wq4.a2;
import wq4.b2;
import wq4.m76;
import wq4.q96;
import wq4.z1;

/* loaded from: classes14.dex */
public final class c {

    /* renamed from: b */
    public static volatile c f284472b;

    /* renamed from: a */
    public final d f284473a;

    public c() {
        d dVar = new d();
        this.f284473a = dVar;
        if (fx1.b.o()) {
            dVar.f284474a.getClass();
            m2.j("HABBYGE-MALI.ActivityStackDao", "ActivityStackDao reset", null);
            gx1.c.d("hell_astackd_mmkv_key", new byte[0]);
        }
    }

    public static c d() {
        if (f284472b == null) {
            synchronized (c.class) {
                if (f284472b == null) {
                    f284472b = new c();
                }
            }
        }
        return f284472b;
    }

    public void a(String str, int i16) {
        m76 m76Var;
        a2 a2Var;
        this.f284473a.f284474a.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        b2 b2VarA = b.a();
        LinkedList linkedList = b2VarA.f395254d;
        boolean z16 = false;
        if (!linkedList.isEmpty() && !TextUtils.isEmpty(str) && (m76Var = (m76) linkedList.getLast()) != null) {
            LinkedList linkedList2 = m76Var.f404745e;
            if (!linkedList2.isEmpty() && (a2Var = (a2) linkedList2.getLast()) != null && !a2Var.f394362d.f408147d.equals(str)) {
                h65.b bVarJ = f.j(b2VarA, str, i16);
                int iIntValue = ((Integer) bVarJ.a(0)).intValue();
                int iIntValue2 = ((Integer) bVarJ.a(1)).intValue();
                if (iIntValue >= 0) {
                    m76 m76Var2 = (m76) linkedList.remove(iIntValue);
                    int size = m76Var2.f404745e.size() - 1;
                    if (iIntValue2 < size) {
                        while (size > iIntValue2) {
                            m76Var2.f404745e.remove(size);
                            size--;
                        }
                    }
                    linkedList.addLast(m76Var2);
                    z16 = true;
                }
            }
        }
        if (z16) {
            b.b(b2VarA);
        }
    }

    public a2 b(String str) {
        this.f284473a.f284474a.getClass();
        b2 b2VarA = b.a();
        h65.b bVarJ = f.j(b2VarA, str, 0);
        int iIntValue = ((Integer) bVarJ.a(0)).intValue();
        int iIntValue2 = ((Integer) bVarJ.a(1)).intValue();
        if (iIntValue < 0 || iIntValue2 < 0) {
            return null;
        }
        return (a2) ((m76) b2VarA.f395254d.get(iIntValue)).f404745e.get(iIntValue2);
    }

    public h65.b c() {
        a2 a2Var;
        z1 z1Var = b.a().f395255e;
        if (z1Var != null && (a2Var = z1Var.f415676d) != null) {
            q96 q96Var = a2Var.f394362d;
            return j.c(q96Var.f408147d, Integer.valueOf(q96Var.f408148e));
        }
        return j.c(null, null);
    }

    public h65.b e() {
        a2 a2Var;
        z1 z1Var = b.a().f395255e;
        if (z1Var != null && (a2Var = z1Var.f415678f) != null) {
            q96 q96Var = a2Var.f394362d;
            return j.c(q96Var.f408147d, Integer.valueOf(q96Var.f408148e));
        }
        return j.c(null, null);
    }

    public h65.b f() {
        a2 a2Var;
        z1 z1Var = b.a().f395255e;
        if (z1Var != null && (a2Var = z1Var.f415677e) != null) {
            q96 q96Var = a2Var.f394362d;
            return j.c(q96Var.f408147d, Integer.valueOf(q96Var.f408148e));
        }
        return j.c(null, null);
    }

    public a2 g() {
        return (a2) this.f284473a.f284474a.b().a(1);
    }

    public void h(String str, int i16, a aVar) {
        b2 b2VarA = b.a();
        if (b2VarA.f395255e == null) {
            b2VarA.f395255e = new z1();
        }
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            z1 z1Var = b2VarA.f395255e;
            if (z1Var.f415676d == null) {
                z1Var.f415676d = new a2();
            }
            a2 a2Var = b2VarA.f395255e.f415676d;
            if (a2Var.f394362d == null) {
                a2Var.f394362d = new q96();
            }
            a2 a2Var2 = b2VarA.f395255e.f415676d;
            q96 q96Var = a2Var2.f394362d;
            q96Var.f408147d = str;
            q96Var.f408148e = i16;
            a2Var2.f394364f = 0;
        } else if (iOrdinal == 1) {
            z1 z1Var2 = b2VarA.f395255e;
            if (z1Var2.f415677e == null) {
                z1Var2.f415677e = new a2();
            }
            a2 a2Var3 = b2VarA.f395255e.f415677e;
            if (a2Var3.f394362d == null) {
                a2Var3.f394362d = new q96();
            }
            a2 a2Var4 = b2VarA.f395255e.f415677e;
            q96 q96Var2 = a2Var4.f394362d;
            q96Var2.f408147d = str;
            q96Var2.f408148e = i16;
            a2Var4.f394364f = 1;
        } else if (iOrdinal == 2) {
            z1 z1Var3 = b2VarA.f395255e;
            if (z1Var3.f415678f == null) {
                z1Var3.f415678f = new a2();
            }
            a2 a2Var5 = b2VarA.f395255e.f415678f;
            if (a2Var5.f394362d == null) {
                a2Var5.f394362d = new q96();
            }
            a2 a2Var6 = b2VarA.f395255e.f415678f;
            q96 q96Var3 = a2Var6.f394362d;
            q96Var3.f408147d = str;
            q96Var3.f408148e = i16;
            a2Var6.f394364f = 2;
        } else if (iOrdinal == 3) {
            z1 z1Var4 = b2VarA.f395255e;
            if (z1Var4.f415679g == null) {
                z1Var4.f415679g = new a2();
            }
            a2 a2Var7 = b2VarA.f395255e.f415679g;
            if (a2Var7.f394362d == null) {
                a2Var7.f394362d = new q96();
            }
            a2 a2Var8 = b2VarA.f395255e.f415679g;
            q96 q96Var4 = a2Var8.f394362d;
            q96Var4.f408147d = str;
            q96Var4.f408148e = i16;
            a2Var8.f394364f = 3;
        }
        b.b(b2VarA);
    }

    public void i(String str, String str2, int i16) {
        a2 a2Var;
        if (str == null || str2 == null || kx1.a.a() == 8) {
            return;
        }
        this.f284473a.f284474a.getClass();
        b2 b2VarA = b.a();
        z1 z1Var = b2VarA.f395255e;
        if (z1Var != null && (a2Var = z1Var.f415678f) != null && str.equals(a2Var.f394362d.f408147d)) {
            a2 a2Var2 = b2VarA.f395255e.f415678f;
            a2Var2.f394365g = str2;
            a2Var2.f394369n = i16;
        }
        h65.b bVarJ = f.j(b2VarA, str, 0);
        int iIntValue = ((Integer) bVarJ.a(0)).intValue();
        int iIntValue2 = ((Integer) bVarJ.a(1)).intValue();
        if (iIntValue < 0 || iIntValue2 < 0) {
            return;
        }
        ((a2) ((m76) b2VarA.f395254d.get(iIntValue)).f404745e.get(iIntValue2)).f394366h = str2;
        b.b(b2VarA);
    }

    public void j(String str, String str2, int i16) {
        a2 a2Var;
        if (str == null || str2 == null) {
            return;
        }
        this.f284473a.f284474a.getClass();
        b2 b2VarA = b.a();
        z1 z1Var = b2VarA.f395255e;
        if (z1Var != null && (a2Var = z1Var.f415677e) != null && str.equals(a2Var.f394362d.f408147d)) {
            a2 a2Var2 = b2VarA.f395255e.f415677e;
            a2Var2.f394365g = str2;
            a2Var2.f394369n = i16;
        }
        h65.b bVarJ = f.j(b2VarA, str, 0);
        int iIntValue = ((Integer) bVarJ.a(0)).intValue();
        int iIntValue2 = ((Integer) bVarJ.a(1)).intValue();
        if (iIntValue < 0 || iIntValue2 < 0) {
            return;
        }
        a2 a2Var3 = (a2) ((m76) b2VarA.f395254d.get(iIntValue)).f404745e.get(iIntValue2);
        a2Var3.f394365g = str2;
        a2Var3.f394369n = i16;
        b.b(b2VarA);
    }
}
