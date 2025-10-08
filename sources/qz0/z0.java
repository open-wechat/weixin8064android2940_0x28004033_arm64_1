package qz0;

import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMContactIntroUI f341172d;

    public z0(BindMContactIntroUI bindMContactIntroUI) {
        this.f341172d = bindMContactIntroUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (rz0.p0.h()) {
            int i16 = BindMContactIntroUI.f68734x;
            BindMContactIntroUI bindMContactIntroUI = this.f341172d;
            bindMContactIntroUI.getClass();
            int iQ = nt0.w1.q();
            rz0.p0.j(true);
            rg0.j1.u().d().w(7, Integer.valueOf(iQ & (-131073)));
            ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ca();
            bindMContactIntroUI.f68739m.setText(bindMContactIntroUI.getString(R.string.age));
            bindMContactIntroUI.f68741o = dr.h0.SUCC;
            boolean zM1 = x8.m1((Boolean) rg0.j1.u().d().l(12322, Boolean.FALSE), false);
            if (bindMContactIntroUI.f68746t && zM1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11002, 3, 3);
            }
        }
    }
}
