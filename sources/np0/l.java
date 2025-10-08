package np0;

import com.tencent.maas.model.time.MJTime;
import js0.m7;

/* loaded from: classes6.dex */
public final class l extends co0.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j2 f313148a;

    public l(j2 j2Var) {
        this.f313148a = j2Var;
    }

    @Override // go0.b
    public void d(int i16, String str, String str2, Boolean bool) {
        String str3;
        MJTime mJTimeP4;
        pq0.e eVar;
        boolean zBooleanValue = bool.booleanValue();
        j2 j2Var = this.f313148a;
        m7 m7Var = (m7) j2Var.E3().O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.e1(m7Var, null), 3, null);
        if (str == null) {
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            str3 = null;
        } else {
            str3 = str;
        }
        if (str3 == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("NarrationPanelUIC", "onAudioRecorded", null);
        pq0.a0 a0VarT4 = j2Var.t4();
        if (a0VarT4 == null || (eVar = a0VarT4.I) == null || (mJTimeP4 = eVar.f329804b) == null) {
            mJTimeP4 = j2Var.p4();
        }
        kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new y0(j2Var, zBooleanValue, mJTimeP4, null), 3, null);
        if (i16 < 300) {
            kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new z0(j2Var, null), 3, null);
        } else if (!zBooleanValue) {
            kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new j(j2Var, str3, null), 3, null);
        }
        j2Var.A4();
        kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new k(j2Var, null), 3, null);
    }

    @Override // co0.c
    public void e(go0.k recordParam) {
        kotlin.jvm.internal.o.g(recordParam, "recordParam");
        j2 j2Var = this.f313148a;
        m7 m7Var = (m7) j2Var.E3().O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.w1(m7Var, null), 3, null);
        j2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("NarrationPanelUIC", "onAudioStartRecord", null);
        j2Var.A4();
    }
}
