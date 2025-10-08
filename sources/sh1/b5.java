package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;

/* loaded from: classes3.dex */
public final /* synthetic */ class b5 extends kotlin.jvm.internal.m implements di5.q {
    public b5(Object obj) {
        super(3, obj, SelectPackageUI.class, "onPackageDeleted", "onPackageDeleted(JIZ)V", 0);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        SelectPackageUI selectPackageUI = (SelectPackageUI) this.receiver;
        x3 x3Var = SelectPackageUI.f87446r;
        selectPackageUI.getClass();
        ah0.v.V(new w4(zBooleanValue, iIntValue, selectPackageUI, jLongValue));
        return oh5.f0.f319900a;
    }
}
