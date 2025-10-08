package wb2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.jvm.internal.o;
import oh5.n;
import org.json.JSONException;
import wq4.a62;
import xb2.p;

/* loaded from: classes3.dex */
public final class d extends g {

    /* renamed from: e */
    public final oh5.g f390316e;

    /* renamed from: f */
    public p f390317f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a plugin, a62 guideData) {
        super(plugin, guideData);
        o.g(plugin, "plugin");
        o.g(guideData, "guideData");
        this.f390316e = oh5.h.a(c.f390315d);
    }

    @Override // wb2.g
    public boolean a() {
        boolean z16 = ((r4) ((n) this.f390316e).getValue()).getInt("live_close_square_guide_forbid_tips", 0) == 1;
        m2.j(this.f390322d, "checkGuideShow hadForbid: " + z16, null);
        return !z16;
    }

    @Override // wb2.g
    public String e() {
        return "GoSquareGuide";
    }

    @Override // wb2.g
    public boolean f() {
        p pVar = this.f390317f;
        return (pVar == null || pVar.x()) ? false : true;
    }

    @Override // wb2.g
    public void h() {
        this.f390317f = new p(this.f390319a, this.f390320b);
    }

    @Override // wb2.g
    public void i() throws JSONException {
        p pVar = this.f390317f;
        if (pVar != null) {
            pVar.u();
        }
    }

    @Override // wb2.g
    public void k() {
        super.k();
        p pVar = this.f390317f;
        if (pVar != null) {
            pVar.y(true);
        }
    }

    @Override // wb2.g
    public void l() {
        this.f390317f = null;
    }
}
