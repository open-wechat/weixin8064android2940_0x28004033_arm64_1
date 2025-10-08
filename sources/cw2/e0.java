package cw2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ci;
import com.tencent.mm.ui.di;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes7.dex */
public final class e0 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f206485a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f206486b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o3 f206487c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f206488d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f206489e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f206490f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ dw2.c0 f206491g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f206492h;

    public e0(j jVar, zc1.e0 e0Var, o3 o3Var, zc1.e0 e0Var2, zc1.e0 e0Var3, m0 m0Var, dw2.c0 c0Var, int i16) {
        this.f206485a = jVar;
        this.f206486b = e0Var;
        this.f206487c = o3Var;
        this.f206488d = e0Var2;
        this.f206489e = e0Var3;
        this.f206490f = m0Var;
        this.f206491g = c0Var;
        this.f206492h = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        boolean z16;
        j jVar = this.f206485a;
        if (jVar != null) {
            Object value = this.f206486b.f443487a;
            kotlin.jvm.internal.o.f(value, "value");
            di diVar = (di) jVar;
            diVar.f195410a.runOnUiThread(new ci(diVar, ((Boolean) value).booleanValue()));
        }
        this.f206487c.z();
        zc1.e0 e0Var = this.f206488d;
        if (e0Var != null) {
            Object value2 = e0Var.f443487a;
            kotlin.jvm.internal.o.f(value2, "value");
            if (((Boolean) value2).booleanValue()) {
                Object value3 = this.f206489e.f443487a;
                kotlin.jvm.internal.o.f(value3, "value");
                z16 = ((Boolean) value3).booleanValue();
            }
            this.f206490f.Ka(7, 4L, ((ow2.e) this.f206491g).D0(), ((ow2.e) this.f206491g).y0(), ((ow2.e) this.f206491g).E0(), Boolean.valueOf(z16), Integer.valueOf(this.f206492h), (Boolean) this.f206488d.f443487a);
        }
        m2.e("GameLife.PluginGameLife", "setBlackListAssociateWithWAGame addBlackList isAssociateWithWAGame null hideDialog", null);
        this.f206490f.Ka(7, 4L, ((ow2.e) this.f206491g).D0(), ((ow2.e) this.f206491g).y0(), ((ow2.e) this.f206491g).E0(), Boolean.valueOf(z16), Integer.valueOf(this.f206492h), (Boolean) this.f206488d.f443487a);
    }
}
