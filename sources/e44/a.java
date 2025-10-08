package e44;

import bv4.n0;
import by1.g;
import com.tencent.mm.protocal.protobuf.FinderObject;
import iw1.f0;
import java.util.Map;
import mz.m;
import nz.r;
import oh5.l;
import ph5.c1;
import wq4.jp1;

/* loaded from: classes.dex */
public final class a implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderObject f218501a;

    public a(FinderObject finderObject) {
        this.f218501a = finderObject;
    }

    @Override // tq1.a
    public final Map b(String str) {
        l[] lVarArr = new l[5];
        String strYa = ((g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        l lVar = new l("behaviour_session_id", strYa);
        boolean z16 = false;
        lVarArr[0] = lVar;
        ((m) ((r) n0.c(r.class))).getClass();
        lVarArr[1] = new l("finder_context_id", fx1.b.c());
        ((m) ((r) n0.c(r.class))).getClass();
        lVarArr[2] = new l("finder_tab_context_id", fx1.b.d());
        jp1 liveInfo = this.f218501a.getLiveInfo();
        if (liveInfo != null && liveInfo.getInteger(2) == 1) {
            z16 = true;
        }
        lVarArr[3] = new l("live_enter_status", Integer.valueOf(z16 ? 1 : 2));
        lVarArr[4] = new l("share_username", "");
        return c1.j(lVarArr);
    }
}
