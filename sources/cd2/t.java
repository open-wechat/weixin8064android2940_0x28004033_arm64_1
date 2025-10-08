package cd2;

import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import s00.x0;
import wq4.s12;
import wq4.wz0;

/* loaded from: classes9.dex */
public final class t implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e64.e0 f23020a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f23021b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f23022c;

    public t(e64.e0 e0Var, v vVar, u uVar) {
        this.f23020a = e0Var;
        this.f23021b = vVar;
        this.f23022c = uVar;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        FinderObject finderObject;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("finish get info:");
        e64.e0 e0Var = this.f23020a;
        sb6.append(e0Var.f219073g);
        sb6.append(" result:");
        sb6.append(fVar.f66521b);
        m2.j("MicroMsg.Finder3rdLiveStatusService", sb6.toString(), null);
        if (fVar.b() && (finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2)) != null) {
            ((v4) ((x0) bv4.n0.c(x0.class))).getClass();
            s12 finderLive = FinderItem.Companion.a(finderObject, 0).getFinderLive();
            v vVar = this.f23021b;
            Map map = vVar.f23029e;
            kotlin.jvm.internal.o.f(map, "access$getLiveShareCache$p(...)");
            map.put(e0Var.f219073g, finderLive);
            u uVar = this.f23022c;
            uVar.f23025e = finderLive;
            Iterator it = vVar.f23030f.iterator();
            kotlin.jvm.internal.o.f(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                oh5.l lVar = (oh5.l) next;
                if (kotlin.jvm.internal.o.b(lVar.f319907d, e0Var.f219073g)) {
                    r rVar = (r) ((WeakReference) lVar.f319908e).get();
                    if (rVar != null) {
                        rVar.o(finderLive);
                    }
                    it.remove();
                }
            }
            uVar.r();
        }
        return oh5.f0.f319900a;
    }
}
