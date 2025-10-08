package pm2;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.upload.postlogic.finderstage.FinderUploadStageNew$feedDeleteListener$1;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ea;
import dl2.t;
import fk2.i4;
import fk2.k2;
import fk2.y4;
import kotlin.jvm.internal.o;
import pm2.v;
import qm2.j;

/* loaded from: classes13.dex */
public final class v extends mm2.e {

    /* renamed from: v, reason: collision with root package name */
    public final String f328881v;

    /* renamed from: w, reason: collision with root package name */
    public lm2.g f328882w;

    /* renamed from: x, reason: collision with root package name */
    public final FinderUploadStageNew$feedDeleteListener$1 f328883x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.upload.postlogic.finderstage.FinderUploadStageNew$feedDeleteListener$1] */
    public v(final FinderItem finderObj) {
        super(finderObj, String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f328881v = "LogPost.FinderUploadStageNew";
        this.f328882w = m();
        final b0 b0Var = b0.f50648d;
        this.f328883x = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.finderstage.FinderUploadStageNew$feedDeleteListener$1
            {
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
                o.g(event, "event");
                ea eaVar = event.f51594g;
                long j16 = eaVar.f212691b;
                if (j16 != 0) {
                    v vVar = this.f122707d;
                    if (j16 == vVar.f305893h.getLocalId()) {
                        m2.j(vVar.f328881v, "feedDeleteListener localId:" + eaVar.f212691b, null);
                        if (!t.f214868a.k(finderObj.getLocalId())) {
                            FinderFeedReportObject finderFeedReportObject = vVar.f305893h.field_reportObject;
                            if (finderFeedReportObject != null) {
                                finderFeedReportObject.setUploadLogicError(100);
                            }
                            vVar.A(false, false);
                            vVar.f305894i = true;
                            j.f338101a.e(vVar.f305893h.getMediaList(), false);
                            vVar.x(vVar.C());
                        }
                    }
                }
                return false;
            }
        };
    }

    public lm2.g C() {
        return new w(this.f305893h, 1);
    }

    @Override // mm2.e
    public lm2.g m() {
        return new w(this.f305893h, 2);
    }

    @Override // mm2.e
    public IListener n() {
        return this.f328883x;
    }

    @Override // mm2.e
    public y4 o() {
        return i4.f230364a;
    }

    @Override // mm2.e
    public lm2.g p() {
        return new k(this.f305893h, this.f305901s);
    }

    @Override // mm2.e
    public lm2.g q() {
        return this.f328882w;
    }

    @Override // mm2.e
    public String r() {
        return this.f328881v;
    }

    @Override // mm2.e
    public void u() {
        k2 k2Var = k2.f230402a;
        FinderItem finderItem = this.f305893h;
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        k2.x(k2Var, finderItem, "CDNUpload", null, null, 0, 0L, 60, null);
        super.u();
    }

    @Override // mm2.e
    public void w() {
        dl2.t.f214868a.l(this.f305893h);
    }

    @Override // mm2.e
    public void y(lm2.g gVar) {
        kotlin.jvm.internal.o.g(gVar, "<set-?>");
        this.f328882w = gVar;
    }

    @Override // mm2.e
    public void z() {
        this.f305893h.trackPost("upload");
    }
}
