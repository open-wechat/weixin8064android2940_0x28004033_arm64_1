package j62;

import com.tencent.mm.protobuf.g;
import k32.u0;
import kotlin.jvm.internal.o;
import wq4.ns0;
import wq4.z92;

/* loaded from: classes.dex */
public final class b extends u0 {

    /* renamed from: e */
    public static final b f277624e = new b();

    /* renamed from: f */
    public static final String f277625f = "Finder.FinderLiveNotifyRejectService";

    @Override // k32.u0
    public g f(Object obj) {
        z92 cmdBufItem = (z92) obj;
        o.g(cmdBufItem, "cmdBufItem");
        return g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 16;
    }

    @Override // k32.u0
    public String p() {
        return f277625f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        z92 cmdBufItem = (z92) obj;
        o.g(username, "username");
        o.g(cmdBufItem, "cmdBufItem");
        o.g(cmdRef, "cmdRef");
        cmdRef.getInteger(1);
    }
}
