package wy4;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.component.UIComponentActivity;
import d05.z;
import wq4.w66;

/* loaded from: classes4.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public final void a(View view, i8 msg, boolean z16, String str) {
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("MicroMsg.Chatting.ChatTagSearchSpanClickReportFlow", "bindDataToWidget widget:" + view, null);
        if (view != null) {
            w66 w66Var = new w66();
            w66Var.f413192d = msg.P0();
            w66Var.f413193e = z16 ? 2 : 1;
            if (z16) {
                str = msg.V0();
            }
            w66Var.f413194f = str;
            w66Var.f413195g = msg.getCreateTime();
            w66Var.f413196h = 0;
            ((y80.e) ((z80.e) n0.c(z80.e.class))).getClass();
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            vo3.a aVar = context instanceof UIComponentActivity ? (vo3.a) z.f207384a.a((AppCompatActivity) context).a(vo3.a.class) : null;
            qo3.n nVarB3 = aVar != null ? aVar.B3(1) : null;
            if (nVarB3 == null) {
                nVarB3 = new qo3.g(1);
                Context context2 = view.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                vo3.a aVar2 = context2 instanceof UIComponentActivity ? (vo3.a) z.f207384a.a((AppCompatActivity) context2).a(vo3.a.class) : null;
                if (aVar2 != null) {
                    aVar2.F3(nVarB3);
                }
            }
            ((qo3.g) nVarB3).b(String.valueOf(view.hashCode()), w66Var);
        }
    }
}
