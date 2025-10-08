package ve;

import java.util.ArrayList;
import java.util.List;
import ph5.n0;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f381185d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar) {
        super(0);
        this.f381185d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = new ArrayList();
        List<t> list = this.f381185d.f381188a;
        t tVar = new t("", 0L, 0L, "");
        long j16 = 0;
        for (t tVar2 : list) {
            long j17 = tVar2.f381219b;
            long j18 = tVar.f381220c;
            long j19 = j17 - j18;
            j16 += j19;
            arrayList.add(new c(j19, j18, j17));
            tVar = tVar2;
        }
        return new a(j16, n0.C0(arrayList));
    }
}
