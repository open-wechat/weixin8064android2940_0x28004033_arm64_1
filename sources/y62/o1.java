package y62;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import wq4.jp1;
import wq4.ng1;

/* loaded from: classes.dex */
public final class o1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ t1 f431384d;

    public o1(t1 t1Var) {
        this.f431384d = t1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Resources.NotFoundException {
        oh5.f0 f0Var;
        String username;
        jp1 liveInfo;
        ng1 ng1Var = (ng1) obj;
        if (ng1Var != null) {
            int integer = ng1Var.getInteger(0);
            t1 t1Var = this.f431384d;
            if (t1Var.f431746r.contains(Integer.valueOf(integer))) {
                com.tencent.mm.sdk.platformtools.m2.s("FinderCreateLiveGuideController", "observe: has shown this guide, msgType=" + integer, null);
                return;
            }
            t1Var.f431746r.add(Integer.valueOf(integer));
            com.tencent.mm.sdk.platformtools.m2.j("FinderCreateLiveGuideController", "showBubble: show msgType=" + ng1Var.getInteger(0) + ", guideTitle=" + ng1Var.getString(3) + ", guideBtnText=" + ng1Var.getString(4), null);
            MMActivity mMActivityA3 = t1Var.A3();
            if (mMActivityA3 != null) {
                kd2.g0 g0Var = new kd2.g0(mMActivityA3, t1Var.f431744p, 0L, 4, null);
                t1Var.W3(t1Var);
                t1Var.f431748t = ng1Var.getInteger(5);
                FinderObject finderObject = ((zd2.v0) t1Var.business(zd2.v0.class)).f444180m;
                t1Var.f431749u = (finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0);
                FinderObject finderObject2 = ((zd2.v0) t1Var.business(zd2.v0.class)).f444180m;
                if (finderObject2 == null || (username = finderObject2.getUsername()) == null) {
                    username = "";
                }
                t1Var.f431750v = username;
                t1Var.b4(1);
                t1Var.a4(1, t1Var.f431744p, Long.valueOf(g0Var.f288470c));
                t1Var.U3(new p1(t1Var));
                String string = ng1Var.getString(3);
                if (string == null || string.length() == 0) {
                    string = t1Var.B3().getResources().getString(R.string.nn0);
                }
                String str = string;
                String string2 = ng1Var.getString(4);
                t1Var.X3(new u7(str, null, string2 == null || string2.length() == 0 ? t1Var.B3().getResources().getString(R.string.nmz) : string2, null, 0, 0, 48, null));
                t1Var.T3(new r1(t1Var, g0Var, ng1Var));
                long integer2 = ng1Var.getInteger(1);
                kotlinx.coroutines.q2 q2Var = t1Var.f431747s;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                if (integer2 > 0) {
                    t1Var.f431747s = ld2.u.p(t1Var, null, null, new s1(integer2, t1Var, null), 3, null);
                }
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderCreateLiveGuideController", "observe: post null", null);
        }
    }
}
