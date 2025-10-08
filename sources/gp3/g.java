package gp3;

import java.util.Map;

/* loaded from: classes9.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.i f255153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f255154e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(com.tencent.mm.protobuf.i iVar, Map map) {
        super(0);
        this.f255153d = iVar;
        this.f255154e = map;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.protobuf.j jVar = this.f255153d.f181697a;
        Class cls = jVar.f181703e;
        return "[277]Unknown type: " + jVar + " [type]" + (cls != null ? cls.getSimpleName() : null) + ", [xmlMap]: " + this.f255154e;
    }
}
