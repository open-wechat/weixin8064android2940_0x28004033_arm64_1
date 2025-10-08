package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;

/* loaded from: classes13.dex */
public class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ me4.b1 f145991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f145992e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f145993f;

    public o(r rVar, me4.b1 b1Var, q qVar) {
        this.f145993f = rVar;
        this.f145991d = b1Var;
        this.f145992e = qVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/PhoneRechargeAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r rVar = this.f145993f;
        if (rVar.f146002e != null) {
            List list = rVar.f146003f;
            me4.b1 b1Var = this.f145991d;
            if (!((ArrayList) list).contains(b1Var.f304500u)) {
                m2.j("MicroMsg.PhoneRechargeAdapter", "mark recommendid: %s", b1Var.f304500u);
                String str = b1Var.f304500u;
                if (str != null) {
                    ((ArrayList) rVar.f146003f).add(str);
                    j1.u().d().x(y2.USERINFO_PHONE_RECHARGE_RECOMMENDED_LIST_STRING_SYNC, x8.c1(rVar.f146003f, ","));
                    this.f145992e.f145999d.setVisibility(8);
                }
            }
            rVar.f146002e.a(b1Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/PhoneRechargeAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
