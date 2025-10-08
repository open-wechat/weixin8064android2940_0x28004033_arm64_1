package com.tencent.mm.app.plugin;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.app.plugin.URISpanHandlerSet;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.concurrent.atomic.AtomicBoolean;
import rg0.j1;
import tw4.e1;
import wq4.zk5;

/* loaded from: classes7.dex */
public class e implements u0 {

    /* renamed from: d */
    public final d f51050d;

    /* renamed from: e */
    public final Context f51051e;

    /* renamed from: g */
    public boolean f51053g;

    /* renamed from: h */
    public final int f51054h;

    /* renamed from: i */
    public final String f51055i;

    /* renamed from: m */
    public Runnable f51056m;

    /* renamed from: n */
    public Runnable f51057n;

    /* renamed from: p */
    public final Bundle f51059p;

    /* renamed from: o */
    public final AtomicBoolean f51058o = new AtomicBoolean(false);

    /* renamed from: f */
    public r3 f51052f = null;

    public e(Context context, int i16, String str, Bundle bundle, d dVar) {
        this.f51051e = context;
        this.f51050d = dVar;
        this.f51054h = i16;
        this.f51055i = str;
        this.f51059p = bundle;
    }

    public final void a(boolean z16, zk5 zk5Var) {
        d dVar = this.f51050d;
        if (dVar != null) {
            q qVar = (q) dVar;
            qVar.getClass();
            m2.j("MicroMsg.URISpanHandler", "finishCheckTag", null);
            if (zk5Var == null) {
                m2.j("MicroMsg.URISpanHandler", "handleSpanClick, response is null", null);
                return;
            }
            s sVar = qVar.f51083e;
            Context context = this.f51051e;
            sVar.f51088g = context;
            sVar.f51087f.f50999a = context;
            sVar.f51085d.put(qVar.f51079a.e(), zk5Var);
            qVar.f51083e.f(zk5Var, (URISpanHandlerSet.TopicSpanHandler) qVar.f51080b, qVar.f51081c, qVar.f51079a, qVar.f51082d);
            sVar.f51086e = null;
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof bk.a) || n1Var.getType() != 4790) {
            m2.s("MicroMsg.AddContact", "not expected scene,  type = " + n1Var.getType(), null);
            return;
        }
        if (this.f51053g) {
            Runnable runnable = this.f51057n;
            if (runnable != null) {
                x3.l(runnable);
            }
            r3 r3Var = this.f51052f;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f51052f = null;
            }
        }
        x3.l(this.f51056m);
        j1.n().f345592b.s(4790, this);
        if (i16 != 0 || i17 != 0) {
            if (!x8.K0(str)) {
                e1.r(this.f51051e, str, "");
            }
            a(false, null);
        } else {
            zk5 zk5Var = (zk5) ((bk.a) n1Var).f16561e.f66621b.f66604a;
            m2.j("MicroMsg.AddContact", "[dealSuccess] disablePopups = " + zk5Var.f416141p, null);
            a(true, zk5Var);
        }
    }
}
