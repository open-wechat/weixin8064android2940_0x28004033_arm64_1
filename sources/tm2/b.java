package tm2;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.upload.postlogic.newlifestage.NewLifeMediaProcessStage$feedDeleteListener$1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import de5.c;
import dl.ha;
import dl2.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.d0;
import pm2.w;
import rd5.t0;
import tm2.b;
import wq4.q04;
import wq4.vt2;
import wq4.za6;

/* loaded from: classes13.dex */
public final class b extends km2.e {

    /* renamed from: h, reason: collision with root package name */
    public final FinderItem f365854h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f365855i;

    /* renamed from: m, reason: collision with root package name */
    public lm2.g f365856m;

    /* renamed from: n, reason: collision with root package name */
    public final NewLifeMediaProcessStage$feedDeleteListener$1 f365857n;

    /* renamed from: o, reason: collision with root package name */
    public List f365858o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.tencent.mm.plugin.finder.upload.postlogic.newlifestage.NewLifeMediaProcessStage$feedDeleteListener$1] */
    public b(FinderItem finderObj) {
        super(String.valueOf(finderObj.getLocalId()));
        o.g(finderObj, "finderObj");
        this.f365854h = finderObj;
        this.f365856m = new w(finderObj, 2);
        final b0 b0Var = b0.f50648d;
        this.f365857n = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.newlifestage.NewLifeMediaProcessStage$feedDeleteListener$1
            {
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
                o.g(event, "event");
                b bVar = this.f122711d;
                long j16 = event.f51594g.f212691b;
                if (j16 != 0 && j16 == bVar.f365854h.getLocalId()) {
                    m2.j("NewLife.LogPost.NewLifeMediaProcessStage", "feedDeleteListener localId:" + event.f51594g.f212691b, null);
                    if (!t.f214868a.k(bVar.f365854h.getLocalId())) {
                        bVar.f365855i = true;
                        List list = bVar.f365858o;
                        if (list != null) {
                            Iterator it = ((ArrayList) list).iterator();
                            while (it.hasNext()) {
                                c cVar = (c) it.next();
                                if (!cVar.isDone()) {
                                    cVar.cancel(false);
                                }
                            }
                        }
                        FinderFeedReportObject finderFeedReportObject = bVar.f365854h.field_reportObject;
                        if (finderFeedReportObject != null) {
                            finderFeedReportObject.setUploadLogicError(200);
                        }
                    }
                }
                return false;
            }
        };
    }

    @Override // lm2.g
    public int a() {
        return 2;
    }

    @Override // lm2.m
    public void d(lm2.g nextStage) {
        o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f365854h.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 20L, 1L);
        if (zIsLongVideo) {
            if ((1253 == 1253 ? 1523L : 0L) > 0) {
                g0Var.B(1253 == 1253 ? 1523L : 0L, 20L, 1L);
            }
        }
    }

    @Override // lm2.m
    public void e(lm2.g nextStage) {
        o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void f(lm2.g nextStage) {
        o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f365854h.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 20L, 1L);
        if (zIsLongVideo) {
            if ((1253 == 1253 ? 1523L : 0L) > 0) {
                g0Var.B(1253 == 1253 ? 1523L : 0L, 20L, 1L);
            }
        }
    }

    @Override // km2.e
    public lm2.g j() {
        Object objM311constructorimpl;
        vt2 video_tmpl_info;
        za6 za6Var;
        StringBuilder sb6 = new StringBuilder("start localId:");
        sb6.append(this.f365854h.getLocalId());
        sb6.append(" checkSum:");
        FinderObjectDesc objectDesc = this.f365854h.getFeedObject().getObjectDesc();
        sb6.append((objectDesc == null || (video_tmpl_info = objectDesc.getVideo_tmpl_info()) == null || (za6Var = video_tmpl_info.f412835w) == null) ? null : za6Var.f415905i);
        m2.j("NewLife.LogPost.NewLifeMediaProcessStage", sb6.toString(), null);
        alive();
        this.f365854h.trackPost("mediaProcess");
        FinderFeedReportObject finderFeedReportObject = this.f365854h.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setPostStage(2);
        }
        if (((Number) a20.f118939a.i0().p()).intValue() == 1) {
            w wVar = new w(this.f365854h, 2);
            dead();
            this.f365856m = wVar;
            return wVar;
        }
        int i16 = (int) (45 * 1.0f);
        StringBuilder sb7 = new StringBuilder("feed ");
        FinderItem finderItem = this.f365854h;
        sb7.append(finderItem.getLocalId());
        sb7.append(" updateProgress  1.0, ");
        sb7.append(i16);
        m2.j("NewLife.LogPost.NewLifeMediaProcessStage", sb7.toString(), null);
        if (finderItem.getPostInfo().getInteger(4) < i16) {
            finderItem.getPostInfo().set(4, Integer.valueOf(i16));
            t.f214868a.l(finderItem);
        }
        FeedPostProgressEvent feedPostProgressEvent = new FeedPostProgressEvent();
        long localId = finderItem.getLocalId();
        ha haVar = feedPostProgressEvent.f51597g;
        haVar.f213014a = localId;
        haVar.f213015b = finderItem.getPostInfo().getInteger(4);
        feedPostProgressEvent.e();
        if (this.f365854h.getMediaType() == 2) {
            FinderItem finderObj = this.f365854h;
            o.g(finderObj, "finderObj");
            int i17 = 0;
            if (finderObj.getMediaType() == 2 && finderObj.isNewLife()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                LinkedList<q04> mediaList = this.f365854h.getMediaList();
                ArrayList arrayList = new ArrayList(d0.q(mediaList, 10));
                Iterator<T> it = mediaList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new a(this.f365854h, (q04) it.next()));
                }
                ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    Object next = it5.next();
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        c0.p();
                        throw null;
                    }
                    m2.j("NewLife.LogPost.NewLifeMediaProcessStage", "[finderpost]:dealWxamCompress ThreadPool.INSTANCE.execute:" + i17, null);
                    arrayList2.add(((t0) t0.f344539d).h((a) next, "NewLife.LogPost.NewLifeMediaProcessStage_" + (i17 % 3)));
                    i17 = i18;
                }
                this.f365858o = arrayList2;
                Iterator it6 = arrayList2.iterator();
                while (it6.hasNext()) {
                    de5.c cVar = (de5.c) it6.next();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM311constructorimpl = Result.m311constructorimpl(cVar.get());
                    } catch (Throwable th6) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                    }
                    Result.m317isFailureimpl(objM311constructorimpl);
                }
                this.f365858o = null;
                m2.j("NewLife.LogPost.NewLifeMediaProcessStage", "[finderpost]:dealWxamCompress all success! cost:[" + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms]", null);
            }
        }
        if (this.f365855i) {
            w wVar2 = new w(this.f365854h, 1);
            dead();
            this.f365856m = wVar2;
        } else {
            j jVar = new j(this.f365854h);
            dead();
            this.f365856m = jVar;
        }
        return this.f365856m;
    }
}
