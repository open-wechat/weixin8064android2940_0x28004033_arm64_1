package ou4;

import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes10.dex */
public final class i extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f322566d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(2);
        this.f322566d = jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String type = (String) obj;
        String path = (String) obj2;
        o.g(type, "type");
        o.g(path, "path");
        f fVar = new f();
        j jVar = this.f322566d;
        String str = jVar.f322568a;
        o.g(str, "<set-?>");
        fVar.f322559a = str;
        fVar.f322560b = jVar.f322569b;
        fVar.f322561c = type;
        fVar.f322562d = path;
        return fVar;
    }
}
