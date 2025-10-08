package qa5;

import com.tencent.cso.CsoLoader;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class j extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j f334116d = new j();

    public j() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        o.h(it, "it");
        ArrayList arrayList = new ArrayList();
        arrayList.add(it);
        Object obj2 = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/xeffect/XEffectLib$libLoader$1", "invoke", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj2, "com/tencent/mm/xeffect/XEffectLib$libLoader$1", "invoke", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        return f0.f319900a;
    }
}
