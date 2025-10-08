package o33;

import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.plugin.magicbrush.texture.IPCMBExternalInputData;
import com.tencent.mm.sdk.platformtools.z9;
import gl.d4;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.x;

/* loaded from: classes8.dex */
public final class j extends b0 {
    @Override // l23.c0
    public String f() {
        return "unRegisterExternalTexture";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        int iOptInt = data.optInt(d4.COL_ID);
        String strOptString = data.optString("type");
        af0.c.b("MicroMsg.MBJsApiUnRegisterExternalTexture", "unRegisterExternalTexture id: " + iOptInt + ", type: " + strOptString, new Object[0]);
        if (o.b(strOptString, "finder-live")) {
            l.a(z9.f182649a, new IPCMBExternalInputData(a43.l.f956f, iOptInt, null, null, 8, null), b.class, new i(this));
            return;
        }
        af0.c.a("MicroMsg.MBJsApiUnRegisterExternalTexture", "type invalid, unRegisterExternalTexture failed, id: " + iOptInt, new Object[0]);
        r().invoke(j(x.f295370d, "type invalid"));
    }
}
