package vi2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ld0;
import nt0.kc;
import wq4.g30;
import wq4.p14;

/* loaded from: classes2.dex */
public final class v implements im2.u0 {
    @Override // im2.u0
    public void onPostErr(long j16, boolean z16) {
    }

    @Override // im2.u0
    public void onPostFakeOk(long j16) {
    }

    @Override // im2.u0
    public void onPostNotify(long j16, boolean z16) {
    }

    @Override // im2.u0
    public void onPostOk(long j16, long j17) {
        oh5.f0 f0Var;
        p14 p14Var;
        FinderItem finderItemH = cl2.k.f24702a.h(j17);
        if (finderItemH == null || (p14Var = (p14) finderItemH.getPostInfo().getCustom(18)) == null) {
            f0Var = null;
        } else {
            int integer = p14Var.getInteger(5);
            com.tencent.mm.sdk.platformtools.m2.e("FinderPostToCommentListener", "onPostOk: localId=" + j16 + ", svrID=" + ah0.v.t(j17) + " refFeedInfoType:" + p14Var.getInteger(4) + " needPostToComment:" + integer, null);
            if (integer == 0) {
                return;
            }
            dl2.l lVar = dl2.l.f214847a;
            long j18 = p14Var.getLong(0);
            String string = p14Var.getString(1);
            if (string == null) {
                string = "";
            }
            String userName = finderItemH.getUserName();
            String string2 = p14Var.getString(2);
            if (string2 == null) {
                string2 = "";
            }
            String string3 = p14Var.getString(2);
            ld0 ld0VarC = lVar.c(j18, string, userName, string2, null, "", string3 == null ? "" : string3, "", "", "", 1, kc.c(), false, null, null, 0, ph5.p0.f327427d, null, 0, null);
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            g30 g30Var = new g30();
            g30Var.set(1, Integer.valueOf(p14Var.getInteger(4)));
            g30Var.set(0, Long.valueOf(j17));
            new zo.i(ld0VarC, null, g30Var, null, 0).j().i(new ap.o(null, null));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderPostToCommentListener", "onPostOk: localId=" + j16 + ", svrID=" + ah0.v.t(j17), null);
        }
    }

    @Override // im2.u0
    public void onPostStart(long j16) {
    }
}
