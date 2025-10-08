package rl5;

import bm5.b0;
import bm5.j0;
import bm5.v;
import bm5.w;
import bm5.x;
import bm5.z;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class k implements Closeable, Flushable {
    public static final Pattern A = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: d */
    public final wl5.b f346895d;

    /* renamed from: e */
    public final File f346896e;

    /* renamed from: f */
    public final File f346897f;

    /* renamed from: g */
    public final File f346898g;

    /* renamed from: h */
    public final File f346899h;

    /* renamed from: i */
    public final int f346900i;

    /* renamed from: m */
    public final long f346901m;

    /* renamed from: n */
    public final int f346902n;

    /* renamed from: p */
    public bm5.l f346904p;

    /* renamed from: r */
    public int f346906r;

    /* renamed from: s */
    public boolean f346907s;

    /* renamed from: t */
    public boolean f346908t;

    /* renamed from: u */
    public boolean f346909u;

    /* renamed from: v */
    public boolean f346910v;

    /* renamed from: w */
    public boolean f346911w;

    /* renamed from: y */
    public final Executor f346913y;

    /* renamed from: o */
    public long f346903o = 0;

    /* renamed from: q */
    public final LinkedHashMap f346905q = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: x */
    public long f346912x = 0;

    /* renamed from: z */
    public final Runnable f346914z = new e(this);

    public k(wl5.b bVar, File file, int i16, int i17, long j16, Executor executor) {
        this.f346895d = bVar;
        this.f346896e = file;
        this.f346900i = i16;
        this.f346897f = new File(file, "journal");
        this.f346898g = new File(file, "journal.tmp");
        this.f346899h = new File(file, "journal.bkp");
        this.f346902n = i17;
        this.f346901m = j16;
        this.f346913y = executor;
    }

    public final synchronized void a() {
        try {
            synchronized (this) {
            }
        } catch (Throwable th6) {
            throw th6;
        }
        if (this.f346909u) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public synchronized void b(h hVar, boolean z16) {
        i iVar = hVar.f346879a;
        if (iVar.f346888f != hVar) {
            throw new IllegalStateException();
        }
        if (z16 && !iVar.f346887e) {
            for (int i16 = 0; i16 < this.f346902n; i16++) {
                if (!hVar.f346880b[i16]) {
                    hVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i16);
                }
                wl5.b bVar = this.f346895d;
                File file = iVar.f346886d[i16];
                ((wl5.a) bVar).getClass();
                if (!file.exists()) {
                    hVar.a();
                    return;
                }
            }
        }
        for (int i17 = 0; i17 < this.f346902n; i17++) {
            File file2 = iVar.f346886d[i17];
            if (z16) {
                ((wl5.a) this.f346895d).getClass();
                if (file2.exists()) {
                    File file3 = iVar.f346885c[i17];
                    ((wl5.a) this.f346895d).c(file2, file3);
                    long j16 = iVar.f346884b[i17];
                    ((wl5.a) this.f346895d).getClass();
                    long length = file3.length();
                    iVar.f346884b[i17] = length;
                    this.f346903o = (this.f346903o - j16) + length;
                }
            } else {
                ((wl5.a) this.f346895d).a(file2);
            }
        }
        this.f346906r++;
        iVar.f346888f = null;
        if (iVar.f346887e || z16) {
            iVar.f346887e = true;
            z zVar = (z) this.f346904p;
            zVar.J0("CLEAN");
            zVar.e(32);
            ((z) this.f346904p).J0(iVar.f346883a);
            bm5.l lVar = this.f346904p;
            for (long j17 : iVar.f346884b) {
                z zVar2 = (z) lVar;
                zVar2.e(32);
                zVar2.x(j17);
            }
            ((z) this.f346904p).e(10);
            if (z16) {
                long j18 = this.f346912x;
                this.f346912x = 1 + j18;
                iVar.f346889g = j18;
            }
        } else {
            this.f346905q.remove(iVar.f346883a);
            z zVar3 = (z) this.f346904p;
            zVar3.J0("REMOVE");
            zVar3.e(32);
            ((z) this.f346904p).J0(iVar.f346883a);
            ((z) this.f346904p).e(10);
        }
        ((z) this.f346904p).flush();
        if (this.f346903o > this.f346901m || j()) {
            this.f346913y.execute(this.f346914z);
        }
    }

    public synchronized h c(String str, long j16) {
        i();
        a();
        z(str);
        i iVar = (i) this.f346905q.get(str);
        if (j16 != -1 && (iVar == null || iVar.f346889g != j16)) {
            return null;
        }
        if (iVar != null && iVar.f346888f != null) {
            return null;
        }
        if (!this.f346910v && !this.f346911w) {
            this.f346904p.J0("DIRTY").e(32).J0(str).e(10);
            this.f346904p.flush();
            if (this.f346907s) {
                return null;
            }
            if (iVar == null) {
                iVar = new i(this, str);
                this.f346905q.put(str, iVar);
            }
            h hVar = new h(this, iVar);
            iVar.f346888f = hVar;
            return hVar;
        }
        this.f346913y.execute(this.f346914z);
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f346908t && !this.f346909u) {
            for (i iVar : (i[]) this.f346905q.values().toArray(new i[this.f346905q.size()])) {
                h hVar = iVar.f346888f;
                if (hVar != null) {
                    hVar.a();
                }
            }
            y();
            this.f346904p.close();
            this.f346904p = null;
            this.f346909u = true;
            return;
        }
        this.f346909u = true;
    }

    public synchronized j f(String str) {
        i();
        a();
        z(str);
        i iVar = (i) this.f346905q.get(str);
        if (iVar != null && iVar.f346887e) {
            j jVarA = iVar.a();
            if (jVarA == null) {
                return null;
            }
            this.f346906r++;
            this.f346904p.J0("READ").e(32).J0(str).e(10);
            if (j()) {
                this.f346913y.execute(this.f346914z);
            }
            return jVarA;
        }
        return null;
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.f346908t) {
            a();
            y();
            this.f346904p.flush();
        }
    }

    public synchronized void i() {
        if (this.f346908t) {
            return;
        }
        wl5.b bVar = this.f346895d;
        File file = this.f346899h;
        ((wl5.a) bVar).getClass();
        if (file.exists()) {
            wl5.b bVar2 = this.f346895d;
            File file2 = this.f346897f;
            ((wl5.a) bVar2).getClass();
            if (file2.exists()) {
                ((wl5.a) this.f346895d).a(this.f346899h);
            } else {
                ((wl5.a) this.f346895d).c(this.f346899h, this.f346897f);
            }
        }
        wl5.b bVar3 = this.f346895d;
        File file3 = this.f346897f;
        ((wl5.a) bVar3).getClass();
        if (file3.exists()) {
            try {
                q();
                n();
                this.f346908t = true;
                return;
            } catch (IOException e16) {
                xl5.k.f424770a.l(5, "DiskLruCache " + this.f346896e + " is corrupt: " + e16.getMessage() + ", removing", e16);
                try {
                    close();
                    ((wl5.a) this.f346895d).b(this.f346896e);
                    this.f346909u = false;
                } catch (Throwable th6) {
                    this.f346909u = false;
                    throw th6;
                }
            }
        }
        u();
        this.f346908t = true;
    }

    public boolean j() {
        int i16 = this.f346906r;
        return i16 >= 2000 && i16 >= this.f346905q.size();
    }

    public final bm5.l k() {
        x xVar;
        File appendingSink = this.f346897f;
        ((wl5.a) this.f346895d).getClass();
        try {
            Logger logger = w.f17086a;
            o.g(appendingSink, "$this$appendingSink");
            xVar = new x(new FileOutputStream(appendingSink, true), new j0());
        } catch (FileNotFoundException unused) {
            appendingSink.getParentFile().mkdirs();
            Logger logger2 = w.f17086a;
            xVar = new x(new FileOutputStream(appendingSink, true), new j0());
        }
        return v.a(new f(this, xVar));
    }

    public final void n() throws IOException {
        File file = this.f346898g;
        wl5.b bVar = this.f346895d;
        ((wl5.a) bVar).a(file);
        Iterator it = this.f346905q.values().iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            h hVar = iVar.f346888f;
            int i16 = this.f346902n;
            int i17 = 0;
            if (hVar == null) {
                while (i17 < i16) {
                    this.f346903o += iVar.f346884b[i17];
                    i17++;
                }
            } else {
                iVar.f346888f = null;
                while (i17 < i16) {
                    ((wl5.a) bVar).a(iVar.f346885c[i17]);
                    ((wl5.a) bVar).a(iVar.f346886d[i17]);
                    i17++;
                }
                it.remove();
            }
        }
    }

    public final void q() throws IOException {
        File file = this.f346897f;
        ((wl5.a) this.f346895d).getClass();
        bm5.m mVarB = v.b(v.e(file));
        try {
            b0 b0Var = (b0) mVarB;
            String strV0 = b0Var.V0();
            String strV02 = b0Var.V0();
            String strV03 = b0Var.V0();
            String strV04 = b0Var.V0();
            String strV05 = b0Var.V0();
            if (!"libcore.io.DiskLruCache".equals(strV0) || !"1".equals(strV02) || !Integer.toString(this.f346900i).equals(strV03) || !Integer.toString(this.f346902n).equals(strV04) || !"".equals(strV05)) {
                throw new IOException("unexpected journal header: [" + strV0 + ", " + strV02 + ", " + strV04 + ", " + strV05 + "]");
            }
            int i16 = 0;
            while (true) {
                try {
                    t(b0Var.V0());
                    i16++;
                } catch (EOFException unused) {
                    this.f346906r = i16 - this.f346905q.size();
                    if (b0Var.u1()) {
                        this.f346904p = k();
                    } else {
                        u();
                    }
                    ql5.e.c(mVarB);
                    return;
                }
            }
        } catch (Throwable th6) {
            ql5.e.c(mVarB);
            throw th6;
        }
    }

    public final void t(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i16 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i16);
        LinkedHashMap linkedHashMap = this.f346905q;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i16);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i16, iIndexOf2);
        }
        i iVar = (i) linkedHashMap.get(strSubstring);
        if (iVar == null) {
            iVar = new i(this, strSubstring);
            linkedHashMap.put(strSubstring, iVar);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                iVar.f346888f = new h(this, iVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        iVar.f346887e = true;
        iVar.f346888f = null;
        if (strArrSplit.length != iVar.f346890h.f346902n) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i17 = 0; i17 < strArrSplit.length; i17++) {
            try {
                iVar.f346884b[i17] = Long.parseLong(strArrSplit[i17]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    public synchronized void u() {
        x xVar;
        bm5.l lVar = this.f346904p;
        if (lVar != null) {
            ((z) lVar).close();
        }
        wl5.b bVar = this.f346895d;
        File sink = this.f346898g;
        ((wl5.a) bVar).getClass();
        try {
            Logger logger = w.f17086a;
            o.g(sink, "$this$sink");
            xVar = new x(new FileOutputStream(sink, false), new j0());
        } catch (FileNotFoundException unused) {
            sink.getParentFile().mkdirs();
            Logger logger2 = w.f17086a;
            xVar = new x(new FileOutputStream(sink, false), new j0());
        }
        bm5.l lVarA = v.a(xVar);
        try {
            z zVar = (z) lVarA;
            zVar.J0("libcore.io.DiskLruCache");
            zVar.e(10);
            z zVar2 = (z) lVarA;
            zVar2.J0("1");
            zVar2.e(10);
            zVar2.x(this.f346900i);
            zVar2.e(10);
            zVar2.x(this.f346902n);
            zVar2.e(10);
            zVar2.e(10);
            for (i iVar : this.f346905q.values()) {
                if (iVar.f346888f != null) {
                    zVar2.J0("DIRTY");
                    zVar2.e(32);
                    zVar2.J0(iVar.f346883a);
                    zVar2.e(10);
                } else {
                    zVar2.J0("CLEAN");
                    zVar2.e(32);
                    zVar2.J0(iVar.f346883a);
                    for (long j16 : iVar.f346884b) {
                        z zVar3 = (z) lVarA;
                        zVar3.e(32);
                        zVar3.x(j16);
                    }
                    zVar2.e(10);
                }
            }
            zVar2.close();
            wl5.b bVar2 = this.f346895d;
            File file = this.f346897f;
            ((wl5.a) bVar2).getClass();
            if (file.exists()) {
                ((wl5.a) this.f346895d).c(this.f346897f, this.f346899h);
            }
            ((wl5.a) this.f346895d).c(this.f346898g, this.f346897f);
            ((wl5.a) this.f346895d).a(this.f346899h);
            this.f346904p = k();
            this.f346907s = false;
            this.f346911w = false;
        } catch (Throwable th6) {
            ((z) lVarA).close();
            throw th6;
        }
    }

    public boolean v(i iVar) {
        h hVar = iVar.f346888f;
        if (hVar != null) {
            hVar.c();
        }
        for (int i16 = 0; i16 < this.f346902n; i16++) {
            ((wl5.a) this.f346895d).a(iVar.f346885c[i16]);
            long j16 = this.f346903o;
            long[] jArr = iVar.f346884b;
            this.f346903o = j16 - jArr[i16];
            jArr[i16] = 0;
        }
        this.f346906r++;
        bm5.l lVarE = this.f346904p.J0("REMOVE").e(32);
        String str = iVar.f346883a;
        lVarE.J0(str).e(10);
        this.f346905q.remove(str);
        if (j()) {
            this.f346913y.execute(this.f346914z);
        }
        return true;
    }

    public void y() {
        while (this.f346903o > this.f346901m) {
            v((i) this.f346905q.values().iterator().next());
        }
        this.f346910v = false;
    }

    public final void z(String str) {
        if (A.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }
}
