package bb3;

import com.tencent.mm.plugin.mv.ui.uic.f8;
import com.tencent.mm.plugin.mv.ui.uic.h6;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class g implements f8 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h6 f14022d;

    public g(h6 h6Var) {
        this.f14022d = h6Var;
    }

    @Override // com.tencent.mm.plugin.mv.ui.uic.f8
    public void select(int i16) {
        ArrayList arrayList;
        ArrayList arrayList2;
        d74.c cVar = this.f14022d.f142371n;
        if (cVar != null) {
            u64.r rVar = ((MultiMediaEffectVideoLayout) cVar).f164571f;
            String str = rVar.f370352g;
            StringBuilder sb6 = new StringBuilder("seekToIndex:");
            sb6.append(i16);
            sb6.append(", renderPts:");
            sb6.append(rVar.f370362q);
            sb6.append(", playingPlayers.size:");
            sb6.append(rVar.f370356k.size());
            sb6.append(", status:");
            sb6.append(rVar.f370361p);
            sb6.append(", trackList.size:");
            u64.t tVar = rVar.f370359n;
            sb6.append((tVar == null || (arrayList2 = tVar.f370380a) == null) ? null : Integer.valueOf(arrayList2.size()));
            m2.j(str, sb6.toString(), null);
            u64.t tVar2 = rVar.f370359n;
            if (tVar2 == null || (arrayList = tVar2.f370380a) == null || i16 > arrayList.size()) {
                return;
            }
            Object obj = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            u64.s sVar = (u64.s) obj;
            long j16 = sVar.f370375d;
            m2.j(rVar.f370352g, "found seek target track:" + sVar + ", trackSeekTime:" + j16 + ", trackStartTimeMs:" + sVar.f370375d, null);
            rVar.f370369x = sVar.f370373b;
            rVar.g(sVar, j16);
        }
    }
}
