package j21;

import com.tencent.mm.app.z3;

/* loaded from: classes8.dex */
public final class i implements z3 {
    @Override // com.tencent.mm.app.z3
    public void a(Thread crashThread, String str, Throwable thr) {
        kotlin.jvm.internal.o.g(crashThread, "crashThread");
        kotlin.jvm.internal.o.g(thr, "thr");
        j jVar = j.f276192a;
        jVar.b();
        jVar.a(j.f276194c);
    }

    @Override // com.tencent.mm.app.z3
    public void e(int i16, String str) {
        j jVar = j.f276192a;
        jVar.b();
        jVar.a(j.f276195d);
    }
}
