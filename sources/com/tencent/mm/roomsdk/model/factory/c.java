package com.tencent.mm.roomsdk.model.factory;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import tw4.e1;

/* loaded from: classes7.dex */
public class c extends a {

    /* renamed from: f, reason: collision with root package name */
    public n1 f181774f;

    /* renamed from: g, reason: collision with root package name */
    public final u0 f181775g = new b(this);

    public c(boolean z16) {
        this.f181768a = z16;
    }

    @Override // com.tencent.mm.roomsdk.model.factory.a
    public void a() {
        if (this.f181774f == null) {
            return;
        }
        j1.i();
        j1.n().f345592b.d(this.f181774f);
        j1.i();
        j1.n().f345592b.s(this.f181774f.getType(), this.f181775g);
    }

    @Override // com.tencent.mm.roomsdk.model.factory.a
    public void b() {
        n1 n1Var = this.f181774f;
        if (n1Var == null) {
            return;
        }
        m2.j("MicroMsg.RoomCallbackFactory", "request scene %s", n1Var);
        if (this.f181772e != null || this.f181769b != null || this.f181770c != null || this.f181771d != null) {
            j1.i();
            j1.n().f345592b.a(this.f181774f.getType(), this.f181775g);
        }
        j1.i();
        j1.n().f345592b.g(this.f181774f);
    }

    @Override // com.tencent.mm.roomsdk.model.factory.a
    public void c(Context context, String str, String str2, boolean z16, boolean z17, DialogInterface.OnCancelListener onCancelListener) {
        if (this.f181774f == null) {
            return;
        }
        this.f181772e = e1.P(context, str, str2, z16, z17, onCancelListener);
        b();
    }
}
