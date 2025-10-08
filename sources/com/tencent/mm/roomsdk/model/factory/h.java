package com.tencent.mm.roomsdk.model.factory;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.x;
import com.tencent.mm.sdk.platformtools.m2;
import lv0.k;
import rg0.j1;
import tw4.e1;

/* loaded from: classes7.dex */
public class h extends a implements s80.f {

    /* renamed from: f, reason: collision with root package name */
    public k f181784f;

    /* renamed from: g, reason: collision with root package name */
    public final u0 f181785g = new g(this);

    public h(boolean z16) {
        this.f181768a = z16;
    }

    @Override // com.tencent.mm.roomsdk.model.factory.a
    public void a() {
        if (this.f181784f == null) {
            return;
        }
        j1.i();
        j1.n().f345592b.d(this.f181784f);
        j1.i();
        s1 s1Var = j1.n().f345592b;
        this.f181784f.getClass();
        s1Var.s(x.CTRL_INDEX, this.f181785g);
    }

    @Override // com.tencent.mm.roomsdk.model.factory.a
    public void b() {
        k kVar = this.f181784f;
        if (kVar == null) {
            return;
        }
        m2.j("MicroMsg.RoomCallbackFactory", "request scene %s", kVar);
        if (this.f181772e != null || this.f181769b != null || this.f181770c != null || this.f181771d != null) {
            j1.i();
            s1 s1Var = j1.n().f345592b;
            this.f181784f.getClass();
            s1Var.a(x.CTRL_INDEX, this.f181785g);
        }
        j1.i();
        j1.n().f345592b.g(this.f181784f);
    }

    @Override // com.tencent.mm.roomsdk.model.factory.a
    public void c(Context context, String str, String str2, boolean z16, boolean z17, DialogInterface.OnCancelListener onCancelListener) {
        if (this.f181784f == null) {
            return;
        }
        this.f181772e = e1.P(context, str, str2, z16, z17, onCancelListener);
        b();
    }
}
