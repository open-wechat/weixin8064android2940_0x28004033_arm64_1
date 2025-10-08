package om2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import oh5.f0;
import ph5.n0;
import wq4.es0;
import wq4.ux0;

/* loaded from: classes2.dex */
public final class j implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderItem f320968a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f320969b;

    public j(FinderItem finderItem, l lVar) {
        this.f320968a = finderItem;
        this.f320969b = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderItem finderItem = this.f320968a;
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setDumpCgiErrorType(fVar.f66520a);
        }
        FinderFeedReportObject finderFeedReportObject2 = finderItem.field_reportObject;
        if (finderFeedReportObject2 != null) {
            finderFeedReportObject2.setDumpCgiErrorCode(fVar.f66521b);
        }
        dl2.n nVar = dl2.n.f214857a;
        l lVar = this.f320969b;
        nVar.b(lVar.f320971h);
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            lVar.f320975o = new c(lVar.f320971h, 2);
            lVar.f320976p.countDown();
            return f0.f319900a;
        }
        m2.j(lVar.f320973m, "dumpcgi, waitType:" + ((ux0) fVar.f66523d).getInteger(2) + " url:" + ((ux0) fVar.f66523d).getString(0) + ", thumbUrl:" + ((ux0) fVar.f66523d).getString(1), null);
        FinderItem finderItem2 = lVar.f320974n;
        FinderObjectDesc objectDesc2 = finderItem2.getFeedObject().getObjectDesc();
        if (objectDesc2 != null && (media = objectDesc2.getMedia()) != null && (finderMedia = (FinderMedia) n0.X(media)) != null) {
            String string = ((ux0) fVar.f66523d).getString(0);
            if (string == null) {
                string = "";
            }
            finderMedia.setUrl(string);
            String string2 = ((ux0) fVar.f66523d).getString(1);
            finderMedia.setThumbUrl(string2 != null ? string2 : "");
        }
        FinderObjectDesc objectDesc3 = finderItem2.getFeedObject().getObjectDesc();
        if ((objectDesc3 != null ? objectDesc3.getClient_draft_ext_info() : null) == null && (objectDesc = finderItem2.getFeedObject().getObjectDesc()) != null) {
            objectDesc.setClient_draft_ext_info(new es0());
        }
        FinderObjectDesc objectDesc4 = finderItem2.getFeedObject().getObjectDesc();
        es0 client_draft_ext_info = objectDesc4 != null ? objectDesc4.getClient_draft_ext_info() : null;
        if (client_draft_ext_info != null) {
            client_draft_ext_info.set(0, Integer.valueOf(((ux0) fVar.f66523d).getInteger(2)));
        }
        return Boolean.valueOf(lVar.k());
    }
}
