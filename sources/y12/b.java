package y12;

import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class b extends jq1.f {

    /* renamed from: e */
    public static final a f428735e = new a(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String key) {
        super(key);
        o.g(key, "key");
    }

    @Override // jq1.f
    public boolean d() {
        Object obj = this.f282108b;
        if (obj == null) {
            return false;
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (!(fVar != null && fVar.f66520a == 0)) {
            return false;
        }
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        return fVar2 != null && fVar2.f66521b == 0;
    }
}
