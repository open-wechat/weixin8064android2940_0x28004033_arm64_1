package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes8.dex */
public class k2 implements t6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuggageLocalFileObjectManager f71851a;

    public k2(LuggageLocalFileObjectManager luggageLocalFileObjectManager) {
        this.f71851a = luggageLocalFileObjectManager;
    }

    @Override // com.tencent.mm.vfs.t6
    public boolean accept(r6 r6Var) {
        z7 z7VarA = z7.a(this.f71851a.f());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z7 z7VarA2 = z7.a(r6Var.q());
        String str2 = z7VarA2.f199965f;
        if (str2 != null) {
            String strK2 = e8.k(str2, false, false);
            if (!str2.equals(strK2)) {
                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        return z7VarA.equals(z7VarA2) && LuggageLocalFileObjectManager.g(r6Var, "tmp_", true);
    }
}
