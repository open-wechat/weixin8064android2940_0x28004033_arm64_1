package j14;

import com.tencent.mm.sdk.platformtools.m2;
import i14.z;

/* loaded from: classes10.dex */
public class g implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f276067a;

    public g(z zVar) {
        this.f276067a = zVar;
    }

    @Override // e65.e
    public void a(Object obj) {
        h65.b bVar = (h65.b) obj;
        int iIntValue = ((Integer) bVar.a(0)).intValue();
        String str = (String) bVar.a(1);
        m2.e("MicroMsg.SoterInitManager", "onInterrupt errCode: %d, errMsg: %s", Integer.valueOf(iIntValue), str);
        z zVar = this.f276067a;
        if (zVar != null) {
            zVar.e(iIntValue, str);
        }
        h.b(iIntValue, str);
    }
}
