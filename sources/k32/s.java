package k32;

import com.tencent.mm.autogen.events.FeedStickyEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;
import wq4.ns0;
import wq4.oa2;

/* loaded from: classes2.dex */
public final class s extends u0 {

    /* renamed from: e */
    public static final s f286048e = new s();

    /* renamed from: f */
    public static final String f286049f = "Finder.FinderModProfileStickySetting";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        oa2 cmdBufItem = (oa2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 12;
    }

    @Override // k32.u0
    public String p() {
        return f286049f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        oa2 cmdBufItem = (oa2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        int integer = cmdRef.getInteger(1);
        m2.j(f286049f, "retcode:" + integer, null);
        if (integer == 0) {
            int iE = cmdBufItem.getInteger(1) == 0 ? kc.e() : 0;
            FinderItem finderItemH = cl2.k.f24702a.h(cmdBufItem.getLong(0));
            if (finderItemH != null) {
                finderItemH.setStickyTime(iE);
            }
            FeedStickyEvent feedStickyEvent = new FeedStickyEvent();
            feedStickyEvent.f51599g.f213265a = 1000;
            cmdBufItem.getLong(0);
            feedStickyEvent.e();
        }
    }
}
