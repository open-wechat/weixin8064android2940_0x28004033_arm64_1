package bv;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import wq4.oh5;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Map f18188d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.modelbase.p0 f18189e;

    public i(j jVar, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        this.f18188d = map;
        this.f18189e = p0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        oh5 oh5Var;
        Map map;
        xi1.o oVar = xi1.o.f424010a;
        com.tencent.mm.modelbase.p0 p0Var = this.f18189e;
        if ((p0Var != null ? p0Var.f66635a : null) == null || (oh5Var = p0Var.f66635a.f395287h) == null || (map = this.f18188d) == null) {
            m2.s("MicroMsg.BizPayAlbumLogic", "onBizPayAlbumNotify data invalid", null);
        } else {
            oVar.b(map, yy0.j1.g(oh5Var));
        }
    }
}
