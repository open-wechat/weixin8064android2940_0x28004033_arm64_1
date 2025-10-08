package n23;

import oh5.f0;
import q23.b1;

/* loaded from: classes8.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f308363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f308364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f308365f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f308366g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, String str, String str2, String str3) {
        super(0);
        this.f308363d = tVar;
        this.f308364e = str;
        this.f308365f = str2;
        this.f308366g = str3;
    }

    @Override // di5.a
    public Object invoke() {
        o23.d dVar = (o23.d) this.f308363d.f308372h.get(this.f308364e);
        if (dVar != null) {
            ((b1) dVar).M(this.f308365f, this.f308366g);
        }
        return f0.f319900a;
    }
}
