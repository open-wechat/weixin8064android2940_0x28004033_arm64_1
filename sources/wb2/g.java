package wb2;

import com.tencent.mm.plugin.finder.live.model.guide.VisitorGuideLogic$MMKVObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.jvm.internal.o;
import nt0.kc;
import wq4.a62;
import wq4.g21;
import y62.kt;
import zd2.x0;

/* loaded from: classes3.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public final a f390319a;

    /* renamed from: b, reason: collision with root package name */
    public final a62 f390320b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f390321c;

    /* renamed from: d, reason: collision with root package name */
    public final String f390322d;

    public g(a plugin, a62 guideData) {
        o.g(plugin, "plugin");
        o.g(guideData, "guideData");
        this.f390319a = plugin;
        this.f390320b = guideData;
        this.f390321c = oh5.h.a(new f(this));
        VisitorGuideLogic$MMKVObject visitorGuideLogic$MMKVObject = (VisitorGuideLogic$MMKVObject) d().q(b(), VisitorGuideLogic$MMKVObject.class);
        if (visitorGuideLogic$MMKVObject != null) {
            long jC = (kc.c() - visitorGuideLogic$MMKVObject.f105859d) / 1000;
            m2.j(this.f390322d, "checkClear, saveTime: " + Long.valueOf(visitorGuideLogic$MMKVObject.f105859d) + " value: " + Integer.valueOf(visitorGuideLogic$MMKVObject.f105860e) + " offest: " + jC, null);
            if (jC > 86400) {
                d().d();
            }
        }
        this.f390322d = "VisitorCloseGuide_" + e();
    }

    public abstract boolean a();

    public final String b() {
        return "LiveGuide_" + this.f390320b.getInteger(0);
    }

    public final String c() {
        return "LiveGuide_" + this.f390320b.getInteger(0) + '_' + ((x0) ((kt) this.f390319a).b().a(x0.class)).f444317q.getLong(0);
    }

    public final r4 d() {
        return (r4) this.f390321c.getValue();
    }

    public abstract String e();

    public boolean f() {
        return true;
    }

    public final boolean g() {
        boolean z16 = false;
        int i16 = d().getInt(c(), 0);
        String str = "isCurrentLiveHadGuide key: " + c() + " hadGuide: " + i16;
        String str2 = this.f390322d;
        m2.j(str2, str, null);
        if (!(i16 != 0) && a()) {
            VisitorGuideLogic$MMKVObject visitorGuideLogic$MMKVObject = (VisitorGuideLogic$MMKVObject) d().q(b(), VisitorGuideLogic$MMKVObject.class);
            StringBuilder sb6 = new StringBuilder("isGuideCountOver key: ");
            sb6.append(b());
            sb6.append(" count: ");
            sb6.append(visitorGuideLogic$MMKVObject != null ? Integer.valueOf(visitorGuideLogic$MMKVObject.f105860e) : null);
            sb6.append(" dayTimes: ");
            a62 a62Var = this.f390320b;
            sb6.append(a62Var.getInteger(3));
            m2.j(str2, sb6.toString(), null);
            if (!((visitorGuideLogic$MMKVObject != null ? visitorGuideLogic$MMKVObject.f105860e : 0) >= a62Var.getInteger(3))) {
                z16 = true;
            }
        }
        m2.j(str2, "isEnableShow: ret=" + z16, null);
        return z16;
    }

    public void h() {
    }

    public abstract void i();

    public void j(g21 g21Var) {
    }

    public void k() {
        m2.j(this.f390322d, "start preload", null);
    }

    public void l() {
    }
}
