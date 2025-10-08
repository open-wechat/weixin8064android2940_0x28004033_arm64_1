package if2;

import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.t;
import g32.i4;
import kotlin.jvm.internal.o;
import nt0.kc;
import qp2.j;
import wq4.e82;
import wq4.f82;
import wq4.hs6;
import wq4.kd;
import wq4.nh5;
import wq4.oh5;
import wq4.rq0;
import xc3.r;

/* loaded from: classes2.dex */
public final class h extends j {

    /* renamed from: t, reason: collision with root package name */
    public final int f269763t;

    /* renamed from: u, reason: collision with root package name */
    public final FinderItem f269764u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i16, String myUsername, String authorFinderUsername, FinderItem finderItem, String clientId) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        o.g(myUsername, "myUsername");
        o.g(authorFinderUsername, "authorFinderUsername");
        o.g(finderItem, "finderItem");
        o.g(clientId, "clientId");
        this.f269763t = i16;
        this.f269764u = finderItem;
        new e82();
        FinderObject feedObject = finderItem.getFeedObject();
        e82 e82Var = new e82();
        hs6 hs6Var = new hs6();
        nh5 nh5Var = new nh5();
        r rVar = r.INSTANCE;
        nh5Var.d(rVar.Ug("ce_feed_publish"));
        hs6Var.f401006e = nh5Var;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(rVar.l());
        hs6Var.f401007f = nh5Var2;
        i4 i4Var = i4.f235504a;
        rq0 rq0VarB = i4Var.b(7945, this.f338750n);
        e82Var.f398009d = rq0VarB;
        rq0VarB.set(2, new com.tencent.mm.protobuf.g(hs6Var.toByteArray()));
        e82Var.f398019q = clientId;
        e82Var.f398010e = finderItem.getFeedObject().getObjectDesc();
        e82Var.f398011f = myUsername;
        e82Var.f398013h = feedObject.getId();
        e82Var.f398012g = authorFinderUsername;
        e82Var.f398009d = i4Var.a(7945);
        e82Var.f398018p = i16;
        e82Var.f398020r = System.currentTimeMillis();
        l lVar = new l();
        lVar.f66574a = e82Var;
        f82 f82Var = new f82();
        f82Var.setBaseResponse(new kd());
        kd baseResponse = f82Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = f82Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findermemberqaoprqa";
        lVar.f66577d = 7945;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        f82 resp = (f82) fVar;
        o.g(resp, "resp");
        if (i16 == 0 && i17 == 0) {
            FinderItem finderItem = this.f269764u;
            int i18 = this.f269763t;
            if (i18 == 101 || i18 == 102 || i18 == 104) {
                t.f214868a.b(finderItem.getId());
                long id6 = finderItem.getId();
                if (id6 != 0) {
                    FeedDeleteEvent feedDeleteEvent = new FeedDeleteEvent();
                    feedDeleteEvent.f51594g.f212690a = id6;
                    feedDeleteEvent.e();
                }
            } else if (i18 == 5) {
                finderItem.getFeedObject().setStickyTime(kc.e());
            } else if (i18 == 105) {
                finderItem.getFeedObject().setStickyTime(0);
            }
        }
        m2.j("Cgi.FinderMemberQAOprQACgi", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
