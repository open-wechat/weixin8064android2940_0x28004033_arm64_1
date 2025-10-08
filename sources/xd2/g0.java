package xd2;

import g32.o0;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import ph5.p0;
import wq4.c11;
import wq4.kg1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class g0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ h0 f422661a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.modelbase.i f422662b;

    /* renamed from: c */
    public final /* synthetic */ Continuation f422663c;

    public g0(h0 h0Var, com.tencent.mm.modelbase.i iVar, Continuation continuation) {
        this.f422661a = h0Var;
        this.f422662b = iVar;
        this.f422663c = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        long j16;
        c11 c11Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.d(fVar);
        yd2.s sVar = (yd2.s) this.f422661a;
        sVar.getClass();
        com.tencent.mm.modelbase.i cgi = this.f422662b;
        kotlin.jvm.internal.o.g(cgi, "cgi");
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && (c11Var = (c11) fVar.f66523d) != null) {
            j16 = c11Var.f396068f;
            LinkedList<xa1> app_msg_list = c11Var.f396067e;
            kotlin.jvm.internal.o.f(app_msg_list, "app_msg_list");
            for (xa1 xa1Var : app_msg_list) {
                if (((kg1) xa1Var.getCustom(8)) == null) {
                    String string = ((o0) cgi).f235602t.getString(1);
                    if (string == null) {
                        string = "";
                    }
                    kg1 kg1Var = new kg1();
                    int i16 = xb5.v.f422314a;
                    kg1Var.set(0, 1);
                    kg1Var.set(1, string);
                    xa1Var.set(8, kg1Var);
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : app_msg_list) {
                if (yd2.h0.f434905j.contains(Integer.valueOf(((xa1) obj2).getInteger(1)))) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : app_msg_list) {
                if (((xa1) obj3).getInteger(1) == 20062) {
                    arrayList2.add(obj3);
                }
            }
            kotlinx.coroutines.l.f(null, new yd2.r(sVar, c11Var.f396070h, c11Var.f396066d, arrayList, arrayList2, p0.f327427d, null), 1, null);
        } else {
            j16 = 1000;
        }
        this.f422663c.resumeWith(Result.m311constructorimpl(new i0(true, j16)));
        return oh5.f0.f319900a;
    }
}
