package k32;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.lf2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class u extends u0 {

    /* renamed from: e, reason: collision with root package name */
    public static final u f286060e = new u();

    /* renamed from: f, reason: collision with root package name */
    public static final String f286061f = "FinderModTeenagerSetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        lf2 cmdBufItem = (lf2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 25;
    }

    @Override // k32.u0
    public String p() {
        return f286061f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        lf2 cmdBufItem = (lf2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        StringBuilder sb6 = new StringBuilder("handleUpdateResult: ret=");
        sb6.append(cmdRef.getInteger(1));
        sb6.append(", flag=");
        long j16 = cmdBufItem.getLong(2);
        wk5.a.a(2);
        String string = Long.toString(j16, 2);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append(", birth_year=");
        sb6.append(cmdBufItem.getInteger(0));
        sb6.append(", birth_month=");
        sb6.append(cmdBufItem.getInteger(1));
        m2.j(f286061f, sb6.toString(), null);
    }
}
