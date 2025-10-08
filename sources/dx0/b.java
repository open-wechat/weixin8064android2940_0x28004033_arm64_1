package dx0;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class b implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public static final b f216933d = new b();

    @Override // r11.f
    public final void a(String str, r11.b bVar) {
        m2.j("MicroMsg.MagicNewPlayable.JsApiInsertMiniProgramPlayableView", "onRunningStateChanged appId:" + str + " state:" + bVar, null);
        int i16 = bVar == null ? -1 : a.f216932a[bVar.ordinal()];
        if (i16 == 1) {
            ((ix0.k) ((ix0.i) n0.c(ix0.i.class))).aa();
        } else if (i16 == 2) {
            ((ix0.k) ((ix0.i) n0.c(ix0.i.class))).da();
        } else {
            if (i16 != 3) {
                return;
            }
            ((ix0.k) ((ix0.i) n0.c(ix0.i.class))).sa();
        }
    }
}
