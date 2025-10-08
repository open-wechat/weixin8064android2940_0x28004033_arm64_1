package ff2;

import java.util.HashSet;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class e implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ String f228668a;

    public e(String str) {
        this.f228668a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        f fVar2 = f.f228669a;
        o.d(fVar);
        String str = this.f228668a;
        fVar2.g(str, fVar);
        return Boolean.valueOf(((HashSet) f.f228671c).remove(str));
    }
}
