package k32;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.events.FinderExposeInfoChangeEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dl.eb;
import fk2.f3;
import pp2.xa;
import wq4.ns0;
import wq4.u92;
import wq4.w92;
import wq4.x92;
import wq4.zd2;
import wq4.ze2;

/* loaded from: classes2.dex */
public final class z extends u0 {

    /* renamed from: e */
    public static final z f286074e = new z();

    /* renamed from: f */
    public static final String f286075f = "Finder.FinderModifyFeedSettingService";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        w92 modUserInfo = (w92) obj;
        kotlin.jvm.internal.o.g(modUserInfo, "modUserInfo");
        return com.tencent.mm.protobuf.g.b(modUserInfo.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 4;
    }

    @Override // k32.u0
    public String p() {
        return f286075f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        zd2 object_extend;
        ze2 ze2Var;
        w92 cmdBufItem = (w92) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        if (cmdBufItem.getInteger(1) == 6 && cmdBufItem.getLong(0) == 0) {
            x92 x92Var = new x92();
            com.tencent.mm.protobuf.g byteString = cmdRef.getByteString(3);
            if (byteString != null) {
                x92Var.parseFrom(byteString.g());
            }
            cmdBufItem.set(0, Long.valueOf(x92Var.getLong(0)));
        }
        cl2.k kVar = cl2.k.f24702a;
        FinderItem finderItemH = kVar.h(cmdBufItem.getLong(0));
        if (finderItemH != null) {
            if (cmdRef.getInteger(1) == 0) {
                int integer = cmdBufItem.getInteger(1);
                if (integer == 1) {
                    finderItemH.setComment_close(cmdBufItem.getInteger(2));
                    if (cmdBufItem.getInteger(2) == 2) {
                        finderItemH.addFuncFlag(2);
                    } else {
                        finderItemH.clearFuncFlag(2);
                    }
                    cl2.o.f24718a.d(cmdBufItem.getLong(0));
                } else if (integer == 2) {
                    finderItemH.setPrivate_flag(cmdBufItem.getInteger(2));
                } else if (integer == 4) {
                    ah0.v.V(new y(cmdBufItem, finderItemH));
                } else if (integer == 6 && (object_extend = finderItemH.getFeedObject().getObject_extend()) != null && (ze2Var = (ze2) object_extend.getCustom(29)) != null) {
                    ze2Var.set(0, 2);
                    if (ze2Var.getInteger(1) == 1) {
                        ze2Var.set(1, 2);
                    }
                }
            }
            FinderExposeInfoChangeEvent finderExposeInfoChangeEvent = new FinderExposeInfoChangeEvent();
            long id6 = finderItemH.getId();
            eb ebVar = finderExposeInfoChangeEvent.f51620g;
            ebVar.f212693a = id6;
            finderExposeInfoChangeEvent.e();
            f286074e.getClass();
            m2.j(f286075f, "FinderExposeInfoChangeEvent scene:" + cmdBufItem.getInteger(1) + " opType:" + cmdBufItem.getInteger(2) + ' ' + ebVar.f212693a + ' ' + finderItemH.getComment_close(), null);
            kVar.n(finderItemH, cl2.j.f24695g);
            FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
            feedUpdateEvent.f51600g.f213389a = finderItemH.field_id;
            feedUpdateEvent.e();
        }
    }

    public void s(long j16, String objectNonceId, boolean z16, xa xaVar) {
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        w92 w92Var = new w92();
        w92Var.set(0, Long.valueOf(j16));
        w92Var.set(1, 4);
        w92Var.set(2, Integer.valueOf(z16 ? 1 : 0));
        w92Var.set(3, objectNonceId);
        u0.r(this, w92Var, xaVar, false, false, null, null, 60, null);
    }

    public void t(long j16, FinderObject feedObj, String objectNonceId, u92 opType, xa xaVar) {
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(opType, "opType");
        boolean z16 = opType == u92.OpenComment;
        f3 f3Var = (f3) bv4.n0.c(f3.class);
        int i16 = z16 ? 2 : 1;
        f3Var.getClass();
        String str = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya() + ',' + i16 + ',' + f3Var.sa(feedObj.getId()) + ',' + feedObj.getUsername() + ',' + feedObj.getLikeCount() + ',' + feedObj.getCommentCount() + ',' + feedObj.getFriendLikeCount();
        m2.j("Finder.FinderReportLogic", "18952 " + str, null);
        ql3.f.INSTANCE.kvStat(18952, str);
        w92 w92Var = new w92();
        w92Var.set(0, Long.valueOf(j16));
        w92Var.set(1, 1);
        w92Var.set(2, Integer.valueOf(opType.f411423d));
        w92Var.set(3, objectNonceId);
        u0.r(this, w92Var, xaVar, false, false, null, null, 60, null);
    }

    public void u(long j16, FinderObject feedObj, String objectNonceId, boolean z16, xa xaVar) {
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        w92 w92Var = new w92();
        w92Var.set(0, Long.valueOf(j16));
        w92Var.set(1, 7);
        w92Var.set(2, Integer.valueOf(z16 ? 1 : 0));
        w92Var.set(3, objectNonceId);
        u0.r(this, w92Var, xaVar, false, false, null, null, 60, null);
    }

    public void v(long j16, String objectNonceId, boolean z16, xa xaVar) {
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        w92 w92Var = new w92();
        w92Var.set(0, Long.valueOf(j16));
        w92Var.set(1, 8);
        w92Var.set(2, Integer.valueOf(!z16 ? 1 : 0));
        w92Var.set(3, objectNonceId);
        u0.r(this, w92Var, xaVar, false, false, null, null, 60, null);
    }
}
