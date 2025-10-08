package n23;

import oh5.f0;
import q23.h1;

/* loaded from: classes8.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f308354d;

    /* renamed from: e */
    public final /* synthetic */ o23.d f308355e;

    /* renamed from: f */
    public final /* synthetic */ String f308356f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(t tVar, o23.d dVar, String str) {
        super(0);
        this.f308354d = tVar;
        this.f308355e = dVar;
        this.f308356f = str;
    }

    @Override // di5.a
    public Object invoke() {
        o23.d dVar;
        t tVar = this.f308354d;
        o23.d dVar2 = this.f308355e;
        String str = this.f308356f;
        synchronized (tVar) {
            if (!(((h1) ((o23.c) dVar2)).R.size() > 0) && (dVar = (o23.d) tVar.f308372h.remove(str)) != null) {
                dVar.l(1);
            }
        }
        return f0.f319900a;
    }
}
