package pm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import g32.e2;
import java.util.LinkedList;
import oh5.f0;
import ph5.n0;
import wq4.ux0;

/* loaded from: classes2.dex */
public final class h implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderItem f328844a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f328845b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e2 f328846c;

    public h(FinderItem finderItem, k kVar, e2 e2Var) {
        this.f328844a = finderItem;
        this.f328845b = kVar;
        this.f328846c = e2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderItem finderItem = this.f328844a;
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setDumpCgiErrorType(fVar.f66520a);
        }
        FinderFeedReportObject finderFeedReportObject2 = finderItem.field_reportObject;
        if (finderFeedReportObject2 != null) {
            finderFeedReportObject2.setDumpCgiErrorCode(fVar.f66521b);
        }
        dl2.t.f214868a.l(finderItem);
        int i16 = fVar.f66520a;
        k kVar = this.f328845b;
        if (i16 != 0 || fVar.f66521b != 0) {
            kVar.m(new w(kVar.f328849h, 2));
            return f0.f319900a;
        }
        m2.j(kVar.f328851m, "dumpcgi, waitType:" + ((ux0) fVar.f66523d).getInteger(2) + " url:" + ((ux0) fVar.f66523d).getString(0) + ", thumbUrl:" + ((ux0) fVar.f66523d).getString(1), null);
        e2 e2Var = this.f328846c;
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
        return Boolean.valueOf(kVar.l(e2Var));
    }
}
