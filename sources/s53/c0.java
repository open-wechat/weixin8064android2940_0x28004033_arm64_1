package s53;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class c0 {

    /* renamed from: e, reason: collision with root package name */
    public static final r4 f351939e = r4.H("db_max_id_record");

    /* renamed from: a, reason: collision with root package name */
    public long f351940a;

    /* renamed from: b, reason: collision with root package name */
    public final b0[] f351941b;

    /* renamed from: c, reason: collision with root package name */
    public final int f351942c;

    /* renamed from: d, reason: collision with root package name */
    public final String f351943d;

    public c0(int i16, String str, b0[] b0VarArr) {
        nh5.a.g(null, str != null && str.length() > 0);
        this.f351943d = str;
        nh5.a.g(null, b0VarArr.length == 3);
        b0 b0Var = b0VarArr[0];
        nh5.a.g(null, b0Var.f351937b >= b0Var.f351936a);
        b0 b0Var2 = b0VarArr[1];
        nh5.a.g(null, b0Var2.f351937b >= b0Var2.f351936a);
        nh5.a.g(null, b0VarArr[1].f351936a >= b0VarArr[0].f351937b);
        b0 b0Var3 = b0VarArr[2];
        long j16 = b0Var3.f351937b;
        if (j16 != -1 || b0Var3.f351936a != -1) {
            nh5.a.g(null, j16 >= b0Var3.f351936a);
            nh5.a.g(null, b0VarArr[2].f351936a >= b0VarArr[1].f351937b);
        }
        this.f351941b = b0VarArr;
        this.f351942c = i16;
        this.f351940a = b0VarArr[0].f351936a;
    }

    public static b0[] a(long j16, long j17, long j18, long j19, long j26, long j27) {
        b0 b0Var = new b0(null);
        b0Var.f351936a = j16;
        b0Var.f351937b = j17;
        b0 b0Var2 = new b0(null);
        b0Var2.f351936a = j18;
        b0Var2.f351937b = j19;
        b0 b0Var3 = new b0(null);
        b0Var3.f351936a = j26;
        b0Var3.f351937b = j27;
        return new b0[]{b0Var, b0Var2, b0Var3};
    }

    public synchronized void b(i8 i8Var) {
        long j16 = this.f351940a;
        b0[] b0VarArr = this.f351941b;
        if (j16 == b0VarArr[0].f351937b) {
            this.f351940a = b0VarArr[1].f351936a;
            ql3.f.INSTANCE.idkeyStat(111L, 251L, 1L, false);
        } else if (j16 == b0VarArr[1].f351937b) {
            this.f351940a = b0VarArr[2].f351936a;
        } else {
            this.f351940a = j16 + 1;
        }
        if (!vs4.c.f385908d) {
            m2.j("MicroMsg.MsgTable", "incMsgLocalId %d  ", Long.valueOf(this.f351940a));
        }
        i8Var.setMsgId(this.f351940a);
        f351939e.putLong("msg." + this.f351943d, this.f351940a);
    }

    public boolean c(long j16) {
        for (b0 b0Var : this.f351941b) {
            if (j16 >= b0Var.f351936a && j16 <= b0Var.f351937b) {
                return true;
            }
        }
        return false;
    }
}
