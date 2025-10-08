package jx4;

import android.app.Activity;
import android.content.Intent;
import bs.x;
import bv4.n0;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import dj.w;
import ej.m;
import ej.n;
import ej.o;

/* loaded from: classes6.dex */
public final class d implements l3 {

    /* renamed from: a */
    public final /* synthetic */ o3 f284586a;

    /* renamed from: b */
    public final /* synthetic */ qx4.c f284587b;

    /* renamed from: c */
    public final /* synthetic */ m f284588c;

    /* renamed from: d */
    public final /* synthetic */ Activity f284589d;

    /* renamed from: e */
    public final /* synthetic */ j f284590e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f284591f;

    /* renamed from: g */
    public final /* synthetic */ d3 f284592g;

    public d(o3 o3Var, qx4.c cVar, m mVar, Activity activity, j jVar, di5.a aVar, d3 d3Var) {
        this.f284586a = o3Var;
        this.f284587b = cVar;
        this.f284588c = mVar;
        this.f284589d = activity;
        this.f284590e = jVar;
        this.f284591f = aVar;
        this.f284592g = d3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        this.f284586a.z();
        ((x60.g) ((x) n0.c(x.class))).getClass();
        z60.i.f442042a.c(8);
        Intent intentA = px4.f.f331801a.a(this.f284587b);
        String str = this.f284588c.f221725a;
        ((w) ((ej.i) n0.c(ej.i.class))).fa(str, new o(n.f221735f, intentA, this.f284589d), new c(this.f284590e, this.f284591f, this.f284592g));
    }
}
