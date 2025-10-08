package jc3;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.newtips.model.p;
import com.tencent.mm.plugin.newtips.model.s;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public class i extends w {

    /* renamed from: d, reason: collision with root package name */
    public p f279126d = null;

    /* renamed from: e, reason: collision with root package name */
    public nc3.a f279127e = null;

    /* renamed from: f, reason: collision with root package name */
    public nc3.b f279128f = null;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.plugin.newtips.model.e f279129g = null;

    /* renamed from: h, reason: collision with root package name */
    public final s f279130h = new s();

    public static nc3.a aa() {
        j1.b().c();
        if (ma().f279127e == null) {
            i iVarMa = ma();
            j1.i();
            iVarMa.f279127e = new nc3.a(j1.u().f345459f);
        }
        return ma().f279127e;
    }

    public static com.tencent.mm.plugin.newtips.model.e da() {
        j1.b().c();
        if (ma().f279129g == null) {
            ma().f279129g = new com.tencent.mm.plugin.newtips.model.e();
        }
        return ma().f279129g;
    }

    public static nc3.b fa() {
        j1.b().c();
        if (ma().f279128f == null) {
            i iVarMa = ma();
            j1.i();
            iVarMa.f279128f = new nc3.b(j1.u().f345459f);
        }
        return ma().f279128f;
    }

    public static p ga() {
        j1.b().c();
        if (ma().f279126d == null) {
            ma().f279126d = new p();
        }
        return ma().f279126d;
    }

    public static i ma() {
        return (i) n0.c(i.class);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        ga().h(1, 1, 1, "", "me_setting_general_plugin");
        m2.j("MicroMsg.NewTips.NewTipsManager", "dancy register dynamic newtips, tipsId:%s, path:%s", 1, "me_setting_general_plugin");
    }
}
