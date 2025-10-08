package a95;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class l implements s {

    /* renamed from: a */
    public final /* synthetic */ r f1879a;

    public l(r rVar) {
        this.f1879a = rVar;
    }

    public void a(int i16, int i17, int i18, int i19) {
        if (i17 == 0 || i18 == 0) {
            m2.e("MicroMsg.VoIPMPRenderController", "updateMemberSize, new size is zero", null);
            return;
        }
        r rVar = this.f1879a;
        i iVar = rVar.f1922a;
        if (iVar == null) {
            m2.e("MicroMsg.VoIPMPRenderController", "textureManager is null", null);
            rVar.f1937p.put(i16, new d(i16, i17, i18, i19));
        } else if (iVar != null) {
            iVar.b(i16, i17, i18, i19);
        }
    }
}
