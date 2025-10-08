package om2;

import com.tencent.mm.autogen.events.FinderDraftModifyEvent;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.finder.upload.postlogic.draftstage.FinderDraftMediaProcessStageNew$draftModifyListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.bb;
import fk2.y4;
import kotlin.jvm.internal.o;
import om2.i;
import qm2.e;

/* loaded from: classes13.dex */
public final class i extends mm2.b {

    /* renamed from: m, reason: collision with root package name */
    public final e30 f320965m;

    /* renamed from: n, reason: collision with root package name */
    public final String f320966n;

    /* renamed from: o, reason: collision with root package name */
    public final FinderDraftMediaProcessStageNew$draftModifyListener$1 f320967o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.upload.postlogic.draftstage.FinderDraftMediaProcessStageNew$draftModifyListener$1] */
    public i(e30 draftItem) {
        super(draftItem.y0(), "draft_" + draftItem.field_localId);
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        this.f320965m = draftItem;
        this.f320966n = "LogPost.FinderDraftMediaProcessStageNew";
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f320967o = new IListener<FinderDraftModifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.draftstage.FinderDraftMediaProcessStageNew$draftModifyListener$1
            {
                this.__eventId = -881666027;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderDraftModifyEvent event = (FinderDraftModifyEvent) iEvent;
                o.g(event, "event");
                bb bbVar = event.f51617g;
                long j16 = bbVar.f212411a;
                if (j16 != 0) {
                    i iVar = this.f122698d;
                    if (j16 == iVar.f320965m.field_localId) {
                        StringBuilder sb6 = new StringBuilder("canceled ");
                        e30 e30Var = iVar.f320965m;
                        sb6.append(e30Var.field_localId);
                        sb6.append(", ");
                        sb6.append(e30Var.field_objectId);
                        sb6.append(", modifyType:");
                        sb6.append(Integer.valueOf(bbVar.f212412b));
                        m2.j(iVar.f320966n, sb6.toString(), null);
                        iVar.f305891i = true;
                        e.f338087a.d(iVar.f305890h.getMediaList());
                        return true;
                    }
                }
                return false;
            }
        };
    }

    @Override // mm2.b
    public IListener l() {
        return this.f320967o;
    }

    @Override // mm2.b
    public y4 m() {
        return fk2.c0.f230224a;
    }

    @Override // mm2.b
    public long n() {
        return this.f320965m.field_localId;
    }

    @Override // mm2.b
    public lm2.g o(boolean z16, boolean z17) {
        e30 draftItem = this.f320965m;
        if (!z16) {
            return z17 ? new c(draftItem, 3) : new c(draftItem, 2);
        }
        qm2.j jVar = qm2.j.f338101a;
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        return ((Boolean) ((o32.g) ((oh5.n) c70.B).getValue()).p()).booleanValue() ? new s(draftItem) : new r(draftItem);
    }

    @Override // mm2.b
    public String p() {
        return this.f320966n;
    }

    @Override // mm2.b
    public void s() {
        dl2.n.f214857a.b(this.f320965m);
    }

    @Override // mm2.b
    public void t() {
        this.f305890h.trackDraftPost("mediaProcess");
    }
}
