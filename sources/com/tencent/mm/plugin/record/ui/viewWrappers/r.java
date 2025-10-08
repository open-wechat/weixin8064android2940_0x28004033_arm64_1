package com.tencent.mm.plugin.record.ui.viewWrappers;

import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import rd5.u0;
import wq4.ln2;

/* loaded from: classes7.dex */
public class r implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ln2 f146353d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f146354e;

    public r(n nVar, ln2 ln2Var, di5.l lVar) {
        this.f146353d = ln2Var;
        this.f146354e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        final ln2 ln2Var = (ln2) obj;
        u0 u0Var = t0.f344539d;
        final ln2 ln2Var2 = this.f146353d;
        final di5.l lVar = this.f146354e;
        ((t0) u0Var).B(new Runnable() { // from class: com.tencent.mm.plugin.record.ui.viewWrappers.r$$a
            @Override // java.lang.Runnable
            public final void run() {
                ln2 ln2Var3 = ln2Var;
                ln2 ln2Var4 = ln2Var2;
                di5.l lVar2 = lVar;
                if (ln2Var3 != null) {
                    ln2Var3.set(7, ln2Var4.getString(7));
                    lVar2.invoke(ln2Var3);
                } else {
                    m2.e("MicroMsg.OtherViewWrapper", "onItemClick, new shareObject is null", null);
                    lVar2.invoke(ln2Var4);
                }
            }
        });
        return null;
    }
}
