package cw2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ci;
import com.tencent.mm.ui.di;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes7.dex */
public final class h0 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o3 f206511a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f206512b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f206513c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f206514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f206515e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f206516f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ dw2.c0 f206517g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f206518h;

    public h0(o3 o3Var, j jVar, zc1.e0 e0Var, zc1.e0 e0Var2, zc1.e0 e0Var3, m0 m0Var, dw2.c0 c0Var, int i16) {
        this.f206511a = o3Var;
        this.f206512b = jVar;
        this.f206513c = e0Var;
        this.f206514d = e0Var2;
        this.f206515e = e0Var3;
        this.f206516f = m0Var;
        this.f206517g = c0Var;
        this.f206518h = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        boolean z16;
        this.f206511a.z();
        j jVar = this.f206512b;
        if (jVar != null) {
            Object value = this.f206513c.f443487a;
            kotlin.jvm.internal.o.f(value, "value");
            di diVar = (di) jVar;
            diVar.f195410a.runOnUiThread(new ci(diVar, ((Boolean) value).booleanValue()));
        }
        zc1.e0 e0Var = this.f206514d;
        if (e0Var != null) {
            Object value2 = e0Var.f443487a;
            kotlin.jvm.internal.o.f(value2, "value");
            if (((Boolean) value2).booleanValue()) {
                Object value3 = this.f206515e.f443487a;
                kotlin.jvm.internal.o.f(value3, "value");
                z16 = ((Boolean) value3).booleanValue();
            }
            this.f206516f.Ka(6, 4L, ((ow2.e) this.f206517g).D0(), ((ow2.e) this.f206517g).y0(), ((ow2.e) this.f206517g).E0(), Boolean.valueOf(z16), Integer.valueOf(this.f206518h), (Boolean) this.f206514d.f443487a);
        }
        m2.e("GameLife.PluginGameLife", "setBlackListAssociateWithWAGame addBlackList isAssociateWithWAGame null hideDialog", null);
        this.f206516f.Ka(6, 4L, ((ow2.e) this.f206517g).D0(), ((ow2.e) this.f206517g).y0(), ((ow2.e) this.f206517g).E0(), Boolean.valueOf(z16), Integer.valueOf(this.f206518h), (Boolean) this.f206514d.f443487a);
    }
}
