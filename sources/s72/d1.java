package s72;

import java.util.LinkedList;
import nt0.kc;
import x52.nl;

/* loaded from: classes2.dex */
public final class d1 extends u42.c implements u42.h {

    /* renamed from: e */
    public final String f352880e;

    /* renamed from: f */
    public final int f352881f;

    /* renamed from: g */
    public final LinkedList f352882g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f352880e = "LiveConvertGuideStatusController";
        this.f352881f = 259200;
        this.f352882g = new LinkedList();
    }

    public final boolean M3(b1 type) {
        kotlin.jvm.internal.o.g(type, "type");
        int iE = kc.e();
        StringBuilder sb6 = new StringBuilder("[checkCanShow] type=");
        sb6.append(type);
        sb6.append(", currentTs=");
        sb6.append(iE);
        sb6.append(", lastShowGuideTs=");
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FEED_LAST_GUIDE_TS_INT_SYNC;
        sb6.append(r2VarD.r(y2Var, 0));
        sb6.append(", INTERVAL_LIMIT=");
        int i16 = this.f352881f;
        sb6.append(i16);
        String string = sb6.toString();
        String str = this.f352880e;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        if (iE - rg0.j1.u().d().r(y2Var, 0) < i16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[checkCanShow] interval limit", null);
            return false;
        }
        LinkedList linkedList = this.f352882g;
        b1 b1Var = (b1) ph5.n0.X(linkedList);
        com.tencent.mm.sdk.platformtools.m2.j(str, "[checkCanShow] type:" + type + ", canShowType=" + b1Var + ",showTypeList=" + linkedList, null);
        boolean z16 = type == b1Var;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[checkCanShow] result=" + type + ", save-lastShowGuideTs=" + iE, null);
            rg0.j1.u().d().x(y2Var, Integer.valueOf(iE));
        }
        return z16;
    }

    public final void N3(b1 type) {
        kotlin.jvm.internal.o.g(type, "type");
        LinkedList linkedList = this.f352882g;
        linkedList.add(type);
        if (linkedList.size() > 1) {
            ph5.g0.t(linkedList, new c1());
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f352880e, "[markShow] " + type + ", showTypeList=" + linkedList, null);
        nl nlVar = nl.f420402a;
    }
}
