package y51;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a implements d4 {

    /* renamed from: d */
    public final /* synthetic */ i f430009d;

    public a(i iVar) {
        this.f430009d = iVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        i iVar = this.f430009d;
        m2.j("MicroMsg.HCEActivityMgr", "loop check NFC switch currentCount: %d", Integer.valueOf(iVar.f430019a));
        int i16 = iVar.f430019a + 1;
        iVar.f430019a = i16;
        if (i16 > 10) {
            m2.j("MicroMsg.HCEActivityMgr", "loop check count exceed max limit: %d", 10);
            iVar.d();
            iVar.c();
            return false;
        }
        if (!b61.d.c()) {
            return true;
        }
        m2.j("MicroMsg.HCEActivityMgr", "loopCheck NFC switch is opened, and cancel task", null);
        iVar.d();
        iVar.b(true);
        return false;
    }
}
