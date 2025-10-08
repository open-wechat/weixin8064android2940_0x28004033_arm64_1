package jr0;

import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes6.dex */
public final class i4 implements com.tencent.maas.camstudio.q {

    /* renamed from: a, reason: collision with root package name */
    public static final i4 f282635a = new i4();

    @Override // com.tencent.maas.camstudio.q
    public final void onComplete(MJError mJError) {
        if (mJError == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "LoadMaterialAsync complete, materialId: publisher_text_389", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingCorePlugin", "LoadMaterialAsync failed: " + mJError + ", materialId: publisher_text_389", null);
    }
}
