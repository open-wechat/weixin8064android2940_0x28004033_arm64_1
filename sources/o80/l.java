package o80;

import com.tencent.mm.storage.i8;
import dv0.c1;
import dv0.d1;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import sn0.g0;

/* loaded from: classes7.dex */
public final class l {

    /* renamed from: a */
    public static final l f317306a = new l();

    /* JADX WARN: Removed duplicated region for block: B:105:0x00bf A[Catch: all -> 0x00e5, TryCatch #0 {, blocks: (B:102:0x00a3, B:103:0x00b6, B:105:0x00bf, B:107:0x00c9, B:109:0x00d3, B:111:0x00d9), top: B:121:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00d3 A[Catch: all -> 0x00e5, TryCatch #0 {, blocks: (B:102:0x00a3, B:103:0x00b6, B:105:0x00bf, B:107:0x00c9, B:109:0x00d3, B:111:0x00d9), top: B:121:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(int r12, com.tencent.mm.storage.i8 r13, int r14) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o80.l.b(int, com.tencent.mm.storage.i8, int):void");
    }

    public final void a(i8 msg, int i16) {
        c1 c1Var;
        o.g(msg, "msg");
        i8 i8VarN = g0.U0.n(msg.V0(), msg.getMsgId());
        HashMap map = d1.f216285a;
        HashMap map2 = d1.f216285a;
        synchronized (map2) {
            c1Var = i8VarN != null ? (c1) map2.get(new g73.a(i8VarN.getMsgId(), i8VarN.V0())) : null;
        }
        boolean z16 = false;
        if (c1Var != null && c1Var.f216270d) {
            z16 = true;
        }
        b(z16 ? 3 : 2, i8VarN, i16);
    }
}
