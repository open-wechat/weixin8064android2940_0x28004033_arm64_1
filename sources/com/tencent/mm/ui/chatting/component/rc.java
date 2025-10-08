package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class rc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb f188049d;

    public rc(tb tbVar) {
        this.f188049d = tbVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/HeaderComponent$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tb tbVar = this.f188049d;
        if (com.tencent.mm.storage.d3.g4(tbVar.f186947d.v())) {
            Intent intent = new Intent();
            intent.putExtra("Contact_User", tbVar.f186947d.v());
            intent.putExtra("CONTACT_INFO_UI_SOURCE", 2);
            intent.putExtra("chat_from_scene", tbVar.f186947d.k());
            oq4.l.n(tbVar.f186947d.g(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, 213);
            sx0.f.a(tbVar.f186947d.v(), 4, 0);
        } else if (com.tencent.mm.storage.d3.x4(tbVar.f186947d.v())) {
            s44.w0 w0Var = (s44.w0) bv4.n0.c(s44.w0.class);
            Activity context = tbVar.f186947d.g();
            String strV = tbVar.f186947d.v();
            b54.x xVar = (b54.x) w0Var;
            xVar.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            y44.m.f429761f.d(strV, 160);
            b64.r rVarDa = xVar.da(strV);
            if (rVarDa != null) {
                if (r44.f0.f341985a.M(strV) != null) {
                    b54.x.aa(xVar, new oh5.l(rVarDa.field_sessionId, rVarDa.field_userName), null, null, false, 8, null);
                    b54.g0.f12695a.b(context, rVarDa.field_userName, "chat", null);
                }
            }
        } else {
            tb.i0(tbVar);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/HeaderComponent$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
