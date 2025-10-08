package l34;

import aa0.w;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import o34.p;

/* loaded from: classes3.dex */
public final class a extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final String f295628e = "MBJsApiPerformLiveAction";

    @Override // l23.c0
    public String f() {
        return "performLiveAction";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        w wVar;
        o.g(data, "data");
        String strOptString = data.optString("action");
        m2.j(this.f295628e, "action:" + strOptString, null);
        o.d(strOptString);
        if (strOptString.length() == 0) {
            r().invoke(h(1, "performLiveAction action null"));
        }
        p pVar = (p) this.f295323a;
        if (pVar != null && (wVar = pVar.B) != null) {
            wVar.a(strOptString, data);
        }
        r().invoke(k());
    }
}
