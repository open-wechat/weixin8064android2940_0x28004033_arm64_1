package n23;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.u3;
import com.tencent.mm.sdk.platformtools.m2;
import q23.b1;

/* loaded from: classes8.dex */
public final /* synthetic */ class m extends kotlin.jvm.internal.m implements di5.l {
    public m(Object obj) {
        super(1, obj, t.class, "findClientMgr", "findClientMgr(Ljava/lang/String;)Lkotlin/Pair;", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        oh5.l lVar;
        String p06 = (String) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        t tVar = (t) this.receiver;
        synchronized (tVar) {
            o23.d dVar = (o23.d) tVar.f308372h.get(p06);
            if (dVar != null) {
                MBBuildConfig mBBuildConfig = ((b1) dVar).f332561i;
                if (mBBuildConfig == null) {
                    kotlin.jvm.internal.o.o("config");
                    throw null;
                }
                str = mBBuildConfig.f139130g;
            } else {
                str = null;
            }
            u3 u3Var = (u3) tVar.f308373i.get(str);
            m2.j("MagicBrushServerMgr", "findClientMgr for " + p06 + ", process is " + str, null);
            lVar = new oh5.l(str, u3Var);
        }
        return lVar;
    }
}
