package xa3;

import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final d a() {
        d dVar = new d(d.f421879g + ".mp4", com.tencent.mm.plugin.appbrand.jsapi.offlinevoice.b.CTRL_INDEX, 1080, 5000L, null, 16, null);
        if (w6.k(dVar.a())) {
            d.f421879g++;
            return dVar;
        }
        d.f421879g = 1;
        return new d(d.f421879g + ".mp4", com.tencent.mm.plugin.appbrand.jsapi.offlinevoice.b.CTRL_INDEX, 1080, 5000L, null, 16, null);
    }
}
