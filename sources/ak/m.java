package ak;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class m implements d4 {

    /* renamed from: d */
    public final /* synthetic */ n f4045d;

    public m(n nVar) {
        this.f4045d = nVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.j("MicroMsg.ExtSimpleRecord", "Voice record timeout.", null);
        n nVar = this.f4045d;
        nVar.f4049g = true;
        nVar.b();
        return false;
    }
}
