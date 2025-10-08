package b24;

import ah0.v;
import di5.r;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class l extends q implements r {

    /* renamed from: d */
    public static final l f11343d = new l();

    public l() {
        super(4);
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj).longValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        String fromUser = (String) obj3;
        String storyOwner = (String) obj4;
        kotlin.jvm.internal.o.g(fromUser, "fromUser");
        kotlin.jvm.internal.o.g(storyOwner, "storyOwner");
        v.K("ContactSyncFetcher_checkContactState", true, new k(jLongValue, zBooleanValue, storyOwner, fromUser));
        return f0.f319900a;
    }
}
