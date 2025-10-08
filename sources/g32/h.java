package g32;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.events.FinderExposeInfoChangeEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import dl.eb;
import java.util.LinkedList;
import wq4.al2;
import wq4.kd;
import wq4.lt0;
import wq4.mt0;
import wq4.rq0;
import wq4.ud2;

/* loaded from: classes2.dex */
public final class h extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final long f235472t;

    /* renamed from: u, reason: collision with root package name */
    public final long f235473u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(long j16, long j17, String objectNonceId, int i16, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        lt0 lt0Var = new lt0();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = lt0Var;
        mt0 mt0Var = new mt0();
        mt0Var.set(0, new kd());
        lVar.f66575b = mt0Var;
        lVar.f66582i = 2000;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercomment";
        lVar.f66577d = 3906;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Finder.CgiDeleteFinderComment", "CgiReplyFinderComment init", null);
        this.f235472t = j16;
        this.f235473u = j17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Finder.CgiDeleteFinderComment", "[CgiDeleteFinderComment] commentId=" + j16 + ')', null);
        lt0 lt0Var2 = new lt0();
        lt0Var2.set(4, Long.valueOf(j16));
        lt0Var2.set(7, 1);
        lt0Var2.set(2, Long.valueOf(j17));
        lt0Var2.set(11, objectNonceId);
        lt0Var2.set(10, Integer.valueOf(i16));
        i4 i4Var = i4.f235504a;
        lt0Var2.set(12, i4Var.b(3906, al2Var));
        lt0Var2.set(13, ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(j17, al2Var != null ? al2Var.getInteger(5) : 0));
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66574a = lt0Var2;
        mt0 mt0Var2 = new mt0();
        mt0Var2.set(0, new kd());
        lVar2.f66575b = mt0Var2;
        lVar2.f66582i = 2000;
        i4Var.h((rq0) lt0Var2.getCustom(12), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0), Long.valueOf(j17))), al2Var);
        lVar2.f66576c = "/cgi-bin/micromsg-bin/findercomment";
        lVar2.f66577d = 3906;
        k(lVar2.a());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Finder.CgiDeleteFinderComment", "CgiReplyFinderComment init", null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        cl2.k kVar;
        FinderItem finderItemH;
        mt0 resp = (mt0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Finder.CgiDeleteFinderComment", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " resp=" + resp + " thread=" + Thread.currentThread() + " commentId=" + this.f235472t, null);
        if (i16 == 0 && i17 == 0 && (finderItemH = (kVar = cl2.k.f24702a).h(this.f235473u)) != null) {
            finderItemH.setCommentCount(finderItemH.getCommentCount() - 1);
            FinderExposeInfoChangeEvent finderExposeInfoChangeEvent = new FinderExposeInfoChangeEvent();
            long j16 = finderItemH.field_id;
            eb ebVar = finderExposeInfoChangeEvent.f51620g;
            ebVar.f212693a = j16;
            ebVar.f212695c = finderItemH.getCommentCount();
            LinkedList list = resp.getList(4);
            if (list != null && list.size() > 0) {
                finderItemH.getCommentList().clear();
                finderItemH.getCommentList().addAll(list);
                ud2 ud2Var = new ud2();
                ud2Var.set(0, finderItemH.getCommentList());
                ebVar.f212694b = ud2Var;
            }
            finderExposeInfoChangeEvent.e();
            j42.v.e(finderItemH.getCommentList(), finderItemH.getId(), this.f235472t, "");
            kVar.n(finderItemH, cl2.j.f24694f);
            FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
            feedUpdateEvent.f51600g.f213389a = finderItemH.field_id;
            feedUpdateEvent.e();
        }
    }
}
