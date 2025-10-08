package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageManagerUI;

/* loaded from: classes7.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PackageManagerUI f356334e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f356335f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ph1.h1 f356336g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(com.tencent.mm.ui.widget.dialog.r3 r3Var, PackageManagerUI packageManagerUI, String str, ph1.h1 h1Var) {
        super(2);
        this.f356333d = r3Var;
        this.f356334e = packageManagerUI;
        this.f356335f = str;
        this.f356336g = h1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ah0.v.V(new n2(this.f356333d, ((Number) obj).intValue(), this.f356334e, this.f356335f, (com.tencent.wechat.aff.affroam.g) obj2, this.f356336g));
        return oh5.f0.f319900a;
    }
}
