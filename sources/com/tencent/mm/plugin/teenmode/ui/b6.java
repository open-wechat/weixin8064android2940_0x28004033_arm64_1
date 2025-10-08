package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.mm.R;
import kotlin.coroutines.Continuation;
import tw4.u7;
import wq4.fq5;

/* loaded from: classes7.dex */
public final class b6 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163040d;

    public b6(TeenModePrivatePwdUI teenModePrivatePwdUI) {
        this.f163040d = teenModePrivatePwdUI;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String str;
        zt0.a aVar = (zt0.a) obj;
        if (aVar.f9202a == au0.f.f9194e) {
            TeenModePrivatePwdUI teenModePrivatePwdUI = this.f163040d;
            com.tencent.mm.ui.widget.dialog.r3 r3Var = teenModePrivatePwdUI.f163004n;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            if (aVar.f9204c == 0) {
                m44.t1 t1Var = (m44.t1) bv4.n0.c(m44.t1.class);
                fq5 fq5Var = (fq5) aVar.f9207f;
                if (fq5Var == null || (str = fq5Var.f399301d) == null) {
                    str = ((m44.t1) bv4.n0.c(m44.t1.class)).f302564h;
                }
                t1Var.f302564h = str;
                ((m44.t1) bv4.n0.c(m44.t1.class)).f302565i = 2;
                u7.h(teenModePrivatePwdUI.getContext(), teenModePrivatePwdUI.getString(R.string.jtf));
                ((m44.t1) bv4.n0.c(m44.t1.class)).m(14);
                teenModePrivatePwdUI.setResult(-1);
                teenModePrivatePwdUI.finish();
            } else {
                teenModePrivatePwdUI.c7(aVar.f9205d);
                ((m44.t1) bv4.n0.c(m44.t1.class)).m(13);
            }
        }
        return oh5.f0.f319900a;
    }
}
