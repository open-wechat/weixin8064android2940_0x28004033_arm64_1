package pa0;

import f74.k8;
import urgen.ur_C563.UR_379F;
import vj.i9;

/* loaded from: classes9.dex */
public final class y3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.a f326109d;

    public y3(com.tencent.mm.plugin.finder.extension.reddot.a aVar) {
        this.f326109d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z84.c cVar = (z84.c) ((k8) ((i9) bv4.n0.c(i9.class))).f226803i.getValue();
        String path = this.f326109d.f99561e;
        cVar.getClass();
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingSyncExtension", "onReddotChanged path: ".concat(path), null);
        u01.w0 w0VarA = cVar.a();
        if (w0VarA != null) {
            UR_379F.UR_0A45(((u01.x0) w0VarA).getCppPointer(), path);
        }
    }
}
