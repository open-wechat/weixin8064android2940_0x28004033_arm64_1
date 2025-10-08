package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes8.dex */
public final class p2 {

    /* renamed from: a */
    public static final p2 f85551a = new p2();

    /* renamed from: b */
    public static r6 f85552b;

    /* renamed from: c */
    public static final String f85553c;

    /* renamed from: d */
    public static r6 f85554d;

    static {
        f85553c = vn.w0.q() ? "arm64-v8a" : "armeabi-v7a";
    }

    public final boolean a(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        r6 r6Var = new r6(snapshotInfo.f85421i);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotManager", "deleteSnapshotFile, snapshot: " + r6Var, null);
        return r6Var.l();
    }

    public final r6 b(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        r6 r6Var = f85554d;
        if (r6Var == null) {
            r6 r6VarC = c();
            if (r6VarC != null) {
                r6 r6Var2 = new r6(r6VarC, f85553c);
                if (!r6Var2.m()) {
                    w6.v(r6Var2.o());
                }
                r6Var = r6Var2;
            } else {
                r6Var = null;
            }
            f85554d = r6Var;
        }
        if (r6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibV8SnapshotManager", "getOrCreateSnapshotDir, curArchSnapshotParentDir is null", null);
            return null;
        }
        z7 z7VarA = z7.a(snapshotInfo.f85418f);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        kotlin.jvm.internal.o.f(strSubstring, "getName(...)");
        r6 r6Var3 = new r6(r6Var, strSubstring);
        if (!r6Var3.m()) {
            w6.v(r6Var3.o());
        }
        r6 r6Var4 = new r6(r6Var3, snapshotInfo.f85420h.name());
        if (!r6Var4.m()) {
            w6.v(r6Var4.o());
        }
        r6Var4.toString();
        return r6Var4;
    }

    public final r6 c() {
        r6 r6Var = f85552b;
        if (r6Var != null) {
            return r6Var;
        }
        IPCString iPCString = (IPCString) df0.a.d(IPCVoid.f64407d, o2.f85548a);
        r6 r6Var2 = null;
        String str = iPCString != null ? iPCString.f64406d : null;
        if (str != null) {
            r6Var2 = new r6(str, "snapshot");
            if (!r6Var2.m()) {
                w6.v(r6Var2.o());
            }
        }
        r6 r6Var3 = r6Var2;
        f85552b = r6Var3;
        return r6Var3;
    }
}
