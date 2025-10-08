package vl1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.chromium.net.NetError;

/* loaded from: classes10.dex */
public final class g implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f384227d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f384228e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f384229f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f384230g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f384231h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f384232i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f384233m;

    public g(String str, ArrayList arrayList, CancellationSignal cancellationSignal, boolean z16, kotlin.jvm.internal.g0 g0Var, kotlin.jvm.internal.g0 g0Var2, kotlin.jvm.internal.g0 g0Var3) {
        this.f384227d = str;
        this.f384228e = arrayList;
        this.f384229f = cancellationSignal;
        this.f384230g = z16;
        this.f384231h = g0Var;
        this.f384232i = g0Var2;
        this.f384233m = g0Var3;
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws Exception {
        String strD0;
        ArrayList arrayList;
        kotlin.jvm.internal.g0 g0Var = this.f384232i;
        kotlin.jvm.internal.g0 g0Var2 = this.f384231h;
        ArrayList arrayList2 = this.f384228e;
        String str = this.f384227d;
        try {
            m0.f384259a.b();
            if (x.d(x.f384279a, str)) {
                int size = arrayList2.size();
                long j16 = -1;
                int i16 = 0;
                while (true) {
                    if (i16 >= size) {
                        break;
                    }
                    String str2 = ((a) arrayList2.get(i16)).f384208b;
                    long j17 = ((a) arrayList2.get(i16)).f384207a;
                    CancellationSignal cancellationSignal = this.f384229f;
                    if (cancellationSignal != null && cancellationSignal.isCanceled()) {
                        m2.e("MicroMsg.CalcWxNewService", "cs isCanceled, stop linkify", null);
                        x.f384287i = true;
                        break;
                    }
                    x xVar = x.f384279a;
                    if (!x.d(xVar, str2) || (strD0 = xl1.h.D0(str2)) == null) {
                        arrayList = arrayList2;
                    } else if (kotlin.jvm.internal.o.b(str, strD0)) {
                        arrayList = arrayList2;
                        j16 = j17;
                    } else {
                        arrayList = arrayList2;
                        int iF = m0.f384259a.f(str, strD0, this.f384230g);
                        if (iF < 0) {
                            m2.j("MicroMsg.CalcWxNewService", "Linkify Failed ret = " + iF, null);
                            throw new RuntimeException("Linkify Failed ret = " + iF);
                        }
                        if (iF != 2) {
                            if (iF == 200 || iF == 2000) {
                                g0Var2.f292780d++;
                                g0Var.f292780d += this.f384233m.f292780d;
                                xVar.l().O0(ph5.c0.i(Long.valueOf(j17), Long.valueOf(j16)));
                            }
                        } else if (j16 >= 0) {
                            xVar.l().O0(ph5.b0.c(Long.valueOf(j16)));
                        }
                    }
                    i16++;
                    arrayList2 = arrayList;
                }
            }
            return oh5.f0.f319900a;
        } catch (Exception e16) {
            r4.G().putBoolean("LinkifyError", true);
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.c(26980, Integer.valueOf(NetError.ERR_CERT_COMMON_NAME_INVALID), 0, 0, e16.getMessage(), "", 0);
            fVar.c(26980, 201, Long.valueOf(g0Var2.f292780d), Long.valueOf(g0Var.f292780d), this.f384227d, "", 0);
            throw e16;
        }
    }
}
