package om2;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import fk2.k2;
import im2.e0;
import j42.j0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import nt0.kc;
import rg0.j1;
import wq4.f72;
import wq4.k72;
import wq4.nh2;

/* loaded from: classes2.dex */
public final class u extends km2.e implements u0 {

    /* renamed from: h */
    public final e30 f321004h;

    /* renamed from: i */
    public final String f321005i;

    /* renamed from: m */
    public final FinderItem f321006m;

    /* renamed from: n */
    public lm2.g f321007n;

    /* renamed from: o */
    public final CountDownLatch f321008o;

    /* renamed from: p */
    public final HashSet f321009p;

    /* renamed from: q */
    public boolean f321010q;

    /* renamed from: r */
    public final u0 f321011r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(e30 draftItem) {
        super("draft_" + draftItem.field_localId);
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        this.f321004h = draftItem;
        this.f321005i = "LogPost.MvDraftCgiStage";
        this.f321006m = draftItem.y0();
        this.f321007n = new c(draftItem, 2);
        this.f321008o = new CountDownLatch(1);
        this.f321009p = new HashSet();
        this.f321011r = new t(this);
    }

    @Override // lm2.g
    public int a() {
        return 4;
    }

    @Override // lm2.m
    public void d(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        j1.d().s(6649, this.f321011r);
    }

    @Override // lm2.m
    public void e(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        j1.d().s(6649, this.f321011r);
    }

    @Override // lm2.m
    public void f(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        j1.d().s(6649, this.f321011r);
    }

