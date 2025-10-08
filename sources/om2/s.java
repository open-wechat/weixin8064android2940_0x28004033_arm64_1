package om2;

import com.tencent.mm.autogen.events.FinderDraftModifyEvent;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.finder.upload.postlogic.draftstage.FinderDraftUploadStageNew$draftModifyListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.bb;
import fk2.y4;
import kotlin.jvm.internal.o;
import om2.s;
import qm2.j;

/* loaded from: classes13.dex */
public final class s extends mm2.e {

    /* renamed from: v, reason: collision with root package name */
    public final e30 f320999v;

    /* renamed from: w, reason: collision with root package name */
    public final String f321000w;

    /* renamed from: x, reason: collision with root package name */
    public lm2.g f321001x;

    /* renamed from: y, reason: collision with root package name */
    public final FinderDraftUploadStageNew$draftModifyListener$1 f321002y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.upload.postlogic.draftstage.FinderDraftUploadStageNew$draftModifyListener$1] */
    public s(e30 draftItem) {
        super(draftItem.y0(), "draft_" + draftItem.field_localId);
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        this.f320999v = draftItem;
        this.f321000w = "LogPost.FinderDraftUploadStageNew";
        this.f321001x = m();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f321002y = new IListener<FinderDraftModifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.draftstage.FinderDraftUploadStageNew$draftModifyListener$1
            {
                this.__eventId = -881666027;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderDraftModifyEvent event = (FinderDraftModifyEvent) iEvent;
                o.g(event, "event");
                bb bbVar = event.f51617g;
                if (!(bbVar != null && bbVar.f212411a == 0)) {
                    s sVar = this.f122700d;
                    if (bbVar != null && bbVar.f212411a == sVar.f320999v.field_localId) {
                        String str = sVar.f321000w;
                        StringBuilder sb6 = new StringBuilder("draftModifyListener cancel localId:");
                        e30 e30Var = sVar.f320999v;
                        sb6.append(e30Var.field_localId);
                        sb6.append(", ");
                        sb6.append(e30Var.field_objectId);
                        sb6.append(" modifyType:");
                        sb6.append(bbVar != null ? Integer.valueOf(bbVar.f212412b) : null);
                        m2.j(str, sb6.toString(), null);
                        sVar.f305894i = true;
                        j.f338101a.e(sVar.f305893h.getMediaList(), false);
                        sVar.x(sVar.C());
                    }
                }
                return false;
            }
        };
    }

    public lm2.g C() {
        return new c(this.f320999v, 3);
    }

    @Override // mm2.e
    public lm2.g m() {
        return new c(this.f320999v, 2);
    }

    @Override // mm2.e
    public IListener n() {
        return this.f321002y;
    }

    @Override // mm2.e
    public y4 o() {
        return fk2.c0.f230224a;
    }

    @Override // mm2.e
    public lm2.g p() {
        return new l(this.f320999v, this.f305901s);
    }

    @Override // mm2.e
    public lm2.g q() {
        return this.f321001x;
    }

    @Override // mm2.e
    public String r() {
        return this.f321000w;
    }

    @Override // mm2.e
    public void w() {
        dl2.n.f214857a.b(this.f320999v);
    }

    @Override // mm2.e
    public void y(lm2.g gVar) {
        kotlin.jvm.internal.o.g(gVar, "<set-?>");
        this.f321001x = gVar;
    }

    @Override // mm2.e
    public void z() {
        this.f305893h.trackDraftPost("upload");
    }
}
