package b35;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f11704d;

    /* renamed from: e */
    public final /* synthetic */ e f11705e;

    /* renamed from: f */
    public final /* synthetic */ String f11706f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ArrayList arrayList, e eVar, String str) {
        super(1);
        this.f11704d = arrayList;
        this.f11705e = eVar;
        this.f11706f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        if (((x25.q) state.a(x25.q.class)) != null) {
            StringBuilder sb6 = new StringBuilder("onSelectContactAfterAction chatroomLiveItemList: ");
            ArrayList arrayList = this.f11704d;
            sb6.append(arrayList.size());
            m2.j("MicroMsg.MoreDuplicateGroupUIC", sb6.toString(), null);
            boolean z16 = true;
            boolean z17 = !arrayList.isEmpty();
            e eVar = this.f11705e;
            if (z17) {
                WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) eVar.f11719d).getValue()).k();
                kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
                MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
                if (mvvmListA != null) {
                    mvvmListA.m(arrayList, false);
                }
            }
            String str = this.f11706f;
            if (str != null && !wk5.n0.K(str)) {
                z16 = false;
            }
            if (!z16) {
                fs2.t tVar = new fs2.t();
                tVar.f233111c = str;
                tVar.f233110b = 99;
                tVar.f233122n = (q3) ((oh5.n) eVar.f11720e).getValue();
                tVar.f233121m = new a(eVar);
                eVar.f11721f = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
            }
        }
        return oh5.f0.f319900a;
    }
}
