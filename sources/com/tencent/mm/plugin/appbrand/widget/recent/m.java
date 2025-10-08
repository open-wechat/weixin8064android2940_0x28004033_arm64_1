package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.c6;
import com.tencent.mm.plugin.appbrand.appusage.z5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class m extends d implements z5 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z5 f86736g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(z5 delegate) {
        super(delegate);
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f86736g = delegate;
    }

    @Override // ht4.j0
    public void add(ht4.o0 o0Var) {
        if (o0Var != null) {
            b(o0Var);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.d
    public void f(ht4.o0 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        ((z5) this.f86681d).add(listener);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.d
    public void l(String str, ht4.u0 eventData) {
        kotlin.jvm.internal.o.g(eventData, "eventData");
        zq.g.b(c6.class, new l(str, eventData));
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.z5
    public List m0(int i16) {
        return (List) o(Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.d
    public Object p(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        Iterator itA = kotlin.jvm.internal.c.a(args);
        z5 z5Var = (z5) this.f86681d;
        Object next = ((kotlin.jvm.internal.b) itA).next();
        kotlin.jvm.internal.o.e(next, "null cannot be cast to non-null type kotlin.Int");
        List listM0 = z5Var.m0(((Integer) next).intValue());
        if (listM0 == null) {
            listM0 = ph5.p0.f327427d;
        }
        int i16 = 0;
        for (Object obj : listM0) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            LocalUsageInfo localUsageInfo = (LocalUsageInfo) obj;
            if (i16 < 8) {
                m2.j("MicroMsg.AppBrandCommonUsedStorageWidgetCache", "[queryByDelegate] name=%s iconUrl=%s", localUsageInfo.f71958h, localUsageInfo.f71961n);
            }
            i16 = i17;
        }
        return listM0;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.z5
    public boolean p0(String str, int i16) {
        return this.f86736g.p0(str, i16);
    }
}
