package g;

import com.tencent.mm.storage.p3;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes15.dex */
public final class d extends q implements l {
    public static final d C = new d();

    public d() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        p3 conversation = (p3) obj;
        o.g(conversation, "conversation");
        return Boolean.valueOf(!(s53.a.b(conversation, 4, 0L) != 0));
    }
}
