package cl2;

import com.tencent.mm.app.z3;

/* loaded from: classes4.dex */
public final class o0 implements z3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f24722d;

    public o0(di5.p pVar) {
        this.f24722d = pVar;
    }

    @Override // com.tencent.mm.app.z3
    public void a(Thread crashThread, String str, Throwable thr) {
        kotlin.jvm.internal.o.g(crashThread, "crashThread");
        kotlin.jvm.internal.o.g(thr, "thr");
        this.f24722d.invoke(str, thr);
    }

    @Override // com.tencent.mm.app.z3
    public void e(int i16, String str) {
    }
}
