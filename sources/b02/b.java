package b02;

import com.tencent.mm.plugin.fts.t;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.o0;
import ht4.u0;

/* loaded from: classes9.dex */
public class b implements o0 {

    /* renamed from: d */
    public final /* synthetic */ i f10537d;

    public b(i iVar) {
        this.f10537d = iVar;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        if (u0Var == null) {
            return;
        }
        int i16 = u0Var.f264843b;
        Object obj = u0Var.f264845d;
        if (obj == null) {
            return;
        }
        long jLongValue = ((Long) obj).longValue();
        if (jLongValue < 0) {
            return;
        }
        m2.j("MicroMsg.FTS.FTS5SearchFavoriteLogic", "EventData: %s", u0Var);
        i iVar = this.f10537d;
        if (i16 == 2 || i16 == 3) {
            ((t) iVar.f10557e).b(65576, new f(iVar, jLongValue, null));
        } else {
            if (i16 != 5) {
                return;
            }
            ((t) iVar.f10557e).b(65576, new d(iVar, jLongValue));
        }
    }
}
