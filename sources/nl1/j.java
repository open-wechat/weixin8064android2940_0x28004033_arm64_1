package nl1;

import android.os.Message;
import com.tencent.mm.plugin.report.service.g0;
import java.util.LinkedList;
import java.util.List;
import oh5.f0;
import pj0.r;
import pj0.u;
import wq4.kp;

/* loaded from: classes2.dex */
public final class j implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f312662a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f312663b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f312664c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f312665d;

    public j(l lVar, List list, int i16, r rVar) {
        this.f312662a = lVar;
        this.f312663b = list;
        this.f312664c = i16;
        this.f312665d = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        r rVar = this.f312665d;
        try {
            int i16 = fVar.f66520a;
            l lVar = this.f312662a;
            if (i16 == 0 && fVar.f66521b == 0) {
                LinkedList resp_continue_flag = ((kp) fVar.f66523d).f403322d;
                kotlin.jvm.internal.o.f(resp_continue_flag, "resp_continue_flag");
                if (!resp_continue_flag.isEmpty()) {
                    l lVar2 = this.f312662a;
                    LinkedList resp_continue_flag2 = ((kp) fVar.f66523d).f403322d;
                    kotlin.jvm.internal.o.f(resp_continue_flag2, "resp_continue_flag");
                    l.b(lVar2, resp_continue_flag2, g.f312654h, true, 0, 8, null);
                }
                Message messageObtainMessage = lVar.f312672c.obtainMessage(1, ((kp) fVar.f66523d).f403324f);
                LinkedList resp_continue_flag3 = ((kp) fVar.f66523d).f403322d;
                kotlin.jvm.internal.o.f(resp_continue_flag3, "resp_continue_flag");
                messageObtainMessage.arg1 = !resp_continue_flag3.isEmpty() ? 1 : 0;
                messageObtainMessage.sendToTarget();
            } else {
                if (i16 != 3) {
                    lVar.a(this.f312663b, g.f312655i, false, this.f312664c + 1);
                }
                g0 g0Var = g0.INSTANCE;
                g0Var.c(20845, Integer.valueOf(fVar.f66520a), 1, fVar.f66520a + ':' + fVar.f66521b + ':' + fVar.f66522c, 1);
                g0Var.B(1465L, 100L, 1L);
                g0Var.B(1465L, ((long) 100) + ((long) fVar.f66520a), 1L);
            }
            rVar.b(u.f327774f);
            return f0.f319900a;
        } catch (Throwable th6) {
            rVar.b(u.f327774f);
            throw th6;
        }
    }
}
