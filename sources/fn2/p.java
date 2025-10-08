package fn2;

import java.util.ArrayList;
import ph5.n0;

/* loaded from: classes14.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f232161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f232162e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f232163f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(y yVar, String str, long j16) {
        super(0);
        this.f232161d = yVar;
        this.f232162e = str;
        this.f232163f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = (h) this.f232161d.f232203c.get(this.f232162e);
        if (hVar != null && !hVar.f232106c) {
            ArrayList arrayList = hVar.f232109f;
            if (!arrayList.isEmpty()) {
                e eVar = (e) n0.g0(arrayList);
                if (!eVar.A) {
                    long j16 = this.f232163f;
                    if (j16 > 50) {
                        eVar.R.add(Integer.valueOf((int) (j16 / 100)));
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
