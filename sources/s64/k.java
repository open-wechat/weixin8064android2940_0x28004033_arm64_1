package s64;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes14.dex */
public final class k implements xv.v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f352301d;

    public k(r rVar) {
        this.f352301d = rVar;
    }

    @Override // xv.v
    public int a(String str, int i16, int i17) {
        r.a(this.f352301d);
        return 0;
    }

    @Override // xv.v
    public int b(String str, int i16, int i17) {
        r rVar = this.f352301d;
        r.a(rVar);
        if (str == null || !rVar.f352323a.containsKey(str)) {
            return 0;
        }
        ah0.v.N("MicroMsg.Cdn.ThreadName", new h(rVar, str, i16, i17));
        return 1;
    }

    @Override // xv.v
    public int c(String str, int i16, int i17, CdnLogic.VideoInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        r rVar = this.f352301d;
        r.a(rVar);
        if (str == null || !rVar.f352323a.containsKey(str)) {
            return 0;
        }
        ah0.v.N("MicroMsg.Cdn.ThreadName", new j(rVar, str, i16, i17, info));
        return 1;
    }

    @Override // xv.v
    public int onM3U8Ready(String str, String str2) {
        r rVar = this.f352301d;
        r.a(rVar);
        if (str == null || !rVar.f352323a.containsKey(str)) {
            return 0;
        }
        ah0.v.N("MicroMsg.Cdn.ThreadName", new i(rVar, str, str2));
        return 1;
    }

    @Override // xv.v
    public int x(String str, dm.f fVar, dm.g gVar) {
        r rVar = this.f352301d;
        r.a(rVar);
        if (str == null || !rVar.f352323a.containsKey(str)) {
            return 0;
        }
        ah0.v.N("MicroMsg.Cdn.ThreadName", new g(rVar, str, fVar, gVar, str));
        return 1;
    }
}
