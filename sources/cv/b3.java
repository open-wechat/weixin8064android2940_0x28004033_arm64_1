package cv;

import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import com.tencent.pigeon.biz_base.OftenReadAccountInfo;
import r53.i3;

/* loaded from: classes12.dex */
public final class b3 {

    /* renamed from: a, reason: collision with root package name */
    public static final b3 f206188a = new b3();

    public final OftenReadAccountInfo a(String userName, boolean z16) {
        kotlin.jvm.internal.o.g(userName, "userName");
        OftenReadAccountInfo oftenReadAccountInfo = new OftenReadAccountInfo(w0.f206343a.f(userName), null, null, 6, null);
        i8 i8VarB6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().b6(userName);
        if (i8VarB6 == null) {
            return oftenReadAccountInfo;
        }
        OftenReadAccountInfo oftenReadAccountInfoCopy$default = OftenReadAccountInfo.copy$default(oftenReadAccountInfo, null, null, Long.valueOf(i8VarB6.getCreateTime()), 3, null);
        p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().p(userName);
        if ((p3VarP != null ? p3VarP.g1() : 0) <= 0) {
            return oftenReadAccountInfoCopy$default;
        }
        long jU = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().u(userName);
        if (z16) {
            return p3VarP.g1() > bu0.x2.Sa().r1(jU) ? OftenReadAccountInfo.copy$default(oftenReadAccountInfoCopy$default, null, Boolean.TRUE, null, 5, null) : oftenReadAccountInfoCopy$default;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - i8VarB6.getCreateTime();
        if (cl1.n.f24656a <= 0) {
            cl1.n.f24656a = 43200000L;
        }
        if (jCurrentTimeMillis < cl1.n.f24656a) {
            return p3VarP.g1() > bu0.x2.Sa().r1(jU) ? OftenReadAccountInfo.copy$default(oftenReadAccountInfoCopy$default, null, Boolean.TRUE, null, 5, null) : oftenReadAccountInfoCopy$default;
        }
        return oftenReadAccountInfoCopy$default;
    }
}
