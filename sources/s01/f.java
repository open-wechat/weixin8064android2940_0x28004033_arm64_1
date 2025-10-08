package s01;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mars.Mars;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.ur.ProfileConfigCpp;
import com.tencent.wechat.aff.AffBizGlobalOnLoader;
import com.tencent.wechat.aff.IlinkAuthKeeper;
import iw1.e0;
import my2.v;
import oh5.u;
import rg0.j1;
import urgen.ur_C563.UR_3275;
import urgen.ur_C563.UR_FD5D;

@cv4.b(dependencies = {y20.r.class})
/* loaded from: classes14.dex */
public final class f extends w implements y20.i {

    /* renamed from: e */
    public boolean f351310e;

    /* renamed from: d */
    public final String f351309d = "MicroMsg.AffBizFeatureService:" + hashCode();

    /* renamed from: f */
    public final oh5.g f351311f = oh5.h.a(b.f351305d);

    /* renamed from: g */
    public final oh5.g f351312g = oh5.h.a(e.f351308d);

    public synchronized void aa() {
        if (this.f351310e) {
            return;
        }
        this.f351310e = true;
        ((v) ((y20.r) n0.c(y20.r.class))).sa();
        boolean zBooleanValue = ((Boolean) ((oh5.n) this.f351312g).getValue()).booleanValue();
        ((a) ((oh5.n) this.f351311f).getValue()).getClass();
        UR_FD5D.UR_5191(zBooleanValue);
        if (((Boolean) ((oh5.n) this.f351312g).getValue()).booleanValue()) {
            IlinkAuthKeeper.getInstance().initialize("wechat", 0, 0);
        } else {
            IlinkAuthKeeper.getInstance().initialize("wechat", 2, 0);
        }
        IlinkAuthKeeper.getInstance().subscribeRequireAuthCodeEvent("AffBizFeatureService-RACE", d.f351307a);
        AffBizGlobalOnLoader.getInstance().onLoader();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        m2.j(this.f351309d, "onAccountInitialized " + ((Object) u.a(j1.b().h())), null);
        ProfileConfigCpp.Companion companion = ProfileConfigCpp.INSTANCE;
        String strIa = ((oy1.e) ((e0) n0.c(e0.class))).Ia("clicfg_ur_profile_record_count", null);
        ProfileConfigCpp.Companion.setReportConfig$default(companion, strIa == null ? 0 : Integer.parseInt(strIa), 0, 0, 0, 0, 30, null);
        companion.setReportFunc(m.f351320d);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        m2.j(this.f351309d, "onAccountReleased " + ((Object) u.a(j1.b().h())), null);
        ProfileConfigCpp.INSTANCE.report();
        int i16 = u01.c.f368708d;
        BaseObjectDef baseObjectDefUR_FC0E = UR_3275.UR_FC0E();
        kotlin.jvm.internal.o.e(baseObjectDefUR_FC0E, "null cannot be cast to non-null type com.tencent.mm.plugin.aff_biz.ur.AffContextManager");
        UR_3275.UR_7942(((u01.c) ((u01.a) baseObjectDefUR_FC0E)).getCppPointer(), j1.b().h());
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        m2.j(this.f351309d, "onCreate", null);
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("mmskia");
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("zidl2");
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("aff_biz");
        Mars.loadDependentLibrariesAll();
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("ilink_network");
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("ilink2");
        s.f351324a.a();
        ((v) n0.c(v.class)).sa();
        aa();
    }
}
