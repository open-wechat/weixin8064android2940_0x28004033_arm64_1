package ck1;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class q0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ vf3.f f24529d;

    /* renamed from: e */
    public final /* synthetic */ r0 f24530e;

    public q0(r0 r0Var, vf3.f fVar) {
        this.f24530e = r0Var;
        this.f24529d = fVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f24529d);
        rg0.j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.finder.p0.CTRL_INDEX, this.f24530e.f24540f);
    }
}
