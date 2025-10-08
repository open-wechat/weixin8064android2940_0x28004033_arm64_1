package ql2;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a30;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import nt0.kc;
import nt0.w1;
import oh5.f0;
import t32.t;
import t32.x1;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final m f338015d = new m();

    public m() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x1 x1Var = new x1();
        x1Var.field_talker = w1.s();
        t tVarA = a30.f119328e.a();
        tVarA.field_talker = w1.s();
        for (int i16 = 0; i16 < 50001; i16++) {
            x1Var.field_sessionId = kc.a() + '_' + i16 + "@findermsg";
            tVarA.field_sessionId = kc.a() + '_' + i16 + "@findermsg";
            if (i16 % 2 == 0) {
                StringBuilder sb6 = new StringBuilder();
                k12.b bVar = k12.b.f285577e;
                sb6.append(bVar.m0());
                sb6.append('_');
                sb6.append(i16);
                x1Var.field_talker = sb6.toString();
                tVarA.field_talker = bVar.m0() + '_' + i16;
            } else {
                x1Var.field_talker = w1.s() + '_' + i16;
                tVarA.field_talker = w1.s() + '_' + i16;
            }
            boolean zInsert = ((w6) n0.c(w6.class)).pe().insert(x1Var);
            boolean zInsert2 = ((w6) n0.c(w6.class)).Jc().insert(tVarA);
            StringBuilder sb7 = new StringBuilder();
            sb7.append(i16);
            sb7.append(',');
            sb7.append(zInsert);
            sb7.append(' ');
            sb7.append(zInsert2);
            m2.j("FINDER_INSERT_10W_FAKE_SESSIONINFO", sb7.toString(), null);
        }
        return f0.f319900a;
    }
}
