package n53;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import g32.i4;
import gf5.bb;
import wq4.al2;
import wq4.o41;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f308985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f308986e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f308987f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f308988g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ byte[] f308989h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ byte[] f308990i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f308991m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f308992n;

    public q0(byte[] bArr, int i16, String str, int i17, byte[] bArr2, byte[] bArr3, int i18, di5.l lVar) {
        this.f308985d = bArr;
        this.f308986e = i16;
        this.f308987f = str;
        this.f308988g = i17;
        this.f308989h = bArr2;
        this.f308990i = bArr3;
        this.f308991m = i18;
        this.f308992n = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] finderObjectBytes = this.f308985d;
        kotlin.jvm.internal.o.g(finderObjectBytes, "finderObjectBytes");
        String fromSessionId = this.f308987f;
        kotlin.jvm.internal.o.g(fromSessionId, "fromSessionId");
        byte[] lastBuffer = this.f308989h;
        kotlin.jvm.internal.o.g(lastBuffer, "lastBuffer");
        byte[] longVideoPlayerContextBytes = this.f308990i;
        kotlin.jvm.internal.o.g(longVideoPlayerContextBytes, "longVideoPlayerContextBytes");
        di5.l callback = this.f308992n;
        kotlin.jvm.internal.o.g(callback, "callback");
        StringBuilder sb6 = new StringBuilder("fetchRelatedList start pullType:");
        int i16 = this.f308988g;
        sb6.append(i16);
        sb6.append(", commentScene:");
        int i17 = this.f308991m;
        sb6.append(i17);
        m2.j("MicroMsg.NativeCgiJavaStatic", sb6.toString(), null);
        al2 al2Var = new al2();
        al2Var.set(5, Integer.valueOf(i17));
        al2Var.set(0, fromSessionId);
        FinderObject finderObject = new FinderObject();
        finderObject.parseFrom(finderObjectBytes);
        long id6 = finderObject.getId();
        o41 o41Var = new o41();
        o41Var.set(3, Long.valueOf(finderObject.getId()));
        String objectNonceId = finderObject.getObjectNonceId();
        if (objectNonceId == null) {
            objectNonceId = "";
        }
        o41Var.set(7, objectNonceId);
        o41Var.set(4, 301);
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(w6.class).a(to2.c0.class)).C3();
        o41Var.set(5, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        o41Var.set(6, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        o41Var.set(2, new com.tencent.mm.protobuf.g(lastBuffer, 0, lastBuffer.length));
        i4 i4Var = i4.f235504a;
        o41Var.set(1, i4Var.b(3688, al2Var));
        int i18 = this.f308986e;
        o41Var.set(9, Integer.valueOf(i18));
        o41Var.set(17, null);
        o41Var.set(18, fromSessionId);
        o41Var.set(28, Integer.valueOf(i16));
        i4Var.h((rq0) o41Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(i18), Long.valueOf(id6))), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = o41Var;
        lVar.f66575b = new bb();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetrelatedlist";
        lVar.f66577d = 3688;
        c3.d(lVar.a(), new r0(i16, callback), false);
    }
}
