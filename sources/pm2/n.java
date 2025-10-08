package pm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import im2.e0;
import wq4.v04;

/* loaded from: classes2.dex */
public final class n extends km2.e {

    /* renamed from: h */
    public final FinderItem f328859h;

    /* renamed from: i */
    public final String f328860i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(FinderItem finderObj) {
        super(String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f328859h = finderObj;
        this.f328860i = "LogPost.FinderPostPrepareStage";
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
        FinderItem finderItem = this.f328859h;
        sb6.append(finderItem.getLocalId());
        String string = sb6.toString();
        String str = this.f328860i;
        m2.j(str, string, null);
        v04 postInfo = finderItem.getPostInfo();
        a20 a20Var = a20.f118939a;
        if (((Boolean) a20Var.P0().p()).booleanValue() && m2.g() >= 0) {
            m2.j(str, "debug failed", null);
            a20Var.P0().m();
            return new a(finderItem, Integer.MIN_VALUE, Integer.MIN_VALUE, "failed for debug");
        }
        if (finderItem.isPostFakeOk()) {
            return new m(finderItem);
        }
        e0 e0Var = e0.f270956a;
        if (e0Var.m(postInfo)) {
            return new a(finderItem, Integer.MIN_VALUE, Integer.MIN_VALUE, "try to post this feed too many times!");
        }
        boolean zIsLongVideo = finderItem.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 17L, 1L);
        if (zIsLongVideo) {
            g0Var.B(1523L, 17L, 1L);
        }
        e0Var.u(finderItem);
        if (postInfo.getInteger(2) == 1) {
            if (dl2.t.f214868a.k(finderItem.getLocalId())) {
                return new k(finderItem, null);
            }
            m2.j(str, "post before doscene2 cancel because feed is deleted", null);
            return new w(finderItem, 1);
        }
        m2.j(str, "try post need upload task " + finderItem.getLocalId(), null);
        FinderObject finderObject = finderItem.getFinderObject();
        if ((finderObject != null ? finderObject.getObjectDesc() : null) == null) {
            return new k(finderItem, null);
        }
        im2.q.f271016a.o(finderItem);
        if (dl2.t.f214868a.k(finderItem.getLocalId())) {
            return ((Boolean) ((o32.g) ((oh5.n) c70.A).getValue()).p()).booleanValue() ? new g(finderItem) : new f(finderItem);
        }
        m2.j(str, "post before mediaprocess cancel because feed is deleted", null);
        return new w(finderItem, 1);
    }
}
