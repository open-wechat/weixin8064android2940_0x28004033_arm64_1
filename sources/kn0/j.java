package kn0;

/* loaded from: classes13.dex */
public class j implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f291638d;

    public j(s sVar, long j16) {
        this.f291638d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jm0.b bVar = (jm0.b) obj;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 159L, 1L, false);
        bVar.f280957c = new h(this);
        bVar.f280958d = new i(this);
        return null;
    }
}
