package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.mm.R;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes7.dex */
public final class z5 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163298d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f163299e;

    public z5(TeenModePrivatePwdUI teenModePrivatePwdUI, int i16) {
        this.f163298d = teenModePrivatePwdUI;
        this.f163299e = i16;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        zt0.a aVar = (zt0.a) obj;
        if (aVar.f9202a == au0.f.f9194e) {
            TeenModePrivatePwdUI teenModePrivatePwdUI = this.f163298d;
            com.tencent.mm.ui.widget.dialog.r3 r3Var = teenModePrivatePwdUI.f163004n;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            if (aVar.f9204c == 0) {
                ((m44.t1) bv4.n0.c(m44.t1.class)).f302564h = null;
                ((m44.t1) bv4.n0.c(m44.t1.class)).f302565i = 1;
                teenModePrivatePwdUI.finish();
                u7.h(teenModePrivatePwdUI.getContext(), teenModePrivatePwdUI.getString(this.f163299e == 3 ? R.string.jt7 : R.string.jtr));
                ((m44.t1) bv4.n0.c(m44.t1.class)).m(19);
            } else {
                teenModePrivatePwdUI.c7(aVar.f9205d);
                teenModePrivatePwdUI.U6().setText("");
            }
        }
        return oh5.f0.f319900a;
    }
}
