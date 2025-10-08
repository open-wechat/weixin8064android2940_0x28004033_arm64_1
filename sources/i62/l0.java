package i62;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.n6;
import com.tencent.mm.feature.emoji.l2;
import md2.j4;
import md2.k4;
import nt0.w1;
import qb2.fd;
import wq4.ac1;
import wq4.sd1;
import wq4.sh2;
import wq4.th1;
import wq4.xa1;
import zd2.v0;

/* loaded from: classes3.dex */
public final class l0 {
    public l0(kotlin.jvm.internal.i iVar) {
    }

    public final xa1 a(fd msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        xa1 xa1Var = new xa1();
        xa1Var.set(3, Long.valueOf(msg.l()));
        xa1Var.set(1, 20008);
        xa1Var.set(2, j4.f304079a.m());
        return xa1Var;
    }

    public final xa1 b(tb2.e liveData, IEmojiInfo emojiInfo, boolean z16) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        xa1 xa1Var = new xa1();
        ac1 ac1Var = new ac1();
        ac1Var.set(0, emojiInfo.getMd5());
        if (z16) {
            ac1Var.set(1, ((l2) ((n6) bv4.n0.c(n6.class))).da(emojiInfo));
        }
        xa1Var.set(4, com.tencent.mm.protobuf.g.b(ac1Var.toByteArray()));
        xa1Var.set(1, 20124);
        xa1Var.set(2, w1.s() + System.currentTimeMillis());
        th1 th1Var = new th1();
        k4 k4Var = k4.f304092a;
        th1Var.set(0, k4Var.o0(liveData));
        th1Var.set(11, ((v0) liveData.a(v0.class)).f444155h);
        th1Var.set(7, Integer.valueOf(k4Var.h0()));
        xa1Var.set(13, th1Var);
        return xa1Var;
    }

    public final xa1 c(tb2.e liveData, th1 atUser, long j16, String replyContent, String str, int i16, String productId) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(atUser, "atUser");
        kotlin.jvm.internal.o.g(replyContent, "replyContent");
        kotlin.jvm.internal.o.g(productId, "productId");
        xa1 xa1Var = new xa1();
        xa1Var.set(0, atUser);
        th1 th1Var = new th1();
        k4 k4Var = k4.f304092a;
        th1Var.set(0, k4Var.o0(liveData));
        th1Var.set(11, ((v0) liveData.a(v0.class)).f444155h);
        th1Var.set(7, Integer.valueOf(k4Var.h0()));
        xa1Var.set(13, th1Var);
        sd1 sd1Var = new sd1();
        sd1Var.set(0, replyContent);
        sh2 sh2Var = new sh2();
        sh2Var.set(0, str);
        sd1Var.set(1, sh2Var);
        xa1Var.set(4, com.tencent.mm.protobuf.g.b(sd1Var.toByteArray()));
        xa1Var.set(1, 20002);
        xa1Var.set(10, Integer.valueOf(i16));
        xa1Var.set(9, Integer.valueOf(i16 > 0 ? 1 : 0));
        xa1Var.set(2, j4.f304079a.m());
        xa1Var.set(3, Long.valueOf(j16));
        if (i16 == 4) {
            xa1Var.set(11, productId);
        }
        return xa1Var;
    }
}
