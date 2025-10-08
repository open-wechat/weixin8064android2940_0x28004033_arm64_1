package pm2;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import fk2.k2;
import g32.e2;
import g32.j2;
import im2.e0;
import j42.j0;
import java.util.concurrent.CountDownLatch;
import wq4.es0;
import wq4.nc5;
import wq4.rp0;

/* loaded from: classes2.dex */
public final class k extends km2.e {

    /* renamed from: h */
    public final FinderItem f328849h;

    /* renamed from: i */
    public final byte[] f328850i;

    /* renamed from: m */
    public final String f328851m;

    /* renamed from: n */
    public lm2.g f328852n;

    /* renamed from: o */
    public final CountDownLatch f328853o;

    /* renamed from: p */
    public final boolean f328854p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(FinderItem finderObj, byte[] bArr) {
        super(String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f328849h = finderObj;
        this.f328850i = bArr;
        this.f328851m = "LogPost.FinderPostCgiStage";
        this.f328852n = new w(finderObj, 2);
        this.f328853o = new CountDownLatch(1);
        w00.e eVar = (w00.e) n0.c(w00.e.class);
        String str = finderObj.field_username;
        ((rj2.p) eVar).getClass();
        boolean z16 = false;
        if (((Number) ((o32.g) ((oh5.n) a20.M6).getValue()).p()).intValue() != 0) {
            q12.b bVarT = k12.a.T(k12.b.f285577e, str == null ? "" : str, false, 2, null);
            if (bVarT != null) {
                rp0 rp0Var = (rp0) bVarT.D0().getCustom(33);
                z16 = !(rp0Var != null ? rp0Var.getBoolean(0) : true);
            }
        }
        this.f328854p = z16;
    }

    public static final void k(k kVar, int i16, int i17, String str, long j16) {
        FinderFeedReportObject finderFeedReportObject;
        FinderFeedReportObject finderFeedReportObject2;
        FinderItem finderItem = kVar.f328849h;
        finderItem.trackPost("doPostSceneEnd");
        if (i16 == 0 && i17 == 0) {
            if (kVar.f328854p) {
                kVar.m(new m(finderItem));
            } else {
                FinderItem finderItemH = cl2.k.f24702a.h(j16);
                if (finderItemH != null && (finderFeedReportObject2 = finderItemH.field_reportObject) != null) {
                    finderFeedReportObject2.setPostTaskCost(finderFeedReportObject2.getPostTaskCost() + ((int) kVar.g()));
                }
                if (finderItemH != null && (finderFeedReportObject = finderItemH.field_reportObject) != null) {
                    j0.b(finderFeedReportObject, "postSuccess");
                }
                kVar.m(new o(finderItem));
            }
            km2.e.i(kVar, "andr_Cgi_Post_Suc", kVar.f328849h, 0, null, 12, null);
        } else {
            k2.f230402a.O(finderItem.getLocalId(), i16, i17);
            if (finderItem.isPostFailed()) {
                e0 e0Var = e0.f270956a;
                ah0.v.V(new im2.w(finderItem.getLocalId()));
            }
            kVar.m(new w(finderItem, 2));
            kVar.h("andr_Cgi_Post_Fail", finderItem, i17, str);
        }
        xp2.d.f425846a.h(i16, i17, str);
    }

    @Override // lm2.g
    public int a() {
        return 4;
    }

    @Override // lm2.m
    public void d(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void e(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void f(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
    }

    @Override // km2.e
    public lm2.g j() throws InterruptedException {
        String string;
        String string2;
        String string3;
        es0 client_draft_ext_info;
        es0 client_draft_ext_info2;
        StringBuilder sb6 = new StringBuilder("start localId:");
        FinderItem finderItem = this.f328849h;
        sb6.append(finderItem.getLocalId());
        String string4 = sb6.toString();
        String str = this.f328851m;
        m2.j(str, string4, null);
        dl2.s sVar = dl2.t.f214868a;
        if (!sVar.k(finderItem.getLocalId())) {
            return new w(finderItem, 1);
        }
        m2.j(str, "doPostScene " + finderItem.getLocalId(), null);
        boolean zIsLongVideo = finderItem.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 23L, 1L);
        if (zIsLongVideo) {
            if ((1253 == 1253 ? 1523L : 0L) > 0) {
                g0Var.B(1253 == 1253 ? 1523L : 0L, 23L, 1L);
            }
        }
        finderItem.trackPost("doPostScene");
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setPostStage(4);
        }
        sVar.l(finderItem);
        boolean zIsQAFeed = finderItem.isQAFeed();
        byte[] bArr = this.f328850i;
        if (zIsQAFeed) {
            int qAType = finderItem.getQAType();
            j2 j2Var = new j2(finderItem, bArr, qAType != 1 ? qAType != 2 ? 4 : 2 : 1);
            m2.j(str, "doPostSceneContinue finderObj_waitType: " + finderItem.getPostInfo().getInteger(13), null);
            if (((Number) a20.f118939a.i0().p()).intValue() == 3) {
                m(new w(finderItem, 2));
            } else {
                j2Var.j().K(new i(this));
            }
        } else {
            e2 e2Var = new e2(finderItem, bArr, this.f328854p);
            nc5 nc5Var = (nc5) finderItem.getPostInfo().getCustom(12);
            if (x8.K0(nc5Var != null ? nc5Var.getString(2) : null)) {
                l(e2Var);
            } else {
                FinderObjectDesc objectDesc = finderItem.getFeedObject().getObjectDesc();
                int integer = 0;
                if (((objectDesc == null || (client_draft_ext_info2 = objectDesc.getClient_draft_ext_info()) == null) ? 0 : client_draft_ext_info2.getInteger(0)) != 0) {
                    m2.j(str, "dealDumpCgi has done, continue post", null);
                    FinderObjectDesc objectDesc2 = finderItem.getFeedObject().getObjectDesc();
                    if (objectDesc2 != null && (client_draft_ext_info = objectDesc2.getClient_draft_ext_info()) != null) {
                        integer = client_draft_ext_info.getInteger(0);
                    }
                    e2Var.f235432w.set(23, Integer.valueOf(integer));
                    l(e2Var);
                } else {
                    nc5 nc5Var2 = (nc5) finderItem.getPostInfo().getCustom(12);
                    String field_username = finderItem.field_username;
                    kotlin.jvm.internal.o.f(field_username, "field_username");
                    new g32.e0(field_username, finderItem.getClientId(), (nc5Var2 == null || (string3 = nc5Var2.getString(2)) == null) ? "" : string3, (nc5Var2 == null || (string2 = nc5Var2.getString(0)) == null) ? "" : string2, (nc5Var2 == null || (string = nc5Var2.getString(1)) == null) ? "" : string).j().K(new h(finderItem, this, e2Var));
                }
            }
        }
        this.f328853o.await();
        return this.f328852n;
    }

    public final boolean l(e2 e2Var) {
        StringBuilder sb6 = new StringBuilder("doPostSceneContinue finderObj_waitType: ");
        FinderItem finderItem = this.f328849h;
        sb6.append(finderItem.getPostInfo().getInteger(13));
        sb6.append(", request_waitType:");
        sb6.append(e2Var.f235432w.getInteger(23));
        m2.j(this.f328851m, sb6.toString(), null);
        if (((Number) a20.f118939a.i0().p()).intValue() == 3) {
            m(new w(finderItem, 2));
            return false;
        }
        k2 k2Var = k2.f230402a;
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        k2.x(k2Var, finderItem, "PostConfirmCgi", null, null, 0, 0L, 60, null);
        km2.e.i(this, "andr_Cgi_Post_Begin", this.f328849h, 0, null, 12, null);
        e2Var.j().K(new j(this));
        return true;
    }

    public final void m(lm2.g gVar) {
        this.f328852n = gVar;
        this.f328853o.countDown();
    }
}
