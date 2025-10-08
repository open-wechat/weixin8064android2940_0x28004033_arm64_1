package kz;

import bv4.w;
import com.tencent.mm.plugin.expansions.i0;
import com.tencent.mm.plugin.expansions.u;
import com.tencent.mm.plugin.expansions.v;
import com.tencent.mm.sdk.platformtools.z;
import di5.l;
import kotlin.jvm.internal.o;
import lz.h;

@cv4.b
/* loaded from: classes11.dex */
public final class a extends w implements h {
    public boolean aa() {
        byte[] bArr = i0.f94206a;
        String str = z.f182616a;
        return true;
    }

    public boolean da(String module) {
        o.g(module, "module");
        byte[] bArr = i0.f94206a;
        String str = z.f182616a;
        return true;
    }

    public void fa(l lVar) {
        com.tencent.mm.plugin.expansions.w wVar = new com.tencent.mm.plugin.expansions.w();
        if (lVar != null) {
            lVar.invoke(wVar);
        }
        if (wVar.f94232a != null) {
            i0.b(new u(wVar));
        } else {
            i0.c(new v(wVar));
        }
    }

    public boolean ga(String libName) {
        o.g(libName, "libName");
        return i0.g(libName);
    }
}
