package pm2;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.upload.postlogic.finderstage.FinderMediaProcessStageNew$feedDeleteListener$1;
import com.tencent.mm.plugin.vlog.model.z;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ea;
import dl2.t;
import fk2.i4;
import fk2.k2;
import fk2.y4;
import im2.e0;
import kotlin.jvm.internal.o;
import pm2.g;
import qm2.e;

/* loaded from: classes13.dex */
public final class g extends mm2.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f328842m;

    /* renamed from: n, reason: collision with root package name */
    public final FinderMediaProcessStageNew$feedDeleteListener$1 f328843n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.upload.postlogic.finderstage.FinderMediaProcessStageNew$feedDeleteListener$1] */
    public g(final FinderItem finderObj) {
        super(finderObj, String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f328842m = "Finder.LogPost.FinderMediaProcessStageNew";
        final b0 b0Var = b0.f50648d;
        this.f328843n = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.finderstage.FinderMediaProcessStageNew$feedDeleteListener$1
            {
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
                o.g(event, "event");
                ea eaVar = event.f51594g;
                long j16 = eaVar.f212691b;
                if (j16 == 0) {
                    return false;
                }
                FinderItem finderItem = finderObj;
                if (j16 != finderItem.getLocalId()) {
                    return false;
                }
                g gVar = this;
                m2.j(gVar.f328842m, "feedDeleteListener localId:" + eaVar.f212691b, null);
                if (t.f214868a.k(finderItem.getLocalId())) {
                    return false;
                }
                FinderFeedReportObject finderFeedReportObject = gVar.f305890h.field_reportObject;
                if (finderFeedReportObject != null) {
                    finderFeedReportObject.setUploadLogicError(200);
                }
                gVar.f305891i = true;
                e.f338087a.d(gVar.f305890h.getMediaList());
                return false;
            }
        };
    }

    @Override // mm2.b
    public void k(z result, FinderItem finderObj) {
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        e0.f270956a.d(result, finderObj);
    }

    @Override // mm2.b
    public IListener l() {
        return this.f328843n;
    }

    @Override // mm2.b
    public y4 m() {
        return i4.f230364a;
    }

    @Override // mm2.b
    public lm2.g o(boolean z16, boolean z17) {
        FinderItem finderItem = this.f305890h;
        if (!z16) {
            return z17 ? new w(finderItem, 1) : new w(finderItem, 2);
        }
        qm2.j jVar = qm2.j.f338101a;
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        return ((Boolean) ((o32.g) ((oh5.n) c70.B).getValue()).p()).booleanValue() ? new v(finderItem) : new u(finderItem);
    }

    @Override // mm2.b
    public String p() {
        return this.f328842m;
    }

    @Override // mm2.b
    public void q() {
        k2 k2Var = k2.f230402a;
        FinderItem finderItem = this.f305890h;
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        k2.x(k2Var, finderItem, "CompressVideo", null, null, 0, 0L, 60, null);
        super.q();
    }

    @Override // mm2.b
    public void r() {
        k2 k2Var = k2.f230402a;
        FinderItem finderItem = this.f305890h;
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        k2.u(k2Var, finderItem, "CompressVideo", null, null, 0, 0L, 60, null);
        super.r();
    }

    @Override // mm2.b
    public void s() {
        dl2.t.f214868a.l(this.f305890h);
    }

    @Override // mm2.b
    public void t() {
        this.f305890h.trackPost("mediaProcess");
    }
}