    @Override // km2.e
    public lm2.g j() throws InterruptedException {
        HashSet hashSet;
        Object next;
        StringBuilder sb6 = new StringBuilder("start localId:");
        FinderItem finderItem = this.f321006m;
        sb6.append(finderItem.getLocalId());
        String string = sb6.toString();
        String str = this.f321005i;
        m2.j(str, string, null);
        e30 e30Var = this.f321004h;
        if (!(((w6) n0.c(w6.class)).Wc().O0(e30Var.field_localId) != null)) {
            m2.j(str, "start but not exist: " + e30Var.field_localId, null);
            return new c(e30Var, 1);
        }
        m2.j(str, "doMvPostScene " + e30Var.field_localId, null);
        boolean zIsLongVideo = finderItem.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1718L, 23L, 1L);
        if (zIsLongVideo) {
            g0Var.B(1719L, 23L, 1L);
        }
        finderItem.trackPost("doMvPostScene");
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setPostStage(7);
        }
        String string2 = finderItem.getPostInfo().getString(0);
        if (string2 == null || string2.length() == 0) {
            finderItem.getPostInfo().set(0, "FinderLocal_" + System.nanoTime());
        }
        dl2.n.f214857a.b(e30Var);
        FinderObjectDesc objectDesc = finderItem.getFeedObject().getObjectDesc();
        f72 mvInfo = objectDesc != null ? objectDesc.getMvInfo() : null;
        if (mvInfo == null) {
            return new c(e30Var, 2);
        }
        j1.d().a(6649, this.f321011r);
        LinkedList linkedList = new LinkedList();
        if (mvInfo.getInteger(6) == 1) {
            LinkedList list = mvInfo.getList(5);
            kotlin.jvm.internal.o.f(list, "getOrdered_track_list_flex_clip(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((k72) obj).getLong(2) == 0) {
                    arrayList.add(obj);
                }
            }
            linkedList.addAll(arrayList);
        } else {
            LinkedList list2 = mvInfo.getList(0);
            kotlin.jvm.internal.o.f(list2, "getOrderedTrackList(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (((k72) obj2).getLong(2) == 0) {
                    arrayList2.add(obj2);
                }
            }
            linkedList.addAll(arrayList2);
        }
        Iterator it = linkedList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            hashSet = this.f321009p;
            if (!zHasNext) {
                break;
            }
            k72 k72Var = (k72) it.next();
            Iterator<T> it5 = finderItem.getClipListExt().iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                if (kotlin.jvm.internal.o.b(((FinderItem) next).getObjectNonceId(), k72Var.getString(3))) {
                    break;
                }
            }
            FinderItem finderItem2 = (FinderItem) next;
            if (finderItem2 != null) {
                hashSet.add(new sm2.p(finderItem2, k72Var, null, 4, null));
            }
        }
        if (!hashSet.isEmpty()) {
            m2.j(str, "start clip cgi, size:" + hashSet.size(), null);
            Iterator it6 = hashSet.iterator();
            while (it6.hasNext()) {
                j1.d().g((sm2.p) it6.next());
            }
        } else {
            k();
        }
        this.f321008o.await();
        return this.f321007n;
    }

    public final void k() {
        e30 e30Var = this.f321004h;
        boolean z16 = ((w6) n0.c(w6.class)).Wc().O0(e30Var.field_localId) != null;
        CountDownLatch countDownLatch = this.f321008o;
        if (!z16) {
            m2.j(this.f321005i, "post before doScene cancel because feed is deleted " + e30Var.field_localId, null);
            this.f321007n = new c(e30Var, 2);
            countDownLatch.countDown();
            return;
        }
        FinderItem finderItem = this.f321006m;
        boolean zIsLongVideo = finderItem.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1718L, 23L, 1L);
        if (zIsLongVideo) {
            g0Var.B(1719L, 23L, 1L);
        }
        finderItem.trackPost("doMvPostScene");
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setPostStage(4);
        }
        dl2.n.f214857a.b(e30Var);
        e30 e30Var2 = this.f321004h;
        String string = finderItem.getPostInfo().getString(0);
        if (string == null) {
            string = "";
        }
        sm2.o oVar = new sm2.o(e30Var2, string, null, null, 12, null);
        if (((Number) a20.f118939a.i0().p()).intValue() == 3) {
            this.f321007n = new c(e30Var, 2);
            countDownLatch.countDown();
        } else {
            j1.n().f345592b.a(6649, this);
            j1.d().h(oVar, 0);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof sm2.o) {
            j1.n().f345592b.s(6649, this);
            sm2.o oVar = (sm2.o) n1Var;
            String str2 = oVar.f357485h;
            Object[] objArr = {Integer.valueOf(i16), Integer.valueOf(i17), str, str2};
            String str3 = this.f321005i;
            m2.j(str3, "errType %d, errCode %d, errMsg %s, clientId %s", objArr);
            FinderItem finderItem = this.f321006m;
            if (!str2.equals(finderItem.getPostInfo().getString(0))) {
                m2.s(str3, "not my feed!", null);
                return;
            }
            finderItem.trackDraftPost("doPostSceneEnd");
            com.tencent.mm.protobuf.f fVar = oVar.f357486i.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPostDraftResponse");
            FinderObject finderObject = (FinderObject) ((nh2) fVar).getCustom(1);
            StringBuilder sb6 = new StringBuilder("svrFinderObj id:");
            sb6.append(finderObject != null ? Long.valueOf(finderObject.getId()) : null);
            sb6.append(", localId:");
            e30 e30Var = this.f321004h;
            sb6.append(e30Var.field_localId);
            m2.j(str3, sb6.toString(), null);
            dl2.n nVar = dl2.n.f214857a;
            CountDownLatch countDownLatch = this.f321008o;
            if (i16 != 0 || i17 != 0 || finderObject == null) {
                fk2.b0 b0Var = fk2.b0.f230216a;
                b0Var.f(finderItem.isLongVideo());
                if (((w6) n0.c(w6.class)).Wc().O0(e30Var.field_localId) != null) {
                    if (i16 == 4) {
                        e30Var.field_localFlag = (e30Var.field_localFlag | 2) & (-2);
                        nVar.b(e30Var);
                        b0Var.e(finderItem.isLongVideo());
                    }
                    if ((e30Var.field_localFlag & 2) != 0) {
                        k2.f230402a.O(e30Var.field_localId, i16, i17);
                        fk2.y.f230689a.a(e30Var);
                        e0 e0Var = e0.f270956a;
                        ah0.v.V(new im2.t(e30Var.field_localId, false));
                    }
                } else {
                    m2.j(str3, "deleted when scene end.", null);
                }
                this.f321007n = new c(e30Var, 2);
                countDownLatch.countDown();
                return;
            }
            FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
            if (finderFeedReportObject != null) {
                finderFeedReportObject.setPostTaskCost(finderFeedReportObject.getPostTaskCost() + ((int) g()));
            }
            FinderFeedReportObject finderFeedReportObject2 = finderItem.field_reportObject;
            if (finderFeedReportObject2 != null) {
                j0.b(finderFeedReportObject2, "postSuccess");
            }
            fk2.y.f230689a.a(e30Var);
            nVar.c(e30Var, finderObject);
            e0 e0Var2 = e0.f270956a;
            ah0.v.V(new im2.u(e30Var.field_localId, finderObject.getId(), true));
            if (finderItem.getPostInfo().getLong(6) > 0) {
                long jA = kc.a() - finderItem.getPostInfo().getLong(6);
                boolean zIsLongVideo = finderItem.isLongVideo();
                fk2.c0 c0Var = fk2.c0.f230224a;
                c0Var.d(1718L, 11L, 1L, zIsLongVideo);
                c0Var.d(1718L, 12L, jA, zIsLongVideo);
            }
            this.f321007n = new b(e30Var);
            countDownLatch.countDown();
        }
    }
}
