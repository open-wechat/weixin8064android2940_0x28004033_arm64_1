package f34;

import aa0.q;
import com.tencent.mm.sdk.platformtools.m2;
import g34.e;
import k21.w;
import k21.y;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import rd5.t0;

/* loaded from: classes8.dex */
public final class a extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final String f225774e = "MBJsApiHideDefaultLoading";

    @Override // l23.c0
    public String f() {
        return "hideDefaultLoading";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        q qVar;
        o.g(data, "data");
        m2.j(this.f225774e, "[gameload] hideDefaultLoading", null);
        e eVar = (e) this.f295323a;
        if (eVar != null && (qVar = eVar.B) != null) {
            m2.j("MicroMsg.MagicGameLoadingImpl", "[gameload] hideDefaultLoading", null);
            ((t0) t0.f344539d).D(new w(((y) qVar).f285801a));
        }
        r().invoke(k());
    }
}
