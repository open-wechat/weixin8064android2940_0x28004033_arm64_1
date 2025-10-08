package s64;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes14.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f352296d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352297e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f352298f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f352299g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CdnLogic.VideoInfo f352300h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r rVar, String str, int i16, int i17, CdnLogic.VideoInfo videoInfo) {
        super(0);
        this.f352296d = rVar;
        this.f352297e = str;
        this.f352298f = i16;
        this.f352299g = i17;
        this.f352300h = videoInfo;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = this.f352296d;
        dm.n nVar = (dm.n) rVar.f352323a.get(this.f352297e);
        if (nVar != null) {
            String str = this.f352297e;
            CdnLogic.VideoInfo videoInfo = this.f352300h;
            int i16 = this.f352298f;
            long j16 = i16;
            nVar.N1 = j16;
            dm.m mVar = nVar.T1;
            if (mVar != null) {
                r.a(rVar);
                StringBuilder sb6 = new StringBuilder("callback by CdnTaskController onMoovReady mediaId:");
                sb6.append(str);
                sb6.append(" offset:");
                sb6.append(i16);
                sb6.append(" length:");
                int i17 = this.f352299g;
                sb6.append(i17);
                m2.j("MicroMsg.TP.CdnTaskController", sb6.toString(), null);
                mVar.onMoovReady(str, j16, i17, videoInfo);
            }
        }
        return f0.f319900a;
    }
}
