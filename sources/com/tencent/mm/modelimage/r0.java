package com.tencent.mm.modelimage;

import com.tencent.mm.repairer.config.msgsend.RepairerConfigSendingImgMarkFail;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import r53.i3;

/* loaded from: classes7.dex */
public class r0 implements com.tencent.mm.modelbase.v0, d30.f0 {

    /* renamed from: p, reason: collision with root package name */
    public static final Set f67037p = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public k30.b f67038d;

    /* renamed from: e, reason: collision with root package name */
    public final x0 f67039e;

    /* renamed from: f, reason: collision with root package name */
    public final Queue f67040f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f67041g;

    /* renamed from: h, reason: collision with root package name */
    public int f67042h;

    /* renamed from: i, reason: collision with root package name */
    public long f67043i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f67044m;

    /* renamed from: n, reason: collision with root package name */
    public final eo.j f67045n;

    /* renamed from: o, reason: collision with root package name */
    public final e4 f67046o;

    public r0() {
        LinkedList linkedList = new LinkedList();
        this.f67038d = null;
        this.f67039e = new x0(this);
        this.f67040f = new LinkedList();
        this.f67041g = false;
        this.f67042h = 0;
        this.f67043i = 0L;
        this.f67044m = false;
        this.f67045n = new eo.j();
        rg0.j1.i();
        this.f67046o = new e4(rg0.j1.e().a(), (d4) new t0(this), false);
        linkedList.clear();
    }

    public static boolean a(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgService", "remove Run %s", Long.valueOf(j16));
        return ((HashSet) f67037p).remove(Long.valueOf(j16));
    }

    public static void c(long j16, g73.c errStruct) {
        i8 i8VarCh;
        Long lValueOf = Long.valueOf(j16);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImgService", "setImgError, %d, stack = %s", lValueOf, new c4());
        e0 e0VarI2 = c2.ya().i2(Long.valueOf(j16));
        if (e0VarI2.f66876a <= 0) {
            return;
        }
        e0 e0VarC2 = c2.ya().c2(e0VarI2.f66876a);
        if (e0VarC2 != null) {
            e0VarC2.B(-1);
            c2.ya().a7(Long.valueOf(e0VarC2.f66876a), e0VarC2);
            i8VarCh = sn0.g0.ch(e0VarC2.f66889n, e0VarC2.f66891p);
        } else {
            e0VarI2.B(-1);
            c2.ya().a7(Long.valueOf(j16), e0VarI2);
            i8VarCh = sn0.g0.ch(e0VarI2.f66889n, e0VarI2.f66891p);
        }
        if (i8VarCh == null || i8VarCh.getMsgId() == 0) {
            return;
        }
        long msgId = i8VarCh.getMsgId();
        Map map = g73.b.f236582a;
        kotlin.jvm.internal.o.g(errStruct, "errStruct");
        g73.b.f236582a.put(Long.valueOf(msgId), errStruct);
        i8VarCh.C1(5);
        ql3.f.INSTANCE.idkeyStat(111L, 31L, 1L, true);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb((int) i8VarCh.getMsgId(), i8VarCh, true);
    }

    public static boolean d(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgService", "set Run %s", Long.valueOf(j16));
        return ((HashSet) f67037p).add(Long.valueOf(j16));
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, com.tencent.mm.modelbase.n1 n1Var) {
        r1 r1Var = (r1) n1Var;
        if (this.f67038d == null || r1Var == null || r1Var.R() == null) {
            return;
        }
        d30.o0 o0Var = new d30.o0();
        boolean z16 = x8.f182599a;
        String str = r1Var.M;
        if (str == null) {
            str = "";
        }
        int i16 = r1Var.f67065v;
        String strS = nt0.w1.s();
        if (strS == null) {
            strS = "";
        }
        String str2 = r1Var.G;
        if (str2 == null) {
            str2 = "";
        }
        k30.c cVar = new k30.c(new k30.g(str, i16, strS, str2, o0Var), k30.d.f285938e);
        cVar.f285930c = r1Var.R().getMsgId();
        float f16 = j17 > 0 ? j16 / j17 : 0.0f;
        if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        cVar.f285932e = f16;
        this.f67038d.W(cVar);
    }

    public void b() {
        if (qy1.d.g().c(new RepairerConfigSendingImgMarkFail()) == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgService", "no need to run img service", null);
        } else {
            rg0.j1.i();
            rg0.j1.e().j(new s0(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00a4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.r0.e():void");
    }
}
