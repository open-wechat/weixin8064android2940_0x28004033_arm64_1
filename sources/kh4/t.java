package kh4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import gl.d4;

/* loaded from: classes6.dex */
public final class t implements com.tencent.mm.plugin.appbrand.jsruntime.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f289548a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f289549b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f289550c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.r f289551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f289552e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f289553f;

    public t(String str, h0 h0Var, w wVar, com.tencent.mm.plugin.appbrand.jsruntime.r rVar, String str2, String str3) {
        this.f289548a = str;
        this.f289549b = h0Var;
        this.f289550c = wVar;
        this.f289551d = rVar;
        this.f289552e = str2;
        this.f289553f = str3;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.s
    public final void a(String str, String str2) {
        w0 t0Var;
        n nVar = w.f289556y;
        m2.e("MicroMsg.WebJsEngine", "JsException[" + this.f289548a + "]:" + str + '\n' + str2, null);
        a0 a0Var = new a0();
        h0 h0Var = this.f289549b;
        h0Var.a(a0Var);
        w wVar = this.f289550c;
        x0 x0Var = ((lh4.y) wVar).F;
        int iOrdinal = h0Var.f289525b.ordinal();
        String str3 = this.f289553f;
        String name = this.f289552e;
        if (iOrdinal == 0) {
            t0Var = new t0();
            String str4 = str + '\t' + str2;
            ql3.f.INSTANCE.c(20821, str3, name, str4 != null ? wk5.i0.s(str4, ',', '.', false, 4, null) : null);
        } else if (iOrdinal == 1) {
            t0Var = new n0();
            String str5 = str + '\t' + str2;
            ql3.f.INSTANCE.c(20821, str3, name, str5 != null ? wk5.i0.s(str5, ',', '.', false, 4, null) : null);
        } else if (iOrdinal != 2) {
            t0Var = new j0();
        } else {
            t0Var = new j0();
            String str6 = str + '\t' + str2;
            ql3.f.INSTANCE.c(20821, str3, name, str6 != null ? wk5.i0.s(str6, ',', '.', false, 4, null) : null);
        }
        x0Var.a(t0Var);
        int iO = this.f289551d.o();
        wVar.getClass();
        kotlin.jvm.internal.o.g(name, "name");
        lf0.g gVar = new lf0.g();
        gVar.o(d4.COL_ID, iO);
        gVar.h(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, name);
        gVar.h(StateEvent.Name.MESSAGE, str);
        gVar.h("stackTrace", str2);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        jh4.c.v(wVar, "error", string, null, 4, null);
    }
}
