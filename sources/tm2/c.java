package tm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.t;
import g32.e2;
import java.util.LinkedList;
import oh5.f0;
import ph5.n0;
import pm2.w;
import wq4.ux0;

/* loaded from: classes2.dex */
public final class c implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderItem f365859a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f365860b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e2 f365861c;

    public c(FinderItem finderItem, e eVar, e2 e2Var) {
        this.f365859a = finderItem;
        this.f365860b = eVar;
        this.f365861c = e2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderItem finderItem = this.f365859a;
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setDumpCgiErrorType(fVar.f66520a);
        }
        FinderFeedReportObject finderFeedReportObject2 = finderItem.field_reportObject;
        if (finderFeedReportObject2 != null) {
            finderFeedReportObject2.setDumpCgiErrorCode(fVar.f66521b);
        }
        t.f214868a.l(finderItem);
        int i16 = fVar.f66520a;
        e eVar = this.f365860b;
        if (i16 != 0 || fVar.f66521b != 0) {
            eVar.f365866n = new w(eVar.f365863h, 2);
            eVar.f365867o.countDown();
            return f0.f319900a;
        }
        m2.j(eVar.f365865m, "dumpcgi, waitType:" + ((ux0) fVar.f66523d).getInteger(2) + " url:" + ((ux0) fVar.f66523d).getString(0) + ", thumbUrl:" + ((ux0) fVar.f66523d).getString(1), null);
        e2 e2Var = this.f365861c;
        FinderObjectDesc finderObjectDesc = (FinderObjectDesc) e2Var.f235432w.getCustom(2);
        if (finderObjectDesc != null && (media = finderObjectDesc.getMedia()) != null && (finderMedia = (FinderMedia) n0.X(media)) != null) {
            String string = ((ux0) fVar.f66523d).getString(0);
            if (string == null) {
                string = "";
            }
            finderMedia.setUrl(string);
            String string2 = ((ux0) fVar.f66523d).getString(1);
            finderMedia.setThumbUrl(string2 != null ? string2 : "");
        }
        e2Var.f235432w.set(23, Integer.valueOf(((ux0) fVar.f66523d).getInteger(2)));
        return Boolean.valueOf(eVar.k(e2Var));
    }
}
