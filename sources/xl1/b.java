package xl1;

import com.tencent.mm.vfs.x1;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class b extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final b f424660d = new b();

    public b() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        h listFileIndies = (h) obj;
        String typeStr = (String) obj3;
        o.g(listFileIndies, "$this$listFileIndies");
        o.g((x1) obj2, "<anonymous parameter 0>");
        o.g(typeStr, "typeStr");
        listFileIndies.field_msgType = 3;
        if (!o.b(typeStr, oa.b.ORIGIN)) {
            return Boolean.FALSE;
        }
        listFileIndies.field_msgSubType = 23;
        return Boolean.TRUE;
    }
}
