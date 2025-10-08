package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class a5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356165d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(SelectPackageUI selectPackageUI) {
        super(1);
        this.f356165d = selectPackageUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList pkgs = (ArrayList) obj;
        kotlin.jvm.internal.o.g(pkgs, "pkgs");
        Iterator it = pkgs.iterator();
        while (it.hasNext()) {
            jh1.i1.f279987a.e(((com.tencent.wechat.aff.affroam.g) it.next()).f202440d, false);
        }
        x3 x3Var = SelectPackageUI.f87446r;
        SelectPackageUI selectPackageUI = this.f356165d;
        selectPackageUI.R6();
        SelectPackageUI.Q6(selectPackageUI, pkgs.isEmpty());
        return oh5.f0.f319900a;
    }
}
