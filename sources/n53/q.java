package n53;

import com.tencent.unit_rc.BaseObject;
import gf5.ew;
import gf5.l30;

/* loaded from: classes2.dex */
public final class q extends BaseObject implements k {

    /* renamed from: h, reason: collision with root package name */
    public static final p f308980h = new p(null);

    /* renamed from: d, reason: collision with root package name */
    public di5.l f308981d;

    /* renamed from: e, reason: collision with root package name */
    public di5.l f308982e;

    /* renamed from: f, reason: collision with root package name */
    public di5.p f308983f;

    /* renamed from: g, reason: collision with root package name */
    public di5.l f308984g;

    @Override // n53.k
    public void D(int i16, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        di5.p pVar = this.f308983f;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(i16), errMsg);
        }
    }

    @Override // n53.k
    public void a(boolean z16) {
        di5.l lVar = this.f308981d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z16));
        }
    }

    @Override // n53.k
    public void d(byte[] result) {
        kotlin.jvm.internal.o.g(result, "result");
    }

    @Override // n53.k
    public void f(int i16) {
        di5.l lVar = this.f308982e;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i16));
        }
    }

    @Override // n53.k
    public void k0(ew result) {
        kotlin.jvm.internal.o.g(result, "result");
        di5.l lVar = this.f308984g;
        if (lVar != null) {
            lVar.invoke(result);
        }
    }

    @Override // n53.k
    public void v(l30[] result) {
        kotlin.jvm.internal.o.g(result, "result");
    }
}
