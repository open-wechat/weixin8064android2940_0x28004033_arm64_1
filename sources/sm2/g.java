package sm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.t;
import im2.e0;
import im2.q;
import wq4.v04;

/* loaded from: classes2.dex */
public final class g extends km2.e {

    /* renamed from: h */
    public final FinderItem f357462h;

    /* renamed from: i */
    public final String f357463i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(FinderItem finderObj) {
        super(String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f357462h = finderObj;
        this.f357463i = "LogPost.MvPostPrepareStage";
    }

    @Override // lm2.g
    public int a() {
        return 1;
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
    public lm2.g j() {
        StringBuilder sb6 = new StringBuilder("start localId:");
        FinderItem finderItem = this.f357462h;
        sb6.append(finderItem.getLocalId());
        String string = sb6.toString();
        String str = this.f357463i;
        m2.j(str, string, null);
        v04 postInfo = finderItem.getPostInfo();
        a20 a20Var = a20.f118939a;
        if (((Boolean) a20Var.P0().p()).booleanValue() && m2.g() >= 0) {
            m2.j(str, "debug failed", null);
            a20Var.P0().m();
            return new pm2.a(finderItem, Integer.MIN_VALUE, Integer.MIN_VALUE, "failed for debug");
        }
        e0 e0Var = e0.f270956a;
        if (e0Var.m(postInfo)) {
            return new pm2.a(finderItem, Integer.MIN_VALUE, Integer.MIN_VALUE, "try to post this feed too many times!");
        }
        boolean zIsLongVideo = finderItem.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 17L, 1L);
        if (zIsLongVideo) {
            if ((1253 == 1253 ? 1523L : 0L) > 0) {
                g0Var.B(1253 == 1253 ? 1523L : 0L, 17L, 1L);
            }
        }
        e0Var.u(finderItem);
        q.f271016a.o(finderItem);
        if (postInfo.getInteger(2) == 1) {
            if (t.f214868a.k(finderItem.getLocalId())) {
                return new f(finderItem);
            }
            m2.j(str, "post before doscene2 cancel because feed is deleted", null);
            return new n(finderItem, 1);
        }
        if (t.f214868a.k(finderItem.getLocalId())) {
            return new c(finderItem);
        }
        m2.j(str, "post before mediaprocess cancel because feed is deleted", null);
        return new n(finderItem, 1);
    }
}
