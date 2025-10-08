package vi2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import dz0.w6;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import pp2.f5;
import pp2.z8;
import wq4.jq2;
import wq4.kr2;
import wq4.l70;
import wq4.lk2;
import wq4.lq2;
import wq4.mq2;
import wq4.p50;
import wq4.pn;
import wq4.po3;
import wq4.to3;
import wq4.vc5;
import wq4.wo3;
import wq4.xc5;
import wq4.zc5;

/* loaded from: classes9.dex */
public final class t implements im2.u0 {

    /* renamed from: d */
    public static final t f382381d = new t();

    /* renamed from: e */
    public static final Map f382382e = new LinkedHashMap();

    @Override // im2.u0
    public void onPostErr(long j16, boolean z16) {
        LinkedList linkedList;
        p50 p50Var;
        po3 po3Var;
        p50 p50Var2;
        po3 po3Var2;
        p50 p50Var3;
        oh5.g gVar = c70.f119444a;
        if (((Boolean) ((o32.g) ((oh5.n) c70.N).getValue()).p()).booleanValue()) {
            dl2.s sVar = dl2.t.f214868a;
            FinderItem finderItemF = sVar.f(j16);
            if (finderItemF != null) {
                if (finderItemF.getPostInfo().getBoolean(26)) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindManager", "[onPostFailed] has show red dot, localId:" + j16, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindManager", "[onPostFailed] localId:" + j16, null);
                    bv4.m mVarC = bv4.n0.c(f5.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    z8 z8VarKe = ((w6) ((f5) mVarC)).ke();
                    z8VarKe.Q("FinderEntrance");
                    z8VarKe.Q("FinderMentionEntrance");
                    bv4.m mVarC2 = bv4.n0.c(f5.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    z8 z8VarKe2 = ((w6) ((f5) mVarC2)).ke();
                    lk2 lk2Var = new lk2();
                    lk2Var.f404134d = 10031000;
                    lk2Var.f404153z = 1;
                    lk2Var.f404135e = 1051;
                    lk2Var.f404144q = k12.b.f285577e.m0();
                    lk2Var.f404139i = 86400;
                    long jNanoTime = System.nanoTime();
                    lk2Var.f404138h = "tipsid_local_post_fail_" + jNanoTime;
                    lk2Var.f404151x = "tipsuuid_local_post_fail_" + jNanoTime;
                    LinkedList linkedList2 = lk2Var.f404137g;
                    if (linkedList2 == null) {
                        linkedList2 = new LinkedList();
                    }
                    lk2Var.f404137g = linkedList2;
                    kr2 kr2Var = new kr2();
                    lk2Var.f404137g.add(kr2Var);
                    kr2Var.f403384s = 1;
                    kr2Var.f403377i = "FinderEntrance";
                    kr2Var.f403376h = 1;
                    kr2Var.f403372d = 999;
                    kr2Var.f403385t = ((Number) ((o32.g) ((oh5.n) c70.O).getValue()).p()).intValue();
                    kr2Var.f403386u = 2;
                    l70 l70Var = new l70();
                    kr2Var.B = l70Var;
                    kr2Var.f403379n = 1;
                    FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo = new FinderTipsShowEntranceExtInfo();
                    finderTipsShowEntranceExtInfo.set(11, Long.valueOf(j16));
                    kr2Var.f403380o = j42.b.a(finderTipsShowEntranceExtInfo);
                    lq2 lq2Var = new lq2();
                    l70Var.f403811d = lq2Var;
                    LinkedList linkedList3 = lq2Var.f404318d;
                    if (linkedList3 == null) {
                        linkedList3 = new LinkedList();
                    }
                    lq2Var.f404318d = linkedList3;
                    zc5 zc5Var = new zc5();
                    zc5Var.f415925d = 3;
                    xc5 xc5Var = new xc5();
                    zc5Var.f415926e = xc5Var;
                    xc5Var.f414207d = new p50();
                    xc5 xc5Var2 = zc5Var.f415926e;
                    p50 p50Var4 = xc5Var2 != null ? xc5Var2.f414207d : null;
                    if (p50Var4 != null) {
                        p50Var4.f407095e = new po3();
                    }
                    xc5 xc5Var3 = zc5Var.f415926e;
                    po3 po3Var3 = (xc5Var3 == null || (p50Var3 = xc5Var3.f414207d) == null) ? null : p50Var3.f407095e;
                    if (po3Var3 != null) {
                        po3Var3.f407544e = new wo3();
                    }
                    xc5 xc5Var4 = zc5Var.f415926e;
                    wo3 wo3Var = (xc5Var4 == null || (p50Var2 = xc5Var4.f414207d) == null || (po3Var2 = p50Var2.f407095e) == null) ? null : po3Var2.f407544e;
                    if (wo3Var != null) {
                        wo3Var.f413578d = "http://dldir1v6.qq.com/weixin/checkresupdate/exclamation_mark_circle_0ce603e151ef47e492018465f5733fec.png";
                    }
                    wo3 wo3Var2 = (xc5Var4 == null || (p50Var = xc5Var4.f414207d) == null || (po3Var = p50Var.f407095e) == null) ? null : po3Var.f407544e;
                    if (wo3Var2 != null) {
                        wo3Var2.f413579e = "http://dldir1v6.qq.com/weixin/checkresupdate/exclamation_mark_circle_0ce603e151ef47e492018465f5733fec.png";
                    }
                    vc5 vc5Var = new vc5();
                    zc5Var.f415927f = vc5Var;
                    vc5Var.f412408e = new pn();
                    vc5 vc5Var2 = zc5Var.f415927f;
                    pn pnVar = vc5Var2 != null ? vc5Var2.f412408e : null;
                    if (pnVar != null) {
                        to3 to3Var = new to3();
                        to3Var.f410897d = 24;
                        to3Var.f410898e = 24;
                        pnVar.f407523m = to3Var;
                    }
                    lq2 lq2Var2 = l70Var.f403811d;
                    if (lq2Var2 != null && (linkedList = lq2Var2.f404318d) != null) {
                        linkedList.add(zc5Var);
                    }
                    jq2 jq2Var = new jq2();
                    LinkedList list = jq2Var.getList(0);
                    if (list == null) {
                        list = new LinkedList();
                    }
                    jq2Var.set(0, list);
                    mq2 mq2Var = new mq2();
                    mq2Var.set(0, lk2Var);
                    jq2Var.getList(0).add(mq2Var);
                    ((com.tencent.mm.plugin.finder.extension.reddot.f2) z8VarKe2).Z0(jq2Var, "FinderPostRemindManager");
                    finderItemF.getPostInfo().set(26, Boolean.TRUE);
                    sVar.l(finderItemF);
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindManager", "[onPostFailed] disable show red dot, localId:" + j16, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindManager", "[onPostEnd] localId:" + j16, null);
    }
}
