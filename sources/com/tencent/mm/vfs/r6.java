package com.tencent.mm.vfs;

import android.net.Uri;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class r6 implements Comparable {

    /* renamed from: d */
    public final z7 f199852d;

    /* renamed from: e */
    public z2 f199853e;

    public r6(String str) {
        this(z7.a(str));
    }

    public static r6 j(File file) {
        if (file != null) {
            return new r6(file);
        }
        return null;
    }

    public String[] B() {
        Iterable iterableY;
        z2 z2VarJ = J();
        if (!z2VarJ.a() || (iterableY = z2VarJ.f199952a.y(z2VarJ.f199953b)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterableY.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public String[] D(b7 b7Var) {
        Iterable<String> iterableY;
        if (b7Var == null) {
            return B();
        }
        z2 z2VarJ = J();
        if (!z2VarJ.a() || (iterableY = z2VarJ.f199952a.y(z2VarJ.f199953b)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : iterableY) {
            if (b7Var.a(this, str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public r6[] E() {
        Iterable iterableY;
        z2 z2VarJ = J();
        if (!z2VarJ.a() || (iterableY = z2VarJ.f199952a.y(z2VarJ.f199953b)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterableY.iterator();
        while (it.hasNext()) {
            arrayList.add(new r6((String) it.next(), this.f199852d));
        }
        return (r6[]) arrayList.toArray(new r6[0]);
    }

    public r6[] F(t6 t6Var) {
        Iterable iterableY;
        if (t6Var == null) {
            return E();
        }
        z2 z2VarJ = J();
        if (!z2VarJ.a() || (iterableY = z2VarJ.f199952a.y(z2VarJ.f199953b)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterableY.iterator();
        while (it.hasNext()) {
            r6 r6Var = new r6((String) it.next(), this.f199852d);
            if (t6Var.accept(r6Var)) {
                arrayList.add(r6Var);
            }
        }
        return (r6[]) arrayList.toArray(new r6[0]);
    }

    public r6[] G(b7 b7Var) {
        Iterable<String> iterableY;
        if (b7Var == null) {
            return E();
        }
        z2 z2VarJ = J();
        if (!z2VarJ.a() || (iterableY = z2VarJ.f199952a.y(z2VarJ.f199953b)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : iterableY) {
            if (b7Var.a(this, str)) {
                arrayList.add(new r6(str, this.f199852d));
            }
        }
        return (r6[]) arrayList.toArray(new r6[0]);
    }

    public boolean H() {
        z2 z2VarJ = J();
        if (z2VarJ.a()) {
            return z2VarJ.f199952a.t(z2VarJ.f199953b);
        }
        return false;
    }

    public boolean I(r6 r6Var) {
        z2 z2VarJ = J();
        z2 z2VarJ2 = r6Var.J();
        if (z2VarJ.a() && z2VarJ2.a()) {
            try {
                return z2VarJ2.f199952a.v(z2VarJ2.f199953b, z2VarJ.f199952a, z2VarJ.f199953b);
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public z2 J() {
        z2 z2VarO = a3.f199467a.o(this.f199852d, this.f199853e);
        this.f199853e = z2VarO;
        return z2VarO;
    }

    public boolean L(long j16) {
        z2 z2VarJ = J();
        if (z2VarJ.a()) {
            return z2VarJ.f199952a.o(z2VarJ.f199953b, j16);
        }
        return false;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return t().compareTo(((r6) obj).t());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r6)) {
            return false;
        }
        return this.f199852d.equals(((r6) obj).f199852d);
    }

    public String getName() {
        String str = this.f199852d.f199965f;
        int iLastIndexOf = str.lastIndexOf("/");
        return iLastIndexOf < 0 ? str : str.substring(iLastIndexOf + 1);
    }

    public boolean h() {
        z2 z2VarJ = J();
        if (!z2VarJ.a()) {
            return false;
        }
        q2 q2Var = z2VarJ.f199952a;
        String str = z2VarJ.f199953b;
        String strZ = q2Var.z(str, false);
        return strZ != null ? new File(strZ).canRead() : q2Var.B(str);
    }

    public int hashCode() {
        return t().hashCode() ^ 1234321;
    }

    public boolean i() {
        z2 z2VarJ = J();
        if (!z2VarJ.a()) {
            return false;
        }
        q2 q2Var = z2VarJ.f199952a;
        if ((q2Var.p() & 1) == 0) {
            return false;
        }
        String str = z2VarJ.f199953b;
        String strZ = q2Var.z(str, true);
        return strZ != null ? new File(strZ).canWrite() : q2Var.B(str);
    }

    public boolean k() throws IOException {
        z2 z2VarJ = J();
        if (!z2VarJ.a()) {
            throw new FileNotFoundException("Cannot resolve path or URI: " + this.f199852d);
        }
        q2 q2Var = z2VarJ.f199952a;
        String str = z2VarJ.f199953b;
        if (q2Var.B(str)) {
            return false;
        }
        q2Var.c(str, false).close();
        return true;
    }

    public boolean l() {
        z2 z2VarJ = J();
        return z2VarJ.a() && z2VarJ.f199952a.e(z2VarJ.f199953b);
    }

    public boolean m() {
        z2 z2VarJ = J();
        if (z2VarJ.a()) {
            return z2VarJ.f199952a.B(z2VarJ.f199953b);
        }
        return false;
    }

    public r6 n() {
        return new r6((String) null, p());
    }

    public String o() {
        return p().toString();
    }

    public final z7 p() {
        z7 z7Var = this.f199852d;
        String str = z7Var.f199965f;
        boolean z16 = true;
        if (!(z7Var.f199963d != null) && (str.length() <= 0 || str.charAt(0) != '/')) {
            z16 = false;
        }
        if (z16) {
            return z7Var;
        }
        String str2 = z7Var.f199965f;
        String property = System.getProperty("user.dir");
        if (!str2.isEmpty()) {
            property = property + '/' + str2;
        }
        return new z7(z7Var.f199963d, z7Var.f199964e, property, z7Var.f199966g, z7Var.f199967h);
    }

    public String q() {
        z7 z7VarS = s();
        if (z7VarS == null) {
            return null;
        }
        return z7VarS.toString();
    }

    public r6 r() {
        z7 z7VarS = s();
        if (z7VarS == null) {
            return null;
        }
        return new r6((String) null, z7VarS);
    }

    public z7 s() {
        z7 z7Var = this.f199852d;
        String str = z7Var.f199965f;
        int length = str.length();
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf == -1 || str.charAt(length - 1) == '/') {
            return null;
        }
        return new z7(z7Var.f199963d, z7Var.f199964e, (str.indexOf(47) == iLastIndexOf && str.charAt(0) == '/') ? str.substring(0, iLastIndexOf + 1) : str.substring(0, iLastIndexOf), z7Var.f199966g, z7Var.f199967h);
    }

    public String t() {
        return this.f199852d.toString();
    }

    public String toString() {
        return this.f199852d.toString();
    }

    public long u() {
        o2 o2VarG;
        z2 z2VarJ = J();
        if (z2VarJ.a() && (o2VarG = z2VarJ.f199952a.g(z2VarJ.f199953b)) != null) {
            return o2VarG.f199790c;
        }
        return 0L;
    }

    public boolean w() {
        x1 x1VarM;
        z2 z2VarJ = J();
        return z2VarJ.a() && (x1VarM = z2VarJ.f199952a.m(z2VarJ.f199953b)) != null && x1VarM.f199922f;
    }

    public boolean x() {
        x1 x1VarM;
        z2 z2VarJ = J();
        return (!z2VarJ.a() || (x1VarM = z2VarJ.f199952a.m(z2VarJ.f199953b)) == null || x1VarM.f199922f) ? false : true;
    }

    public long y() {
        x1 x1VarM;
        z2 z2VarJ = J();
        if (z2VarJ.a() && (x1VarM = z2VarJ.f199952a.m(z2VarJ.f199953b)) != null) {
            return x1VarM.f199921e;
        }
        return 0L;
    }

    public long z() {
        x1 x1VarM;
        z2 z2VarJ = J();
        if (z2VarJ.a() && (x1VarM = z2VarJ.f199952a.m(z2VarJ.f199953b)) != null) {
            return x1VarM.f199919c;
        }
        return 0L;
    }

    public r6(z7 z7Var) {
        this.f199853e = null;
        String str = z7Var.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!z7Var.f199965f.equals(strK)) {
                z7Var = new z7(z7Var.f199963d, z7Var.f199964e, strK, z7Var.f199966g, z7Var.f199967h);
            }
        }
        this.f199852d = z7Var;
    }

    public r6(Uri uri) {
        this(new z7(uri));
    }

    public r6(File file) {
        this.f199853e = null;
        this.f199852d = new z7(null, null, file.getPath(), null, null);
    }

    public r6(r6 r6Var) {
        this.f199853e = null;
        this.f199852d = r6Var.f199852d;
        this.f199853e = r6Var.f199853e;
    }

    public r6(String str, String str2) {
        z7 z7VarA = str == null ? null : z7.a(str);
        this.f199853e = null;
        if (z7VarA == null) {
            this.f199852d = new z7(null, null, e8.k(str2, false, false), null, null);
            return;
        }
        boolean zIsEmpty = str2.isEmpty();
        String strK = z7VarA.f199965f;
        if (!zIsEmpty) {
            strK = e8.k(strK + '/' + str2, false, false);
        }
        this.f199852d = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r6(r6 r6Var, String str) {
        z7 z7Var;
        String strK = e8.k(str, false, true);
        if (r6Var == null) {
            z7Var = z7.f199962i;
        } else {
            z7Var = r6Var.f199852d;
        }
        this(strK, z7Var);
    }

    public r6(File file, String str) {
        this(new File(file, str));
    }

    public r6(String str, z7 z7Var) {
        this.f199853e = null;
        if (str != null && !str.isEmpty()) {
            String str2 = z7Var.f199965f;
            this.f199852d = new z7(z7Var.f199963d, z7Var.f199964e, str2 + '/' + str, z7Var.f199966g, z7Var.f199967h);
            return;
        }
        this.f199852d = z7Var;
    }
}
