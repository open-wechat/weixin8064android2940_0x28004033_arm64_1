package pm2;

import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.upload.postlogic.finderstage.FinderMediaProcessStage$feedDeleteListener$1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.vlog.model.f0;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ea;
import dl.ha;
import dl2.s;
import dl2.t;
import f12.o2;
import jb0.a0;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.o;
import pm2.f;
import wq4.c40;
import wq4.d40;
import wq4.h24;
import wq4.q04;

/* loaded from: classes13.dex */
public final class f extends km2.e {

    /* renamed from: h */
    public final FinderItem f328838h;

    /* renamed from: i */
    public f0 f328839i;

    /* renamed from: m */
    public lm2.g f328840m;

    /* renamed from: n */
    public final FinderMediaProcessStage$feedDeleteListener$1 f328841n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.tencent.mm.plugin.finder.upload.postlogic.finderstage.FinderMediaProcessStage$feedDeleteListener$1] */
    public f(FinderItem finderObj) {
        super(String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f328838h = finderObj;
        this.f328840m = new w(finderObj, 2);
        final b0 b0Var = b0.f50648d;
        this.f328841n = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.finderstage.FinderMediaProcessStage$feedDeleteListener$1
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
                f fVar = this.f122703d;
                if (j16 != fVar.f328838h.getLocalId()) {
                    return false;
                }
                m2.j("Finder.LogPost.FinderMediaProcessStage", "feedDeleteListener localId:" + eaVar.f212691b, null);
                s sVar = t.f214868a;
                FinderItem finderItem = fVar.f328838h;
                if (sVar.k(finderItem.getLocalId())) {
                    return false;
                }
                FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
                if (finderFeedReportObject != null) {
                    finderFeedReportObject.setUploadLogicError(200);
                }
                f0 f0Var = fVar.f328839i;
                if (f0Var == null) {
                    return false;
                }
                f0.b(f0Var, null, 1, null);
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
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f328838h.isLongVideo();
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
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void f(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f328838h.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 20L, 1L);
        if (zIsLongVideo) {
            if ((1253 == 1253 ? 1523L : 0L) > 0) {
                g0Var.B(1253 == 1253 ? 1523L : 0L, 20L, 1L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:561:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x0819  */
    /* JADX WARN: Removed duplicated region for block: B:729:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:756:0x095e  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x0988  */
    /* JADX WARN: Removed duplicated region for block: B:770:0x0a0a  */
    /* JADX WARN: Removed duplicated region for block: B:771:0x0a0c  */
    /* JADX WARN: Removed duplicated region for block: B:774:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:778:0x0a46  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x0a62  */
    /* JADX WARN: Removed duplicated region for block: B:788:0x0a8e  */
    /* JADX WARN: Removed duplicated region for block: B:794:0x0663 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:829:0x0a5c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v130 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48, types: [wq4.wa6] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v31, types: [java.lang.Object] */
    @Override // km2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lm2.g j() throws java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 2787
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pm2.f.j():lm2.g");
    }

    public final oh5.l k(long j16, int i16, String str, VideoTransPara videoTransPara, q04 q04Var, FinderMediaReportObject finderMediaReportObject, int i17) {
        kotlin.jvm.internal.f0 f0Var;
        m2.j("Finder.LogPost.FinderMediaProcessStage", "remuxComposition outputPath:" + str, null);
        c40 c40Var = (c40) q04Var.getCustom(21);
        if (c40Var == null) {
            c40Var = new c40();
        }
        c40 c40Var2 = c40Var;
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        f0Var2.f292775d = -1;
        d40 d40Var = c40Var2.f396131i;
        if (d40Var == null) {
            d40Var = new d40();
        }
        d40 d40Var2 = d40Var;
        d40Var2.f397054d = str;
        bv4.m mVarC = n0.c(jb0.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        d40Var2.f397071x = jb0.v.qg((jb0.v) mVarC, false, 0L, 2, null);
        Object obj = new Object();
        c0 c0Var = new c0();
        ((o2) ((jb0.v) n0.c(jb0.v.class))).getClass();
        com.tencent.mm.plugin.vlog.model.n nVar = new com.tencent.mm.plugin.vlog.model.n();
        ((a0) n0.c(a0.class)).getClass();
        nVar.f165613c = 1;
        h24 h24Var = (h24) q04Var.getCustom(14);
        nVar.f165611a = h24Var != null ? h24Var.getInteger(7) : 0;
        nVar.f165612b = true;
        if (a20.f118939a.V0()) {
            long j17 = qm2.e.f338089c;
            if (j17 > 0) {
                videoTransPara.C = (int) ((j17 / 1048576.0f) * 0.38f);
                m2.j("Finder.LogPost.FinderMediaProcessStage", "ABA finder video maxVideoSize:" + videoTransPara.C, null);
            }
            nVar.h(true, videoTransPara);
        }
        nVar.f165621k = new b(new e0(), this, i16, i17);
        this.f328839i = nVar;
        float fA = f0.a(nVar, c40Var2, false, new c(this, f0Var2, i16, finderMediaReportObject, j16, str, d40Var2, videoTransPara, c40Var2, obj, c0Var), 2, null);
        synchronized (obj) {
            if (c0Var.f292771d) {
                f0Var = f0Var2;
            } else {
                m2.j("Finder.LogPost.FinderMediaProcessStage", "wait " + i16, null);
                try {
                    obj.wait();
                } catch (InterruptedException unused) {
                    m2.e("Finder.LogPost.FinderMediaProcessStage", "wait interrupted", null);
                }
                StringBuilder sb6 = new StringBuilder("notify ");
                sb6.append(i16);
                sb6.append(", ");
                f0Var = f0Var2;
                sb6.append(f0Var.f292775d);
                m2.j("Finder.LogPost.FinderMediaProcessStage", sb6.toString(), null);
            }
        }
        FinderFeedReportObject finderFeedReportObject = this.f328838h.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setMpError(f0Var.f292775d);
        }
        dl2.t.f214868a.l(this.f328838h);
        return new oh5.l(Integer.valueOf(f0Var.f292775d), Float.valueOf(fA));
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0336  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l l(long r28, com.tencent.mm.modelcontrol.VideoTransPara r30, wq4.q04 r31, java.lang.String r32, com.tencent.mm.protocal.protobuf.FinderMediaReportObject r33, boolean r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 913
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pm2.f.l(long, com.tencent.mm.modelcontrol.VideoTransPara, wq4.q04, java.lang.String, com.tencent.mm.protocal.protobuf.FinderMediaReportObject, boolean, int, int):oh5.l");
    }

    public final void m(lm2.g gVar) {
        dead();
        this.f328840m = gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(com.tencent.mm.modelcontrol.VideoTransPara r24, wq4.q04 r25, java.lang.String r26, wq4.q04 r27, int r28, com.tencent.mm.protocal.protobuf.FinderMediaReportObject r29, float r30, float r31, boolean r32) throws java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pm2.f.n(com.tencent.mm.modelcontrol.VideoTransPara, wq4.q04, java.lang.String, wq4.q04, int, com.tencent.mm.protocal.protobuf.FinderMediaReportObject, float, float, boolean):void");
    }

    public final void o(float f16) {
        if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        int i16 = (int) (45 * f16);
        StringBuilder sb6 = new StringBuilder("feed ");
        FinderItem finderItem = this.f328838h;
        sb6.append(finderItem.getLocalId());
        sb6.append(" updateProgress  ");
        sb6.append(f16);
        sb6.append(", ");
        sb6.append(i16);
        m2.j("Finder.LogPost.FinderMediaProcessStage", sb6.toString(), null);
        if (finderItem.getPostInfo().getInteger(4) < i16) {
            finderItem.getPostInfo().set(4, Integer.valueOf(i16));
            dl2.t.f214868a.l(finderItem);
        }
        FeedPostProgressEvent feedPostProgressEvent = new FeedPostProgressEvent();
        long localId = finderItem.getLocalId();
        ha haVar = feedPostProgressEvent.f51597g;
        haVar.f213014a = localId;
        haVar.f213015b = finderItem.getPostInfo().getInteger(4);
        feedPostProgressEvent.e();
    }
}
