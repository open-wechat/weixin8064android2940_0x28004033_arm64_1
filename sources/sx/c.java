package sx;

import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MoreTabUI;
import com.tencent.mm.ui.MoreTabUI$$a;
import g63.q;
import gf5.cv;
import gf5.o5;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import ox.c2;

/* loaded from: classes8.dex */
public final class c implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f359440a;

    public c(int i16) {
        this.f359440a = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        StringBuilder sb6 = new StringBuilder("processCgi errType:");
        sb6.append(i16);
        sb6.append(" errCode:");
        sb6.append(i17);
        sb6.append(" scene:");
        int i18 = this.f359440a;
        sb6.append(i18);
        m2.j("MicroMsg.EcsInitCgiHandler", sb6.toString(), null);
        if (i16 != 0 || i17 != 0 || oVar == null || (fVar = oVar.f66621b.f66604a) == null || !(fVar instanceof o5)) {
            m2.e("MicroMsg.EcsInitCgiHandler", "processCgi error", null);
            return;
        }
        try {
            LinkedList<cv> linkedList = ((o5) fVar).f242916d;
            if (linkedList != null) {
                for (cv cvVar : linkedList) {
                    a.f359436a.a(cvVar.f239068d, cvVar.f239070f);
                    f fVar2 = f.f359444a;
                    p pVar = (p) ((Map) ((oh5.n) f.f359447d).getValue()).get(Integer.valueOf(cvVar.f239068d));
                    if (pVar != null) {
                        pVar.b(cvVar);
                    }
                    CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) f.f359448e.get(Integer.valueOf(cvVar.f239068d));
                    if (copyOnWriteArraySet != null) {
                        Iterator it = copyOnWriteArraySet.iterator();
                        while (it.hasNext()) {
                            MoreTabUI$$a moreTabUI$$a = (MoreTabUI$$a) ((c2) it.next());
                            moreTabUI$$a.getClass();
                            int i19 = MoreTabUI.f185370s1;
                            moreTabUI$$a.f185387a.p0();
                        }
                    }
                }
            }
            String source = "EcsInit-" + i18;
            q qVar = (q) ((d50.j) n0.c(d50.j.class));
            qVar.getClass();
            kotlin.jvm.internal.o.g(source, "source");
            qVar.aa().n(source);
        } catch (Exception e16) {
            m2.e("MicroMsg.EcsInitCgiHandler", "processCgi exp:" + e16, null);
        }
    }
}
