package a93;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class o implements com.tencent.wechat.aff.star.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f1791a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f1792b;

    public o(c cVar, q qVar) {
        this.f1791a = cVar;
        this.f1792b = qVar;
    }

    @Override // com.tencent.wechat.aff.star.a
    public final void complete(boolean z16) {
        MultiTaskInfo multiTaskInfo;
        d93.b bVarJ3;
        m2.j("MicroMsg.MultiTaskAffFsc", "deleteByIdAndTypeAsync result: " + z16, null);
        if (!z16 || (multiTaskInfo = this.f1791a.f1774b) == null || (bVarJ3 = this.f1792b.J3()) == null) {
            return;
        }
        kt4.b bVar = kt4.b.f294022e;
        String field_id = multiTaskInfo.field_id;
        kotlin.jvm.internal.o.f(field_id, "field_id");
        kt4.c cVar = new kt4.c(bVar, field_id, "MicroMsg.MultiTask.MultiTaskLiveStorage");
        cVar.f294028d = multiTaskInfo;
        bVarJ3.C3().notify(cVar);
    }
}
