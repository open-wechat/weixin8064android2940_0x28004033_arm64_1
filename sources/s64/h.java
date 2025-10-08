package s64;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes14.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f352289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352290e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f352291f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f352292g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(r rVar, String str, int i16, int i17) {
        super(0);
        this.f352289d = rVar;
        this.f352290e = str;
        this.f352291f = i16;
        this.f352292g = i17;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = this.f352289d;
        dm.n nVar = (dm.n) rVar.f352323a.get(this.f352290e);
        if (nVar != null) {
            String str = this.f352290e;
            int i16 = this.f352291f;
            long j16 = i16;
            nVar.N1 = j16;
            dm.m mVar = nVar.T1;
            if (mVar != null) {
                r.a(rVar);
                StringBuilder sb6 = new StringBuilder("callback by CdnTaskController onDataAvailable mediaId:");
                sb6.append(str);
                sb6.append(" offset:");
                sb6.append(i16);
                sb6.append(" length:");
                int i17 = this.f352292g;
                sb6.append(i17);
                sb6.append(" callback:");
                sb6.append(mVar.hashCode());
                m2.j("MicroMsg.TP.CdnTaskController", sb6.toString(), null);
                long j17 = i17;
                mVar.onDataAvailable(str, j16, j17);
                s.b(rVar.f352327e, str, j16 + j17, -1L);
            }
        }
        return f0.f319900a;
    }
}
