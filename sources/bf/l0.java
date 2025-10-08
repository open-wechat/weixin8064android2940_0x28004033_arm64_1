package bf;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class l0 implements v21.a {
    @Override // v21.a
    public void a(w21.e eVar) {
        if (eVar != null) {
            m2.e("MicroMsg.MediaCastController", "setVolume fail:" + eVar.f388634c, null);
        }
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        m2.j("MicroMsg.MediaCastController", "setVolume success", null);
    }
}
