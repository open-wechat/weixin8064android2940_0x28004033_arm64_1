package com.tencent.mm.plugin.textstatus.ui;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class be extends androidx.fragment.app.e2 {

    /* renamed from: d */
    public final /* synthetic */ qe f163811d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(qe qeVar, FragmentManager fm6) {
        super(fm6, 0);
        kotlin.jvm.internal.o.g(fm6, "fm");
        this.f163811d = qeVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.textstatus.ui.ce a(int r14) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.be.a(int):com.tencent.mm.plugin.textstatus.ui.ce");
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return ((Number) ((oh5.n) this.f163811d.f164281n).getValue()).intValue();
    }

    @Override // androidx.fragment.app.e2
    public Fragment getItem(int i16) {
        qe qeVar = this.f163811d;
        return i16 == 0 ? (Fragment) ((oh5.n) qeVar.f164275e).getValue() : (Fragment) ((oh5.n) qeVar.f164276f).getValue();
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) {
        qe qeVar = this.f163811d;
        return i16 != 0 ? i16 != 1 ? String.valueOf(i16) : qeVar.getString(R.string.jwo) : qeVar.getString(R.string.jx3);
    }
}
