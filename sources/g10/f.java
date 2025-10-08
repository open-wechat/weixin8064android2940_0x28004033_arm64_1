package g10;

import android.content.Intent;
import b45.u5;
import com.tencent.mm.autogen.events.UpdateForwardMsgIdEvent;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.rc;
import dl.uz;
import dv0.o1;
import dv0.t0;
import dv0.t1;
import java.util.Iterator;
import java.util.List;
import nt0.u6;
import p53.s1;
import r53.i3;
import rg0.j1;
import wk5.n0;
import x25.l0;

/* loaded from: classes7.dex */
public final class f implements rc {

    /* renamed from: a */
    public final /* synthetic */ g f234930a;

    /* renamed from: b */
    public final /* synthetic */ List f234931b;

    /* renamed from: c */
    public final /* synthetic */ String f234932c;

    public f(g gVar, List list, String str) {
        this.f234930a = gVar;
        this.f234931b = list;
        this.f234932c = str;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        String stringExtra;
        l0 l0Var;
        g gVar = this.f234930a;
        ft4.f fVarD3 = gVar.D3();
        boolean z16 = (fVarD3 == null || (l0Var = (l0) fVarD3.getState()) == null || !l0Var.E) ? false : true;
        List list = this.f234931b;
        if (!z16) {
            ft4.f fVarD32 = gVar.D3();
            if (fVarD32 != null) {
                fVarD32.v(new y25.d(list, intent, i16));
                return;
            }
            return;
        }
        if (i16 == -1) {
            if (intent == null || (stringExtra = intent.getStringExtra("Retr_ForwardExtraText")) == null) {
                stringExtra = "";
            }
            gVar.f266185e = !n0.K(stringExtra);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                kotlin.jvm.internal.o.d(str);
                if (!n0.K(str)) {
                    String cardUsername = this.f234932c;
                    kotlin.jvm.internal.o.g(cardUsername, "cardUsername");
                    i8 i8VarQ3 = gVar.Q3();
                    if (i8VarQ3 != null) {
                        int i17 = 42;
                        if (i8VarQ3.getType() == 42) {
                            i8VarQ3.t1(i8VarQ3.F | 512);
                            k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
                            ex4.a aVar = (ex4.a) gVar.O3();
                            k8VarKa.vb(aVar.getLong(aVar.f25376d + 0), i8VarQ3, true);
                            ((o90.e) ((s53.l0) bv4.n0.c(s53.l0.class))).getClass();
                            h1.O(i8VarQ3, 21, 1);
                        }
                        if (i8VarQ3.N2()) {
                            i17 = 67;
                        } else if (d3.d4(b8.i(gVar.P3()).f183259a)) {
                            i17 = 66;
                        }
                        t1 t1VarB = dv0.u1.b(str, null, 2, null);
                        t1VarB.h(str);
                        t1VarB.e(gVar.P3());
                        t1VarB.f216434e = i17;
                        t1VarB.f216435f = 1;
                        t1VarB.f216438i = 4;
                        u6 u6Var = new u6();
                        ex4.a aVar2 = (ex4.a) gVar.O3();
                        u6Var.f314487b = aVar2.getLong(aVar2.f25376d + 0);
                        ex4.a aVar3 = (ex4.a) gVar.O3();
                        u6Var.f314488c = aVar3.getString(aVar3.f25376d + 1);
                        u6Var.f314489d = gVar.getActivity().getIntent().getStringExtra("msg_forward_sns_obj_id");
                        t1VarB.f(u6Var);
                        o1 o1VarA = t1VarB.a();
                        t0 t0Var = (t0) o1VarA.f216394a;
                        Long lValueOf = t0Var != null ? Long.valueOf(t0Var.f216421f) : null;
                        UpdateForwardMsgIdEvent updateForwardMsgIdEvent = new UpdateForwardMsgIdEvent();
                        long jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
                        uz uzVar = updateForwardMsgIdEvent.f52257g;
                        uzVar.f214304a = jLongValue;
                        uzVar.f214305b = 0;
                        uzVar.f214306c = str;
                        updateForwardMsgIdEvent.e();
                        o1VarA.a();
                    } else {
                        oh5.g gVar2 = gVar.f234940p;
                        String str2 = (String) ((oh5.n) gVar2).getValue();
                        kotlin.jvm.internal.o.f(str2, "<get-cardReceiveUsername>(...)");
                        if (n0.K(str2)) {
                            gVar.W3(str, ((ex4.a) gVar.O3()).m());
                        } else {
                            String str3 = (String) ((oh5.n) gVar2).getValue();
                            kotlin.jvm.internal.o.f(str3, "<get-cardReceiveUsername>(...)");
                            gVar.W3(str3, cardUsername);
                        }
                    }
                    if (gVar.f266185e) {
                        ((u5) s1.a()).ma(stringExtra, str);
                    }
                }
            }
            gVar.M3(list.size() > 1, false, null);
        }
    }
}
