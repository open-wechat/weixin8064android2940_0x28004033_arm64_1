package fo1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import cs.q0;

/* loaded from: classes7.dex */
public class b extends g {

    /* renamed from: g, reason: collision with root package name */
    public rn0.q f232278g;

    /* renamed from: h, reason: collision with root package name */
    public String f232279h;

    @Override // fo1.a
    public String c() {
        return p() != null ? x8.u1(p().f347455n, "") : "";
    }

    @Override // fo1.a
    public String d() {
        return p() != null ? p().f347423f : "";
    }

    @Override // fo1.a
    public long e() {
        if (p() != null) {
            return p().f347447l;
        }
        return 0L;
    }

    @Override // fo1.g, fo1.e
    public String m() {
        if (this.f232279h == null && p() != null && p().f347459o != null && p().f347459o.length() > 0) {
            com.tencent.mm.pluginsdk.model.app.d dVarO0 = ((com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa()).O0(p().f347459o);
            if (dVarO0 != null) {
                this.f232279h = dVarO0.field_fileFullPath;
            }
        }
        String str = this.f232279h;
        return str != null ? str : "";
    }

    public final rn0.q p() {
        if (this.f232278g == null) {
            this.f232278g = rn0.q.u(this.f232274b.j());
        }
        return this.f232278g;
    }
}
