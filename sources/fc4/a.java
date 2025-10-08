package fc4;

import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import l65.j;
import l65.w;
import ph5.d0;
import ph5.n0;

/* loaded from: classes13.dex */
public abstract class a {
    public static final h1 a(w videoComposition) {
        o.g(videoComposition, "videoComposition");
        System.currentTimeMillis();
        ArrayList arrayList = videoComposition.f296265l;
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            i1 i1Var = new i1(jVar.f296186a, jVar.f296187b, 0);
            long j16 = jVar.f296189d;
            j jVar2 = i1Var.f165556l;
            jVar2.c(j16);
            i1Var.a(jVar.f296190e);
            i1Var.d(jVar.f296191f);
            i1Var.c(jVar.f296192g);
            i1Var.b(jVar.f296193h);
            jVar2.f296199n.set(jVar.f296199n);
            jVar2.f296200o.set(jVar.f296200o);
            System.currentTimeMillis();
            arrayList2.add(i1Var);
        }
        h1 h1Var = new h1(arrayList2);
        ArrayList arrayList3 = h1Var.f165526c;
        if (!arrayList3.isEmpty()) {
            System.currentTimeMillis();
            Iterator it5 = arrayList3.iterator();
            long j17 = 0;
            i1 i1Var2 = null;
            long j18 = 0;
            while (it5.hasNext()) {
                i1 i1Var3 = (i1) it5.next();
                j jVar3 = i1Var3.f165556l;
                long j19 = (long) ((jVar3.f296192g - jVar3.f296191f) / jVar3.f296193h);
                boolean zA = jVar3.f296202q.a();
                j jVar4 = i1Var3.f165556l;
                long jMin = Math.min(zA ? jVar4.f296202q.f296218c : 0L, Math.min(j17, j19));
                j jVar5 = i1Var2 != null ? i1Var2.f165556l : null;
                if (jVar5 != null) {
                    jVar5.f296204s = j18 - (jMin / 2);
                }
                jVar4.f296203r = j18 - (jMin / 2);
                jVar4.c(j18 - jMin);
                i1Var3.a(jVar4.f296189d + j19);
                j18 = jVar4.f296190e;
                j17 = j19;
                i1Var2 = i1Var3;
            }
            j jVar6 = ((i1) n0.g0(arrayList3)).f165556l;
            jVar6.f296204s = jVar6.f296190e;
            System.currentTimeMillis();
        }
        System.currentTimeMillis();
        System.currentTimeMillis();
        return h1Var;
    }
}
