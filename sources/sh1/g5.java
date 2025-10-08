package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;

/* loaded from: classes3.dex */
public final class g5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356242e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f356243f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f356244g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(com.tencent.mm.ui.widget.dialog.r3 r3Var, SelectPackageUI selectPackageUI, int i16, long j16) {
        super(2);
        this.f356241d = r3Var;
        this.f356242e = selectPackageUI;
        this.f356243f = i16;
        this.f356244g = j16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        com.tencent.wechat.aff.affroam.g gVar = (com.tencent.wechat.aff.affroam.g) obj2;
        StringBuilder sb6 = new StringBuilder("Change option complete. error=");
        sb6.append(iIntValue);
        sb6.append(", newPkg=");
        sb6.append(gVar != null ? Integer.valueOf(gVar.hashCode()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", sb6.toString(), null);
        ah0.v.V(new f5(this.f356241d, iIntValue, gVar, this.f356242e, this.f356243f, this.f356244g));
        return oh5.f0.f319900a;
    }
}
