package om2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import fk2.k2;
import im2.e0;
import j42.j0;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import nt0.kc;
import oh5.f0;
import ph5.n0;
import wq4.nh2;

/* loaded from: classes2.dex */
public final class k implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f320970a;

    public k(l lVar) {
        this.f320970a = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        com.tencent.mm.protobuf.f resp = fVar.f66523d;
        kotlin.jvm.internal.o.f(resp, "resp");
        l lVar = this.f320970a;
        FinderItem finderItem = lVar.f320974n;
        finderItem.trackDraftPost("doPostSceneEnd");
        FinderObject finderObject = (FinderObject) ((nh2) resp).getCustom(1);
        StringBuilder sb6 = new StringBuilder("svrFinderObj id:");
        sb6.append(ah0.v.t(finderObject != null ? finderObject.getId() : 0L));
        sb6.append(", localId:");
        e30 e30Var = lVar.f320971h;
        sb6.append(e30Var.field_localId);
        String string = sb6.toString();
        String str2 = lVar.f320973m;
        m2.j(str2, string, null);
        if (finderObject != null && (objectDesc = finderObject.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) n0.X(media)) != null) {
            m2.j(str2, "full_cover_url:" + finderMedia.getFull_cover_url() + " full_cover_url_token:" + finderMedia.getFull_cover_url_token(), null);
        }
        dl2.n nVar = dl2.n.f214857a;
        CountDownLatch countDownLatch = lVar.f320976p;
        if (i16 == 0 && i17 == 0 && finderObject != null) {
            FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
            if (finderFeedReportObject != null) {
                finderFeedReportObject.setPostTaskCost(finderFeedReportObject.getPostTaskCost() + ((int) lVar.g()));
            }
            FinderFeedReportObject finderFeedReportObject2 = finderItem.field_reportObject;
            if (finderFeedReportObject2 != null) {
                j0.b(finderFeedReportObject2, "postSuccess");
            }
            fk2.y.f230689a.a(e30Var);
            nVar.c(e30Var, finderObject);
            e0 e0Var = e0.f270956a;
            ah0.v.V(new im2.u(e30Var.field_localId, finderObject.getId(), true));
            if (finderItem.getPostInfo().getLong(6) > 0) {
                long jA = kc.a() - finderItem.getPostInfo().getLong(6);
                boolean zIsLongVideo = finderItem.isLongVideo();
                fk2.c0 c0Var = fk2.c0.f230224a;
                c0Var.d(1718L, 11L, 1L, zIsLongVideo);
                c0Var.d(1718L, 12L, jA, zIsLongVideo);
            }
            lVar.f320975o = new b(e30Var);
            countDownLatch.countDown();
            km2.e.i(lVar, "andr_Cgi_Draft_Suc", lVar.f320974n, 0, null, 12, null);
        } else {
            fk2.b0 b0Var = fk2.b0.f230216a;
            b0Var.f(finderItem.isLongVideo());
            if (((w6) bv4.n0.c(w6.class)).Wc().O0(e30Var.field_localId) != null) {
                if (i16 == 4) {
                    e30Var.field_localFlag = (e30Var.field_localFlag | 2) & (-2);
                    nVar.b(e30Var);
                    b0Var.e(finderItem.isLongVideo());
                }
                if ((e30Var.field_localFlag & 2) != 0) {
                    k2.f230402a.O(e30Var.field_localId, i16, i17);
                    fk2.y.f230689a.a(e30Var);
                    e0 e0Var2 = e0.f270956a;
                    ah0.v.V(new im2.t(e30Var.field_localId, false));
                }
            } else {
                m2.j(str2, "deleted when scene end.", null);
            }
            lVar.f320975o = new c(e30Var, 2);
            countDownLatch.countDown();
            lVar.h("andr_Cgi_Draft_Fail", finderItem, i17, str);
        }
        return f0.f319900a;
    }
}
