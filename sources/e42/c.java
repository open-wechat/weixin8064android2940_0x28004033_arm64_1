package e42;

import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class c extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f218454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f218455e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, String str) {
        super(1);
        this.f218454d = eVar;
        this.f218455e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        e eVar = this.f218454d;
        eVar.f218462y = false;
        StringBuilder sb6 = new StringBuilder("\u5931\u8d25 ");
        sb6.append(this.f218455e);
        sb6.append(' ');
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(' ');
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        eVar.r0(sb6.toString());
        return f0.f319900a;
    }
}
