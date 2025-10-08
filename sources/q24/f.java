package q24;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class f implements d4 {

    /* renamed from: d */
    public final /* synthetic */ g f332682d;

    public f(g gVar) {
        this.f332682d = gVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        String str;
        g gVar = this.f332682d;
        q qVarC = r.c(gVar.f332685f);
        String str2 = gVar.f332685f;
        if (qVarC != null) {
            int i16 = qVarC.field_status;
            if ((i16 > 1 && i16 <= 3) || i16 == 8) {
                if (3 == i16 || 8 == i16) {
                    str = "doScene failed";
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if ((jCurrentTimeMillis / 1000) - qVarC.field_lastmodifytime > 30) {
                        m2.e("MicroMsg.NetSceneUploadVoiceRemind", "Error ModifyTime in Read file:" + str2, null);
                        gVar.f332687h = eo.k.a() + 10000;
                        gVar.f332683d.onSceneEnd(3, -1, "doScene failed", gVar);
                        return false;
                    }
                    str = "doScene failed";
                    if (jCurrentTimeMillis - gVar.f332686g < 2000 || r.d(str2).b(qVarC.field_offset, 6000).f332693b < 2000) {
                        return true;
                    }
                }
                if (gVar.doScene(gVar.dispatcher(), gVar.f332683d) != -1) {
                    return false;
                }
                gVar.f332687h = eo.k.a() + 10000;
                gVar.f332683d.onSceneEnd(3, -1, str, gVar);
                return false;
            }
        }
        m2.e("MicroMsg.NetSceneUploadVoiceRemind", "Get info Failed file:" + str2, null);
        gVar.f332687h = eo.k.a() + 10000;
        gVar.f332683d.onSceneEnd(3, -1, "doScene failed", gVar);
        return false;
    }
}
