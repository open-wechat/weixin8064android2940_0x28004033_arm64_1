package com.tencent.mm.plugin.card.ui;

import android.os.Message;
import android.view.ViewGroup;

/* loaded from: classes13.dex */
public class e0 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f89608a;

    public e0(b0 b0Var) {
        this.f89608a = b0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        cm1.j jVar;
        ViewGroup viewGroup;
        Object obj = message.obj;
        if (obj == null || !(obj instanceof r0)) {
            return;
        }
        r0 r0Var = (r0) obj;
        q0 q0Var = r0Var.f89764a;
        q0 q0Var2 = q0.onGetCodeFail;
        b0 b0Var = this.f89608a;
        if (q0Var == q0Var2) {
            if (b0Var.f89566p != null) {
                um1.r.e(b0Var.f89558e, r0Var.f89765b, false);
                tm1.i iVar = b0Var.f89566p;
                tm1.l0 l0Var = iVar.f365793h;
                if (l0Var == null || (jVar = iVar.f365789d) == null || (viewGroup = iVar.f365792g) == null) {
                    return;
                }
                l0Var.d(viewGroup, jVar);
                return;
            }
            return;
        }
        if (q0Var == q0.onShowTimeExpired) {
            tm1.i iVar2 = b0Var.f89566p;
            if (iVar2 != null) {
                iVar2.l(um1.e.CARDCODEREFRESHACTION_SHOWING_TIMEOUT);
                return;
            }
            return;
        }
        tm1.i iVar3 = b0Var.f89566p;
        if (iVar3 != null) {
            iVar3.l(r0Var.f89766c);
        }
    }
}
