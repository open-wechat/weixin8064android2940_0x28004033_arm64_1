package com.tencent.mm.ui.contact;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class j6 implements com.tencent.mm.ui.contact.item.e1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o6 f194042a;

    public j6(o6 o6Var) {
        this.f194042a = o6Var;
    }

    @Override // com.tencent.mm.ui.contact.item.e1
    public void a() {
        o6 o6Var = this.f194042a;
        com.tencent.mm.ui.contact.item.e1 e1Var = o6Var.D;
        if (e1Var != null) {
            e1Var.a();
        }
        com.tencent.mm.ui.contact.item.q1 q1Var = o6Var.E;
        if (q1Var != null) {
            q1Var.i(false);
        }
    }

    @Override // com.tencent.mm.ui.contact.item.e1
    public void b() {
        o6 o6Var = this.f194042a;
        com.tencent.mm.ui.contact.item.e1 e1Var = o6Var.D;
        if (e1Var != null) {
            if (o6Var.H) {
                e1Var.b();
            } else {
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
                Context context = o6Var.K;
                r1Var.g(context.getString(R.string.ifi));
                r1Var.n(context.getString(R.string.ifj));
                r1Var.l(new k6(o6Var));
                r1Var.o();
            }
        }
        com.tencent.mm.ui.contact.item.q1 q1Var = o6Var.E;
        if (q1Var != null) {
            q1Var.i(false);
        }
    }
}
