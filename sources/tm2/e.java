package tm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl2.s;
import dl2.t;
import g32.e0;
import g32.e2;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.o;
import pm2.w;
import wq4.es0;
import wq4.nc5;

/* loaded from: classes2.dex */
public final class e extends km2.e {

    /* renamed from: h */
    public final FinderItem f365863h;

    /* renamed from: i */
    public final byte[] f365864i;

    /* renamed from: m */
    public final String f365865m;

    /* renamed from: n */
    public lm2.g f365866n;

    /* renamed from: o */
    public final CountDownLatch f365867o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(FinderItem finderObj, byte[] bArr) {
        super(String.valueOf(finderObj.getLocalId()));
        o.g(finderObj, "finderObj");
        this.f365863h = finderObj;
        this.f365864i = bArr;
        this.f365865m = "LogPost.FinderPostCgiStage";
        this.f365866n = new w(finderObj, 2);
        this.f365867o = new CountDownLatch(1);
    }

    @Override // lm2.g
    public int a() {
        return 4;
    }

    @Override // lm2.m
    public void d(lm2.g nextStage) {
        o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void e(lm2.g nextStage) {
        o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void f(lm2.g nextStage) {
        o.g(nextStage, "nextStage");
    }

    @Override // km2.e
    public lm2.g j() throws InterruptedException {
        String string;
        String string2;
        String string3;
        es0 client_draft_ext_info;
        es0 client_draft_ext_info2;
        StringBuilder sb6 = new StringBuilder("start localId:");
        FinderItem finderItem = this.f365863h;
        sb6.append(finderItem.getLocalId());
        String string4 = sb6.toString();
        String str = this.f365865m;
        m2.j(str, string4, null);
        s sVar = t.f214868a;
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
        e2 e2Var = new e2(this.f365863h, this.f365864i, false, 4, null);
        nc5 nc5Var = (nc5) finderItem.getPostInfo().getCustom(12);
        if (x8.K0(nc5Var != null ? nc5Var.getString(2) : null)) {
            k(e2Var);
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
                k(e2Var);
            } else {
                nc5 nc5Var2 = (nc5) finderItem.getPostInfo().getCustom(12);
                String field_username = finderItem.field_username;
                o.f(field_username, "field_username");
                new e0(field_username, finderItem.getClientId(), (nc5Var2 == null || (string3 = nc5Var2.getString(2)) == null) ? "" : string3, (nc5Var2 == null || (string2 = nc5Var2.getString(0)) == null) ? "" : string2, (nc5Var2 == null || (string = nc5Var2.getString(1)) == null) ? "" : string).j().K(new c(finderItem, this, e2Var));
            }
        }
        this.f365867o.await();
        return this.f365866n;
    }

    public final boolean k(e2 e2Var) {
        StringBuilder sb6 = new StringBuilder("doPostSceneContinue finderObj_waitType: ");
        FinderItem finderItem = this.f365863h;
        sb6.append(finderItem.getPostInfo().getInteger(13));
        sb6.append(", request_waitType:");
        sb6.append(e2Var.f235432w.getInteger(23));
        m2.j(this.f365865m, sb6.toString(), null);
        if (((Number) a20.f118939a.i0().p()).intValue() == 3) {
            this.f365866n = new w(finderItem, 2);
            this.f365867o.countDown();
            return false;
        }
        km2.e.i(this, "andr_Cgi_Post_Begin", this.f365863h, 0, null, 12, null);
        e2Var.j().K(new d(this));
        return true;
    }
}
