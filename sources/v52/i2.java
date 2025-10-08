package v52;

import com.tencent.mm.autogen.mmdata.rpt.LiveNotifyReplaceStruct;
import java.util.List;
import pp2.j9;

/* loaded from: classes9.dex */
public final class i2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public static final i2 f378506d = new i2();

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        k2 k2Var = k2.f378536a;
        ((com.tencent.mm.sdk.platformtools.e4) ((oh5.n) k2.f378540e).getValue()).d();
        k2.f378537b = false;
        StringBuilder sb6 = new StringBuilder("[doReport] newTipsIdList.size = ");
        List list = k2.f378538c;
        sb6.append(list.size());
        sb6.append(" ,replaceableTipsIdList.size = ");
        List list2 = k2.f378539d;
        sb6.append(list2.size());
        sb6.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNotifyReplaceManager", sb6.toString(), null);
        if (list2.size() > 0) {
            j9 j9Var = (j9) bv4.n0.c(j9.class);
            List listQ0 = ph5.n0.Q0(list);
            List listQ02 = ph5.n0.Q0(list2);
            fk2.f3 f3Var = (fk2.f3) j9Var;
            f3Var.getClass();
            LiveNotifyReplaceStruct liveNotifyReplaceStruct = new LiveNotifyReplaceStruct();
            liveNotifyReplaceStruct.f55784d = listQ0.size();
            liveNotifyReplaceStruct.f55785e = listQ02.size();
            liveNotifyReplaceStruct.f55786f = liveNotifyReplaceStruct.b("NewTipsIDs", f3Var.de(listQ0, "|"), true);
            liveNotifyReplaceStruct.f55787g = liveNotifyReplaceStruct.b("DeleteTipsIDs", f3Var.de(listQ02, "|"), true);
            liveNotifyReplaceStruct.k();
            f3Var.Dg(liveNotifyReplaceStruct);
        }
        list.clear();
        list2.clear();
        return true;
    }
}
