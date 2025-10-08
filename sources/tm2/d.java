package tm2;

import ah0.v;
import cl2.k;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderObject;
import fk2.k2;
import im2.e0;
import im2.w;
import j42.j0;
import java.util.concurrent.CountDownLatch;
import oh5.f0;
import pm2.o;
import wq4.bi2;

/* loaded from: classes2.dex */
public final class d implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f365862a;

    public d(e eVar) {
        this.f365862a = eVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        FinderFeedReportObject finderFeedReportObject;
        FinderFeedReportObject finderFeedReportObject2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        FinderObject finderObject = (FinderObject) ((bi2) fVar.f66523d).getCustom(1);
        long id6 = finderObject != null ? finderObject.getId() : 0L;
        e eVar = this.f365862a;
        FinderItem finderItem = eVar.f365863h;
        finderItem.trackPost("doPostSceneEnd");
        CountDownLatch countDownLatch = eVar.f365867o;
        if (i16 == 0 && i17 == 0) {
            FinderItem finderItemH = k.f24702a.h(id6);
            if (finderItemH != null && (finderFeedReportObject2 = finderItemH.field_reportObject) != null) {
                finderFeedReportObject2.setPostTaskCost(finderFeedReportObject2.getPostTaskCost() + ((int) eVar.g()));
            }
            if (finderItemH != null && (finderFeedReportObject = finderItemH.field_reportObject) != null) {
                j0.b(finderFeedReportObject, "postSuccess");
            }
            eVar.f365866n = new o(finderItem);
            countDownLatch.countDown();
            km2.e.i(eVar, "andr_Cgi_Post_Suc", eVar.f365863h, 0, null, 12, null);
        } else {
            k2.f230402a.O(finderItem.getLocalId(), i16, i17);
            if (finderItem.isPostFailed()) {
                e0 e0Var = e0.f270956a;
                v.V(new w(finderItem.getLocalId()));
            }
            eVar.f365866n = new pm2.w(finderItem, 2);
            countDownLatch.countDown();
            eVar.h("andr_Cgi_Post_Fail", finderItem, i17, str);
        }
        xp2.d.f425846a.h(i16, i17, str);
        return f0.f319900a;
    }
}
