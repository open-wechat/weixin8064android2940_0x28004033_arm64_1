package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;

/* loaded from: classes3.dex */
public final class v4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f356416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.h3 f356417e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356418f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(long j16, androidx.recyclerview.widget.h3 h3Var, SelectPackageUI selectPackageUI) {
        super(0);
        this.f356416d = j16;
        this.f356417e = h3Var;
        this.f356418f = selectPackageUI;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("On animation end, do real delete for pkgId=");
        long j16 = this.f356416d;
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", sb6.toString(), null);
        this.f356417e.setIsRecyclable(false);
        SelectPackageUI selectPackageUI = this.f356418f;
        selectPackageUI.f87451i.x(j16);
        if (selectPackageUI.f87451i.getItemCount() == 0) {
            SelectPackageUI.Q6(selectPackageUI, true);
        }
        return oh5.f0.f319900a;
    }
}
