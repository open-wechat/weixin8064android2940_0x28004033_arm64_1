package j14;

import com.tencent.mm.sdk.platformtools.m2;
import i14.z;

/* loaded from: classes10.dex */
public class f implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f276065a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f276066b;

    public f(long j16, z zVar) {
        this.f276065a = j16;
        this.f276066b = zVar;
    }

    @Override // e65.f
    public void a(Object obj) {
        m2.j("MicroMsg.SoterInitManager", "onTerminate", null);
        m2.j("MicroMsg.SoterInitManager", "init takes %d ms", Long.valueOf(System.currentTimeMillis() - this.f276065a));
        z zVar = this.f276066b;
        if (zVar != null) {
            zVar.e(0, "");
        }
        h.b(0, "");
    }
}
