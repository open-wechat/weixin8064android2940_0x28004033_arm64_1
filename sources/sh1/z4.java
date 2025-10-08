package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class z4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356461d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(SelectPackageUI selectPackageUI) {
        super(1);
        this.f356461d = selectPackageUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList pkgs = (ArrayList) obj;
        kotlin.jvm.internal.o.g(pkgs, "pkgs");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SelectPackageUI selectPackageUI = this.f356461d;
        selectPackageUI.f87452m = jCurrentTimeMillis;
        Iterator it = pkgs.iterator();
        while (it.hasNext()) {
            jh1.i1.f279987a.e(((com.tencent.wechat.aff.affroam.g) it.next()).f202440d, false);
        }
        selectPackageUI.R6();
        SelectPackageUI.Q6(selectPackageUI, pkgs.isEmpty());
        return oh5.f0.f319900a;
    }
}
