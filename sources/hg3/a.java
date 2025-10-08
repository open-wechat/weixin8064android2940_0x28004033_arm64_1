package hg3;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import sf2.j5;
import wq4.d95;

/* loaded from: classes8.dex */
public final class a implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final d95 f261464d;

    /* renamed from: e, reason: collision with root package name */
    public final ng3.b f261465e;

    /* renamed from: f, reason: collision with root package name */
    public final String f261466f;

    public a(d95 info, ng3.b baseReportInfo) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(baseReportInfo, "baseReportInfo");
        this.f261464d = info;
        this.f261465e = baseReportInfo;
        this.f261466f = "MicroMsg.BizFollowMoreItemData";
    }

    public final lf0.g a() {
        lf0.g gVar = new lf0.g();
        ng3.b bVar = this.f261465e;
        gVar.h("BizUin", bVar.f311144a);
        gVar.o("Scene", bVar.f311145b);
        gVar.o("subscene", 1);
        d95 d95Var = this.f261464d;
        gVar.h("RecReason", d95Var.f397239e);
        gVar.o("Rec_BizUin", d95Var.f397238d.f415803h);
        gVar.h("RecInfo", d95Var.f397240f);
        gVar.h("sessionid_", bVar.f311146c);
        gVar.o("log_id", 25574);
        return gVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (obj instanceof a) {
            return kotlin.jvm.internal.o.i(this.f261464d.f397238d.f415800e.hashCode(), ((a) obj).f261464d.f397238d.f415800e.hashCode());
        }
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f261464d.f397238d.f415800e.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
