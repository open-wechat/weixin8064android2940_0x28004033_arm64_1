package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;

/* loaded from: classes7.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f356346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f356347e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356348f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356349g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(kotlin.jvm.internal.h0 h0Var, di5.a aVar, CreatePackageUI createPackageUI, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        super(1);
        this.f356346d = h0Var;
        this.f356347e = aVar;
        this.f356348f = createPackageUI;
        this.f356349g = r3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "auto bind result=" + zBooleanValue + ", device=" + this.f356346d.f292782d, null);
        this.f356347e.invoke();
        if (zBooleanValue) {
            ((rd5.t0) rd5.t0.f344539d).g(new n1(this.f356348f, this.f356346d, this.f356349g));
        } else {
            ue.e.e(new o1(this.f356348f, this.f356349g));
        }
        return oh5.f0.f319900a;
    }
}
