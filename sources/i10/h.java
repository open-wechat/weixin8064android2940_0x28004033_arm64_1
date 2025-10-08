package i10;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.contact.a4;
import di5.l;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import rd5.t0;
import x25.a0;
import x25.l0;

/* loaded from: classes7.dex */
public final class h extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f266182d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(1);
        this.f266182d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String stringExtra;
        l0 state = (l0) obj;
        o.g(state, "state");
        a0 a0Var = (a0) state.a(a0.class);
        if (a0Var != null) {
            i iVar = this.f266182d;
            m2.j("MicroMsg.BaseForwardUIC", "SelectConfirmAction usernameList:" + a0Var.f419579b + ": ", null);
            List list = a0Var.f419579b;
            iVar.f266184d.clear();
            iVar.f266184d.addAll(list);
            iVar.L3(list);
        }
        y25.c cVar = (y25.c) state.a(y25.c.class);
        if (cVar != null) {
            i iVar2 = this.f266182d;
            iVar2.f266186f = iVar2.S3(cVar);
            cn.a aVarO3 = iVar2.O3();
            i8 i8VarQ3 = iVar2.Q3();
            Intent intent = iVar2.getIntent();
            if (aVarO3 == null) {
                m2.s("MicroMsg.ForwardReportHelper", "reportClickForwardToWework viewmodel is null", null);
            } else {
                int intExtra = intent != null ? intent.getIntExtra("content_type_forward_to_wework", -1) : -1;
                if (intent == null || (stringExtra = intent.getStringExtra("Retr_Msg_view_model")) == null) {
                    stringExtra = "";
                }
                ((t0) t0.f344539d).h(new a4(aVarO3, intent != null ? intent.getBooleanExtra("ForwardParams_FromSingleMultiForward", false) : false, intExtra, i8VarQ3, stringExtra), "forward_wework_report");
            }
        }
        return f0.f319900a;
    }
}
