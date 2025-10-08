package com.tencent.mm.vfs;

import com.tencent.stubs.logger.Log;
import java.util.Map;

/* loaded from: classes10.dex */
public class t5 {

    /* renamed from: a, reason: collision with root package name */
    public final a0 f199873a;

    /* renamed from: b, reason: collision with root package name */
    public Object f199874b;

    public t5(a0 a0Var) {
        this.f199873a = a0Var;
    }

    public Object a(Map map, String str) {
        if (this.f199874b == null) {
            this.f199874b = this.f199873a.b(map);
            Log.i("VFS.FileSystemManager", "configure: " + str + " => " + this.f199874b);
        }
        return this.f199874b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof t5) {
            if (this.f199873a.equals(((t5) obj).f199873a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return t5.class.hashCode() ^ this.f199873a.hashCode();
    }

    public String toString() {
        a0 a0Var = this.f199873a;
        return a0Var == null ? "[NULL]" : a0Var.toString();
    }

    public t5(t5 t5Var) {
        this.f199873a = t5Var.f199873a;
        this.f199874b = null;
    }
}
