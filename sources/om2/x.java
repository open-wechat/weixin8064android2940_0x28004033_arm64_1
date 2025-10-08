package om2;

import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.autogen.events.FinderDraftModifyEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.vlog.model.f0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.bb;
import dl.ha;
import kotlin.jvm.internal.o;
import om2.x;

/* loaded from: classes13.dex */
public final class x extends km2.e {

    /* renamed from: h, reason: collision with root package name */
    public final e30 f321026h;

    /* renamed from: i, reason: collision with root package name */
    public final String f321027i;

    /* renamed from: m, reason: collision with root package name */
    public final FinderItem f321028m;

    /* renamed from: n, reason: collision with root package name */
    public f0 f321029n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f321030o;

    /* renamed from: p, reason: collision with root package name */
    public final IListener f321031p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(e30 draftItem) {
        super("draft_" + draftItem.field_localId);
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        this.f321026h = draftItem;
        this.f321027i = "LogPost.MvDraftMediaProcessStage";
        this.f321028m = draftItem.y0();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f321031p = new IListener<FinderDraftModifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.draftstage.MvDraftMediaProcessStage$draftModifyListener$1
            {
                this.__eventId = -881666027;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderDraftModifyEvent event = (FinderDraftModifyEvent) iEvent;
                o.g(event, "event");
                x xVar = this.f122701d;
                bb bbVar = event.f51617g;
                if (!(bbVar != null && bbVar.f212411a == xVar.f321026h.field_localId)) {
                    return false;
                }
                String str = xVar.f321027i;
                StringBuilder sb6 = new StringBuilder("canceled ");
                e30 e30Var = xVar.f321026h;
                sb6.append(e30Var.field_localId);
                sb6.append(", ");
                sb6.append(e30Var.field_objectId);
                m2.j(str, sb6.toString(), null);
                xVar.f321030o = true;
                f0 f0Var = xVar.f321029n;
                if (f0Var != null) {
                    f0.b(f0Var, null, 1, null);
                }
                return true;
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
        boolean zIsLongVideo = this.f321028m.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1718L, 20L, 1L);
        if (zIsLongVideo) {
            if ((1718 == 1718 ? 1719L : 0L) > 0) {
                g0Var.B(1718 == 1718 ? 1719L : 0L, 20L, 1L);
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
        boolean zIsLongVideo = this.f321028m.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1718L, 20L, 1L);
        if (zIsLongVideo) {
            if ((1718 == 1718 ? 1719L : 0L) > 0) {
                g0Var.B(1718 == 1718 ? 1719L : 0L, 20L, 1L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:267:0x099f, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j(r55.f321027i, "error cannot get mvTrack and mvMedia", null);
        r0 = new om2.c(r55.f321026h, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x09e6, code lost:
    
        r0 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.graphics.BitmapFactory$Options, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.tencent.mm.protobuf.e, java.lang.Object, wq4.q04] */
    /* JADX WARN: Type inference failed for: r1v121, types: [com.tencent.mm.protobuf.e, java.lang.Object, wq4.q04] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.tencent.mm.protobuf.e, wq4.k72] */
    /* JADX WARN: Type inference failed for: r1v27, types: [d80.f2] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.tencent.mm.plugin.finder.storage.FinderItem, gl.d4] */
    @Override // km2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lm2.g j() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2549
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: om2.x.j():lm2.g");
    }

    public final void k(float f16, int i16, int i17) {
        float f17 = (f16 > 1.0f ? 1.0f : f16) * ((i16 + 1.0f) / i17);
        int i18 = (int) (45 * f17);
        StringBuilder sb6 = new StringBuilder("feed ");
        e30 e30Var = this.f321026h;
        sb6.append(e30Var.field_localId);
        sb6.append(" updateProgress ");
        sb6.append(f16);
        sb6.append(", ");
        sb6.append(f17);
        sb6.append(", ");
        sb6.append(i18);
        sb6.append(", index:");
        sb6.append(i16);
        sb6.append(", size:");
        sb6.append(i17);
        m2.j(this.f321027i, sb6.toString(), null);
        FinderItem finderItem = this.f321028m;
        if (finderItem.getPostInfo().getInteger(4) < i18) {
            finderItem.getPostInfo().set(4, Integer.valueOf(i18));
            dl2.n.f214857a.b(e30Var);
        }
        FeedPostProgressEvent feedPostProgressEvent = new FeedPostProgressEvent();
        long j16 = e30Var.field_localId;
        ha haVar = feedPostProgressEvent.f51597g;
        haVar.f213014a = j16;
        haVar.f213015b = finderItem.getPostInfo().getInteger(4);
        feedPostProgressEvent.e();
    }
}
