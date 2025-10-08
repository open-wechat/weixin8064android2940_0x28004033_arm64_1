package com.tencent.mm.vfs;

import android.os.Bundle;
import com.tencent.stubs.logger.Log;
import com.tencent.stubs.logger.LogPrinter;
import java.util.TreeMap;

/* loaded from: classes10.dex */
public final class t2 {

    /* renamed from: a */
    public o5 f199865a = new o5();

    /* renamed from: b */
    public boolean f199866b = false;

    /* renamed from: c */
    public final boolean f199867c;

    /* renamed from: d */
    public final /* synthetic */ b3 f199868d;

    public t2(b3 b3Var, boolean z16) {
        this.f199868d = b3Var;
        this.f199867c = z16;
    }

    public void a(boolean z16) {
        o5 o5Var;
        o5 o5Var2;
        Bundle bundleH = null;
        if (this.f199867c) {
            o5Var2 = this.f199865a;
            o5Var = null;
        } else {
            o5Var = this.f199865a;
            o5Var2 = null;
        }
        b3 b3Var = this.f199868d;
        boolean z17 = this.f199866b;
        synchronized (b3Var.f199505m) {
            if (o5Var != null) {
                try {
                    b3Var.f199507o.a(o5Var);
                    if (z16) {
                        bundleH = b3Var.f199507o.h();
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            if (o5Var2 != null) {
                b3Var.f199506n.a(o5Var2);
            }
            b3Var.m(z17);
        }
        if (bundleH != null) {
            b3Var.k(bundleH);
        }
        LogPrinter logPrinter = new LogPrinter(4, "VFS.FileSystemManager");
        if (o5Var != null) {
            Log.i("VFS.FileSystemManager", "Patched layer [PUBLIC]");
            o5Var.d(logPrinter);
        }
        if (o5Var2 != null) {
            Log.i("VFS.FileSystemManager", "Patched layer [PRIVATE]");
            o5Var2.d(logPrinter);
        }
        this.f199865a = new o5();
    }

    public t2 b(String str, FileSystem fileSystem) {
        this.f199865a.f199797b.put(str, fileSystem == null ? null : new t5(fileSystem));
        return this;
    }

    public t2 c(String str, FileSystem fileSystem) {
        this.f199865a.f199798c.put(str, fileSystem == null ? null : new t5(fileSystem));
        return this;
    }

    public t2 d(String str, String str2) {
        String strK = e8.k(str, true, false);
        ((TreeMap) this.f199865a.f199799d).put(new f1(strK), str2);
        return this;
    }

    public t2 e(String str, String str2) {
        this.f199865a.f199800e.put(str, str2);
        this.f199866b = true;
        return this;
    }

    public t2 f(String str) {
        String strK = e8.k(str, true, false);
        ((TreeMap) this.f199865a.f199799d).put(new f1(strK), null);
        return this;
    }
}
