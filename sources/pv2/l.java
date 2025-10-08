package pv2;

import com.tencent.mm.ipcinvoker.r;
import ki5.v;
import kotlin.Metadata;
import ue.s;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lpv2/l;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "Lcom/tencent/mm/plugin/game/luggage/model/H5CgiPreloadModel;", "<init>", "()V", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
public final class l implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        v vVar = e.f331116b[1];
        s sVar = e.f331118d;
        e eVar = e.f331115a;
        if (!((Boolean) sVar.b(eVar, vVar)).booleanValue()) {
            e.f331120f = new k(rVar);
        } else if (rVar != null) {
            rVar.a(eVar.a());
        }
    }
}
