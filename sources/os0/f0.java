package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;

/* loaded from: classes6.dex */
public final class f0 implements wr0.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f321863a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321864b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k0 f321865c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f321866d;

    public f0(kotlin.jvm.internal.e0 e0Var, MaasSdkUIC maasSdkUIC, k0 k0Var, String str) {
        this.f321863a = e0Var;
        this.f321864b = maasSdkUIC;
        this.f321865c = k0Var;
        this.f321866d = str;
    }

    @Override // wr0.o
    public void a(int i16) {
        kotlin.jvm.internal.e0 e0Var = this.f321863a;
        e0Var.f292774d += 0.25f / this.f321864b.f65692v.size();
        if (e0Var.f292774d > 0.75f) {
            e0Var.f292774d = 0.75f;
        }
        ls0.e eVar = this.f321865c.f321927a;
        if (eVar != null) {
            ((xs0.w1) eVar).a(this.f321866d, e0Var.f292774d);
        }
    }

    @Override // wr0.o
    public void b() {
        kotlin.jvm.internal.e0 e0Var = this.f321863a;
        e0Var.f292774d += 0.25f / this.f321864b.f65692v.size();
        if (e0Var.f292774d > 0.5f) {
            e0Var.f292774d = 0.5f;
        }
        ls0.e eVar = this.f321865c.f321927a;
        if (eVar != null) {
            ((xs0.w1) eVar).a(this.f321866d, e0Var.f292774d);
        }
    }

    @Override // wr0.o
    public void c(int i16) {
        kotlin.jvm.internal.e0 e0Var = this.f321863a;
        e0Var.f292774d += 0.25f / this.f321864b.f65692v.size();
        if (e0Var.f292774d > 0.25f) {
            e0Var.f292774d = 0.25f;
        }
        ls0.e eVar = this.f321865c.f321927a;
        if (eVar != null) {
            ((xs0.w1) eVar).a(this.f321866d, e0Var.f292774d);
        }
    }

    @Override // wr0.o
    public void d(int i16) {
    }
}
