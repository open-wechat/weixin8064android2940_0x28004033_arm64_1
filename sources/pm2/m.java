package pm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import g32.g2;
import java.util.concurrent.CountDownLatch;
import nt0.kc;

/* loaded from: classes2.dex */
public final class m extends km2.e {

    /* renamed from: h, reason: collision with root package name */
    public final FinderItem f328856h;

    /* renamed from: i, reason: collision with root package name */
    public lm2.g f328857i;

    /* renamed from: m, reason: collision with root package name */
    public final CountDownLatch f328858m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(FinderItem finderObj) {
        super(String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f328856h = finderObj;
        this.f328857i = new o(finderObj);
        this.f328858m = new CountDownLatch(1);
    }

    @Override // lm2.g
    public int a() {
        return 5;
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
        StringBuilder sb6 = new StringBuilder("start localId:");
        FinderItem finderItem = this.f328856h;
        sb6.append(finderItem.getLocalId());
        m2.j("LogPost.FinderPostConfirmStage", sb6.toString(), null);
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setPostStage(5);
            finderFeedReportObject.setConfirmCgiCount(finderFeedReportObject.getConfirmCgiCount() + 1);
        }
        finderItem.getPostInfo().set(17, Long.valueOf(kc.a()));
        dl2.t.f214868a.l(finderItem);
        finderItem.trackPost("doPostConfirmStart");
        int iIntValue = ((Number) a20.f118939a.i0().p()).intValue();
        CountDownLatch countDownLatch = this.f328858m;
        if (iIntValue == 6) {
            this.f328857i = new o(finderItem);
            countDownLatch.countDown();
            return this.f328857i;
        }
        km2.e.i(this, "andr_Cgi_Confirm_Begin", this.f328856h, 0, null, 12, null);
        new g2(finderItem).j().K(new l(this));
        countDownLatch.await();
        return this.f328857i;
    }
}
