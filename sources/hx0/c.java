package hx0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;

/* loaded from: classes8.dex */
public final class c extends b0 {
    @Override // l23.c0
    public String f() {
        return "postPlayableMessageToMiniProgramLib";
    }

    @Override // l23.b0
    public void s(a0 data) {
        fx0.a aVarD;
        o.g(data, "data");
        String strOptString = data.optString("extra");
        m2.j("MagicNewPlayable.MbJsApiPostPlayableMessageToMiniProgramLib", "extra:" + strOptString, null);
        a aVar = (a) this.f295323a;
        if (aVar != null && (aVarD = aVar.D()) != null) {
            fx0.b[] bVarArr = fx0.b.f233977d;
            o.d(strOptString);
            aVarD.b(3, "", strOptString);
        }
        r().invoke(k());
    }
}
