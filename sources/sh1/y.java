package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;

/* loaded from: classes7.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckPackageContentUI f356442d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ih1.d f356443e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(CheckPackageContentUI checkPackageContentUI, ih1.d dVar) {
        super(0);
        this.f356442d = checkPackageContentUI;
        this.f356443e = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        CheckPackageContentUI checkPackageContentUI = this.f356442d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = checkPackageContentUI.f87392t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        checkPackageContentUI.f87392t = null;
        yg1.q.f436621a.b(checkPackageContentUI, this.f356443e, new x(checkPackageContentUI));
        return oh5.f0.f319900a;
    }
}
