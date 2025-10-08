package j62;

import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import k32.u0;
import kotlin.jvm.internal.o;
import wq4.ns0;
import wq4.p92;

/* loaded from: classes.dex */
public final class a extends u0 {

    /* renamed from: e */
    public static final a f277622e = new a();

    /* renamed from: f */
    public static final String f277623f = "Finder.FinderLiveCustomNotifyRejectService";

    @Override // k32.u0
    public g f(Object obj) {
        p92 cmdBufItem = (p92) obj;
        o.g(cmdBufItem, "cmdBufItem");
        return g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 28;
    }

    @Override // k32.u0
    public String p() {
        return f277623f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        p92 cmdBufItem = (p92) obj;
        o.g(username, "username");
        o.g(cmdBufItem, "cmdBufItem");
        o.g(cmdRef, "cmdRef");
        m2.j(f277623f, "retcode:" + cmdRef.getInteger(1), null);
    }
}
