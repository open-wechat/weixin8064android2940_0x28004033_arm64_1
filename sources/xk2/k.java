package xk2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import rb2.c2;
import vk2.l1;
import wq4.b66;
import wq4.cu2;
import wq4.dq2;

/* loaded from: classes3.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f424436d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f424437e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f424438f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f424439g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ byte[] f424440h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f424441i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ cu2 f424442m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ l1 f424443n;

    public k(long j16, long j17, String str, String str2, byte[] bArr, String str3, cu2 cu2Var, l1 l1Var) {
        this.f424436d = j16;
        this.f424437e = j17;
        this.f424438f = str;
        this.f424439g = str2;
        this.f424440h = bArr;
        this.f424441i = str3;
        this.f424442m = cu2Var;
        this.f424443n = l1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strE;
        boolean z16 = k12.b.f285577e.u1().getInteger(4) == 3;
        long j16 = this.f424436d;
        long j17 = this.f424437e;
        String str = this.f424438f;
        String str2 = this.f424439g;
        if (z16) {
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            strE = np2.c.e(context);
        } else {
            strE = null;
        }
        String str3 = strE;
        com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(this.f424440h);
        LinkedList linkedList = new LinkedList();
        b66 b66Var = new b66();
        b66Var.set(0, 2);
        dq2 dq2Var = new dq2();
        cu2 cu2Var = this.f424442m;
        dq2Var.set(0, Long.valueOf(cu2Var.getLong(0)));
        b66Var.set(1, com.tencent.mm.protobuf.g.b(dq2Var.toByteArray()));
        linkedList.add(b66Var);
        new c2(j16, j17, str, str2, str3, gVarB, linkedList, this.f424441i, new m(this.f424436d, cu2Var, new WeakReference(this.f424443n)), null).j();
    }
}
