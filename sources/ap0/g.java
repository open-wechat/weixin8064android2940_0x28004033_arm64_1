package ap0;

import com.tencent.maas.moviecomposing.segments.CaptionItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ph5.n0;
import zj0.r0;
import zj0.s0;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a */
    public final b f8441a;

    /* renamed from: b */
    public final s0 f8442b;

    /* renamed from: c */
    public final r0 f8443c;

    /* renamed from: d */
    public final oh5.g f8444d;

    /* renamed from: e */
    public final oh5.g f8445e;

    public g(b timbreManagerCallback, s0 speechManager, r0 materialManager) {
        kotlin.jvm.internal.o.g(timbreManagerCallback, "timbreManagerCallback");
        kotlin.jvm.internal.o.g(speechManager, "speechManager");
        kotlin.jvm.internal.o.g(materialManager, "materialManager");
        this.f8441a = timbreManagerCallback;
        this.f8442b = speechManager;
        this.f8443c = materialManager;
        this.f8444d = oh5.h.a(new f(this));
        this.f8445e = oh5.h.a(new d(this));
    }

    public final void a(List timbreRequestGroupList) {
        kotlin.jvm.internal.o.g(timbreRequestGroupList, "timbreRequestGroupList");
        ko0.t tVar = (ko0.t) n0.Y(timbreRequestGroupList, 0);
        op0.a aVar = tVar != null ? tVar.f291817g : null;
        m2.j("TimbreManager", "submitTimbreRequestGroup: materialPrefix " + aVar + ' ', null);
        if (aVar == null) {
            m2.e("TimbreManager", "submitTimbreRequestGroup:  impossible mistake materialPrefix == null", null);
            return;
        }
        int iOrdinal = aVar.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                return;
            }
            ho0.b bVar = (ho0.b) ((oh5.n) this.f8445e).getValue();
            bVar.getClass();
            Iterator it = timbreRequestGroupList.iterator();
            while (it.hasNext()) {
                ko0.t tVar2 = (ko0.t) it.next();
                String str = tVar2.f291814d;
                String str2 = tVar2.f291812b;
                r6 r6Var = new r6(go0.l.a("wav", bVar.b(str, str2)));
                if (r6Var.x() && r6Var.m()) {
                    m2.j("AudioFilterService", "submitSpeechRequest: cache cacheFile " + r6Var.o(), null);
                    bVar.f263494b.c(new do0.e(tVar2.f291811a, tVar2.f291812b, tVar2.f291813c, r6Var, null, 16, null));
                } else {
                    do0.d dVar = new do0.d(tVar2.f291811a, str2);
                    ConcurrentHashMap concurrentHashMap = bVar.f263495c;
                    if (concurrentHashMap.get(dVar) != null) {
                        return;
                    } else {
                        concurrentHashMap.put(dVar, kotlinx.coroutines.l.d(bVar.f263496d, null, null, new ho0.a(bVar, dVar, tVar2, null), 3, null));
                    }
                }
            }
            return;
        }
        ho0.s sVar = (ho0.s) ((oh5.n) this.f8444d).getValue();
        sVar.getClass();
        Iterator it5 = timbreRequestGroupList.iterator();
        while (it5.hasNext()) {
            ko0.t tVar3 = (ko0.t) it5.next();
            List list = tVar3.f291815e;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                String text = ((CaptionItem) obj).getText();
                kotlin.jvm.internal.o.f(text, "getText(...)");
                if (text.length() > 0) {
                    arrayList.add(obj);
                }
            }
            String strC = sVar.c(arrayList);
            String str3 = tVar3.f291812b;
            String strB = sVar.b(strC, str3, "");
            Map map = (Map) sVar.f263599j.get(strB);
            r6 r6Var2 = new r6(go0.l.b(), strB);
            if (!r6Var2.m()) {
                r6Var2.H();
            }
            r6[] r6VarArrE = r6Var2.E();
            r6 r6Var3 = r6VarArrE != null ? (r6) ph5.z.L(r6VarArrE) : null;
            if (r6Var3 == null || map == null) {
                do0.d dVar2 = new do0.d(tVar3.f291811a, str3);
                ConcurrentHashMap concurrentHashMap2 = sVar.f263597h;
                if (concurrentHashMap2.get(dVar2) != null) {
                    return;
                } else {
                    concurrentHashMap2.put(dVar2, kotlinx.coroutines.l.d(sVar.f263598i, null, null, new ho0.p(sVar, dVar2, arrayList, tVar3, null), 3, null));
                }
            } else {
                m2.j("AudioTimbreService", "submitSpeechRequest: cache cacheFile " + r6Var3.o(), null);
                sVar.f263591b.c(new do0.e(tVar3.f291811a, tVar3.f291812b, tVar3.f291813c, r6Var3, map));
            }
        }
    }
}
