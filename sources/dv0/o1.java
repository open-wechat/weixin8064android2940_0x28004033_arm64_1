package dv0;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class o1 {

    /* renamed from: a */
    public com.tencent.mm.modelbase.n1 f216394a;

    /* renamed from: b */
    public long f216395b;

    public final boolean a() {
        if (this.f216394a == null) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("SendMsgCgiFactory", "[execute] cgi is null. %s", new c4());
        }
        Objects.requireNonNull(this.f216394a);
        return ((rg0.n) c3.f66498b).f345564a.f345592b.h(this.f216394a, 0);
    }
}
