package l03;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class k implements com.tencent.mm.plugin.appbrand.media.record.k {

    /* renamed from: a */
    public final /* synthetic */ v f295025a;

    public k(v vVar) {
        this.f295025a = vVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.media.record.k
    public void a() {
        v vVar = this.f295025a;
        if (vVar.f295063v) {
            m2.j("MicroMsg.LiteAppRecordMgr", "is interrupting", null);
        } else {
            vVar.f295063v = true;
            m2.j("MicroMsg.LiteAppRecordMgr", "onInterruptionBegin", null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.media.record.k
    public void b() {
        v vVar = this.f295025a;
        if (!vVar.f295063v) {
            m2.j("MicroMsg.LiteAppRecordMgr", "not call onInterruptionEnd", null);
        } else {
            vVar.f295063v = false;
            m2.j("MicroMsg.LiteAppRecordMgr", "onInterruptionEnd", null);
        }
    }
}
