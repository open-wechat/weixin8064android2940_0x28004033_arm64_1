package hx0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;

/* loaded from: classes8.dex */
public final class b extends b0 {
    @Override // l23.c0
    public String f() {
        return "notifyMiniProgramPlayableStatusNew";
    }

    @Override // l23.b0
    public void s(a0 data) {
        a aVar;
        fx0.a aVarD;
        o.g(data, "data");
        boolean zOptBoolean = data.optBoolean("isEnd");
        m2.j("MagicNewPlayable.MbJsApiNotifyMiniProgramPlayableStatusNew", "isEnd:" + zOptBoolean, null);
        if (zOptBoolean && (aVar = (a) this.f295323a) != null && (aVarD = aVar.D()) != null) {
            fx0.b[] bVarArr = fx0.b.f233977d;
            fx0.a.a(aVarD, 0, "", null, 4, null);
        }
        r().invoke(k());
    }
}
