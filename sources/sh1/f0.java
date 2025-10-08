package sh1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;

/* loaded from: classes7.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckPackageContentUI f356214d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(CheckPackageContentUI checkPackageContentUI) {
        super(0);
        this.f356214d = checkPackageContentUI;
    }

    @Override // di5.a
    public Object invoke() {
        CheckPackageContentUI checkPackageContentUI = this.f356214d;
        String string = checkPackageContentUI.getString(R.string.f48670n03);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        CheckPackageContentUI.R6(checkPackageContentUI, string, null, checkPackageContentUI.getString(R.string.aby), new e0(checkPackageContentUI));
        com.tencent.mm.ui.widget.dialog.r3 r3Var = checkPackageContentUI.f87392t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        checkPackageContentUI.f87392t = null;
        return oh5.f0.f319900a;
    }
}
