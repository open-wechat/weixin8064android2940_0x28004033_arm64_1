package q24;

import android.os.SystemClock;
import com.tencent.mm.modelbase.e1;
import com.tencent.mm.modelbase.f1;
import com.tencent.mm.modelbase.g1;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import dw0.m0;
import java.io.IOException;
import nt0.g9;
import nt0.w1;
import sn0.g0;

/* loaded from: classes7.dex */
public class w implements g1 {

    /* renamed from: i */
    public static int f332721i = 100;

    /* renamed from: b */
    public f1 f332723b;

    /* renamed from: a */
    public m0 f332722a = null;

    /* renamed from: c */
    public int f332724c = 0;

    /* renamed from: d */
    public String f332725d = "";

    /* renamed from: e */
    public long f332726e = 0;

    /* renamed from: f */
    public int f332727f = 0;

    /* renamed from: h */
    public final e4 f332729h = new e4(new t(this), true);

    /* renamed from: g */
    public final k24.b f332728g = new k24.b(new s(this));

    @Override // com.tencent.mm.modelbase.g1
    public String a() {
        return this.f332725d;
    }

    @Override // com.tencent.mm.modelbase.g1
    public void b(e1 e1Var) {
    }

    @Override // com.tencent.mm.modelbase.g1
    public long c() {
        long j16 = this.f332726e;
        if (j16 <= 0) {
            return 0L;
        }
        boolean z16 = x8.f182599a;
        return SystemClock.elapsedRealtime() - j16;
    }

    @Override // com.tencent.mm.modelbase.g1
    public boolean cancel() {
        q qVarC;
        synchronized (this) {
            m0 m0Var = this.f332722a;
            if (m0Var != null) {
                m0Var.stopRecord();
            }
        }
        String str = this.f332725d;
        if (str != null && (qVarC = r.c(str)) != null) {
            qVarC.field_status = 8;
            qVarC.field_totallen = i.a(r.b(str, false));
            qVarC.U = 64;
            r.f(qVarC);
        }
        l.da().c();
        this.f332725d = "";
        return true;
    }

    @Override // com.tencent.mm.modelbase.g1
    public int d() {
        m0 m0Var = this.f332722a;
        if (m0Var == null) {
            return 0;
        }
        int iD = m0Var.d();
        if (iD > f332721i) {
            f332721i = iD;
        }
        int i16 = f332721i;
        int i17 = iD * 100;
        int i18 = i17 / i16;
        return i17 / i16;
    }

    @Override // com.tencent.mm.modelbase.g1
    public int e() {
        return 0;
    }

    @Override // com.tencent.mm.modelbase.g1
    public void f() {
    }

    @Override // com.tencent.mm.modelbase.g1
    public boolean g(String str, i8 i8Var) {
        String strX0 = b0.x0(w1.s());
        q qVar = new q();
        qVar.field_filename = strX0;
        qVar.field_user = str;
        qVar.field_createtime = System.currentTimeMillis() / 1000;
        qVar.field_clientid = strX0;
        qVar.field_lastmodifytime = System.currentTimeMillis() / 1000;
        qVar.field_status = 1;
        qVar.field_human = w1.s();
        qVar.U = -1;
        b0 b0VarFa = l.fa();
        b0VarFa.getClass();
        if (((int) b0VarFa.f332676d.c("VoiceRemindInfo", "", qVar.convertTo())) == -1) {
            strX0 = null;
        }
        this.f332725d = strX0;
        k24.b bVar = this.f332728g;
        bVar.p("record");
        int iQ = bVar.q("record", 4);
        bVar.f285849l = false;
        if (iQ != 0) {
            bVar.n(100);
        } else {
            new k24.a(bVar).sendEmptyMessageDelayed(0, 50L);
        }
        return false;
    }

    @Override // com.tencent.mm.modelbase.g1
    public void h(f1 f1Var) {
        this.f332723b = f1Var;
    }

    @Override // com.tencent.mm.modelbase.g1
    public boolean i() {
        m0 m0Var = this.f332722a;
        return m0Var != null && m0Var.f216680c == 1;
    }

    @Override // com.tencent.mm.modelbase.g1
    public i8 j() {
        return null;
    }

    @Override // com.tencent.mm.modelbase.g1
    public int k() {
        return this.f332724c;
    }

    @Override // com.tencent.mm.modelbase.g1
    public void reset() {
        m0 m0Var = this.f332722a;
        if (m0Var != null) {
            m0Var.stopRecord();
            m2.e("MicroMsg.VoiceRemindRecorder", "Reset recorder.stopReocrd", null);
        }
        this.f332725d = "";
        this.f332727f = 0;
        this.f332726e = 0L;
    }

    @Override // com.tencent.mm.modelbase.g1
    public boolean stop() throws IOException {
        q qVarC;
        nf1.f.da("record").p("record");
        synchronized (this) {
            m0 m0Var = this.f332722a;
            if (m0Var != null) {
                m0Var.stopRecord();
            }
        }
        boolean z16 = false;
        if (this.f332727f != 2) {
            r.a(this.f332725d);
            this.f332725d = null;
            boolean z17 = x8.f182599a;
            SystemClock.elapsedRealtime();
        } else {
            int iC = (int) c();
            this.f332724c = iC;
            if (iC < 800 || iC < 1000) {
                r.a(this.f332725d);
                this.f332725d = "";
            } else {
                String str = this.f332725d;
                if (str != null && (qVarC = r.c(str)) != null) {
                    int i16 = qVarC.field_status;
                    if (i16 != 97 && i16 != 98) {
                        qVarC.field_status = 3;
                    }
                    int iA = i.a(r.b(str, false));
                    qVarC.field_totallen = iA;
                    if (iA <= 0) {
                        r.e(str);
                    } else {
                        qVarC.field_lastmodifytime = System.currentTimeMillis() / 1000;
                        qVarC.field_voicelenght = iC;
                        qVarC.U = 3424;
                        i8 i8Var = new i8();
                        i8Var.G1(qVarC.field_user);
                        i8Var.setType(34);
                        i8Var.p1(1);
                        if (!g0.U0.j()) {
                            i8Var.m1(str);
                        }
                        int i17 = qVarC.field_status;
                        if (i17 == 97) {
                            i8Var.C1(2);
                            i8Var.g1(p.a(qVarC.field_human, qVarC.field_voicelenght, false));
                        } else if (i17 == 98) {
                            i8Var.C1(5);
                            i8Var.g1(p.a(qVarC.field_human, -1L, true));
                        } else {
                            i8Var.C1(1);
                        }
                        i8Var.h1(g9.o(qVarC.field_user));
                        qVarC.field_msglocalid = (int) g9.x(i8Var);
                        r.f(qVarC);
                    }
                }
                l.da().c();
                z16 = true;
            }
            this.f332725d = "";
        }
        this.f332727f = -1;
        return z16;
    }
}
