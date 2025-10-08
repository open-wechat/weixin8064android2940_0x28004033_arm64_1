package n23;

import com.tencent.mm.plugin.magicbrush.p4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Set;
import oh5.f0;

/* loaded from: classes8.dex */
public final /* synthetic */ class g extends kotlin.jvm.internal.m implements di5.l {
    public g(Object obj) {
        super(1, obj, k.class, "removeBiz", "removeBiz(Ljava/lang/String;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String p06 = (String) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        k kVar = (k) this.receiver;
        kVar.getClass();
        m2.j("MagicBrushClientMgr", "removeBiz " + p06 + ", bizCount = " + kVar.f308346e.size(), null);
        kVar.f308346e.remove(p06);
        p4 p4Var = p4.f139357a;
        Set set = p4.f139363g;
        synchronized (set) {
            set.remove(p06);
            p4.f139362f = p4Var.a(set);
        }
        zs4.b.g(new i(kVar));
        return f0.f319900a;
    }
}
