package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356451d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(SelectPackageUI selectPackageUI) {
        super(1);
        this.f356451d = selectPackageUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList pkgs = (ArrayList) obj;
        kotlin.jvm.internal.o.g(pkgs, "pkgs");
        SelectPackageUI.Q6(this.f356451d, pkgs.isEmpty());
        return oh5.f0.f319900a;
    }
}
