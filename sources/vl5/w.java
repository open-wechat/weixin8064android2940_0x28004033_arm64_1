package vl5;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes14.dex */
public class w extends ql5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f384545e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f384546f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y f384547g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar, String str, Object[] objArr, boolean z16, m0 m0Var) {
        super(str, objArr);
        this.f384547g = yVar;
        this.f384545e = z16;
        this.f384546f = m0Var;
    }

    @Override // ql5.b
    public void a() {
        int i16;
        g0[] g0VarArr;
        long j16;
        y yVar = this.f384547g;
        boolean z16 = this.f384545e;
        m0 m0Var = this.f384546f;
        synchronized (yVar.f384550f.A) {
            synchronized (yVar.f384550f) {
                try {
                    int iA = yVar.f384550f.f384569y.a();
                    if (z16) {
                        m0 m0Var2 = yVar.f384550f.f384569y;
                        m0Var2.f384520a = 0;
                        Arrays.fill(m0Var2.f384521b, 0);
                    }
                    m0 m0Var3 = yVar.f384550f.f384569y;
                    m0Var3.getClass();
                    for (int i17 = 0; i17 < 10; i17++) {
                        boolean z17 = true;
                        if (((1 << i17) & m0Var.f384520a) == 0) {
                            z17 = false;
                        }
                        if (z17) {
                            m0Var3.b(i17, m0Var.f384521b[i17]);
                        }
                    }
                    int iA2 = yVar.f384550f.f384569y.a();
                    g0VarArr = null;
                    if (iA2 == -1 || iA2 == iA) {
                        j16 = 0;
                    } else {
                        j16 = iA2 - iA;
                        if (!yVar.f384550f.f384553f.isEmpty()) {
                            g0VarArr = (g0[]) ((LinkedHashMap) yVar.f384550f.f384553f).values().toArray(new g0[yVar.f384550f.f384553f.size()]);
                        }
                    }
                } finally {
                }
            }
            try {
                z zVar = yVar.f384550f;
                zVar.A.a(zVar.f384569y);
            } catch (IOException unused) {
                yVar.f384550f.b();
            }
        }
        if (g0VarArr != null) {
            for (g0 g0Var : g0VarArr) {
                synchronized (g0Var) {
                    g0Var.f384476b += j16;
                    if (j16 > 0) {
                        g0Var.notifyAll();
                    }
                }
            }
        }
        ((ThreadPoolExecutor) z.D).execute(new x(yVar, "OkHttp %s settings", yVar.f384550f.f384554g));
    }
}
