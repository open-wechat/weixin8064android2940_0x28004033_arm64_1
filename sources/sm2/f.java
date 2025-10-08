package sm2;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.s;
import dl2.t;
import g32.e2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import rg0.j1;
import wq4.f72;
import wq4.k72;

/* loaded from: classes2.dex */
public final class f extends km2.e {

    /* renamed from: h */
    public final FinderItem f357455h;

    /* renamed from: i */
    public final String f357456i;

    /* renamed from: m */
    public lm2.g f357457m;

    /* renamed from: n */
    public final CountDownLatch f357458n;

    /* renamed from: o */
    public final HashSet f357459o;

    /* renamed from: p */
    public boolean f357460p;

    /* renamed from: q */
    public final u0 f357461q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(FinderItem finderObj) {
        super(String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f357455h = finderObj;
        this.f357456i = "LogPost.MvPostCgiStage";
        this.f357457m = new n(finderObj, 2);
        this.f357458n = new CountDownLatch(1);
        this.f357459o = new HashSet();
        this.f357461q = new e(this);
    }

    @Override // lm2.g
    public int a() {
        return 4;
    }

    @Override // lm2.m
    public void d(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        j1.d().s(6649, this.f357461q);
    }

    @Override // lm2.m
    public void e(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        j1.d().s(6649, this.f357461q);
    }

    @Override // lm2.m
    public void f(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        j1.d().s(6649, this.f357461q);
    }

    @Override // km2.e
    public lm2.g j() throws InterruptedException {
        HashSet hashSet;
        Object next;
        StringBuilder sb6 = new StringBuilder("start localId:");
        FinderItem finderItem = this.f357455h;
        sb6.append(finderItem.getLocalId());
        String string = sb6.toString();
        String str = this.f357456i;
        m2.j(str, string, null);
        s sVar = t.f214868a;
        if (!sVar.k(finderItem.getLocalId())) {
            return new n(finderItem, 1);
        }
        m2.j(str, "doMvPostScene " + finderItem.getLocalId(), null);
        boolean zIsLongVideo = finderItem.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 23L, 1L);
        if (zIsLongVideo) {
            g0Var.B(1523L, 23L, 1L);
        }
        finderItem.trackPost("doMvPostScene");
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setPostStage(7);
        }
        sVar.n(finderItem);
        FinderObjectDesc objectDesc = finderItem.getFeedObject().getObjectDesc();
        f72 mvInfo = objectDesc != null ? objectDesc.getMvInfo() : null;
        if (mvInfo == null) {
            return new n(finderItem, 2);
        }
        j1.d().a(6649, this.f357461q);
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
            hashSet = this.f357459o;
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
                hashSet.add(new p(finderItem2, k72Var, null, 4, null));
            }
        }
        if (!hashSet.isEmpty()) {
            Iterator it6 = hashSet.iterator();
            while (it6.hasNext()) {
                j1.d().g((p) it6.next());
            }
        } else {
            k();
        }
        this.f357458n.await();
        return this.f357457m;
    }

    public final void k() {
        s sVar = t.f214868a;
        FinderItem finderItem = this.f357455h;
        boolean zK = sVar.k(finderItem.getLocalId());
        CountDownLatch countDownLatch = this.f357458n;
        if (!zK) {
            m2.j(this.f357456i, "post before doScene cancel because feed is deleted", null);
            this.f357457m = new n(finderItem, 2);
            countDownLatch.countDown();
            return;
        }
        boolean zIsLongVideo = finderItem.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 23L, 1L);
        if (zIsLongVideo) {
            g0Var.B(1523L, 23L, 1L);
        }
        finderItem.trackPost("doMvPostScene");
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setPostStage(4);
        }
        sVar.n(finderItem);
        if (((Number) a20.f118939a.i0().p()).intValue() != 3) {
            new e2(this.f357455h, null, false, 6, null).j().K(new d(this));
        } else {
            this.f357457m = new n(finderItem, 2);
            countDownLatch.countDown();
        }
    }
}
