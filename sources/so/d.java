package so;

import com.tencent.mm.sdk.platformtools.z;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class d extends q implements p {

    /* renamed from: d */
    public static final d f357638d = new d();

    public d() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        zb.c type = (zb.c) obj;
        String path = (String) obj2;
        o.g(type, "type");
        o.g(path, "path");
        oh5.g gVar = g.f357641a;
        String str = z.f182616a;
        if (type == zb.c.f443232d) {
            System.load(path);
        }
        return Boolean.FALSE;
    }
}
