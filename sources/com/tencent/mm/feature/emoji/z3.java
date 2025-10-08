package com.tencent.mm.feature.emoji;

import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

@cv4.b
/* loaded from: classes4.dex */
public final class z3 extends bv4.w implements com.tencent.mm.feature.emoji.api.r6 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f62742d = oh5.h.a(new y3(this));

    public String aa(String md52) throws InterruptedException {
        kotlin.jvm.internal.o.g(md52, "md5");
        EmojiInfo emojiInfoX1 = com.tencent.mm.storage.r4.f().c().X1(md52);
        if (emojiInfoX1 == null) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        up.h.f374649a.e(emojiInfoX1, new x3(countDownLatch));
        countDownLatch.await();
        String str = emojiInfoX1.X0() + "_gif";
        if (com.tencent.mm.vfs.w6.l(str) > 0) {
            return str;
        }
        com.tencent.mm.vfs.w6.S(str, ((q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).aa(emojiInfoX1));
        return str;
    }

    public final LinkedList da() {
        return (LinkedList) ((oh5.n) this.f62742d).getValue();
    }

    public final void fa(List list) {
        uu4.x xVarE = com.tencent.mm.storage.r4.f().e();
        byte[] bytes = ph5.n0.e0(list, "_", null, null, 0, null, null, 62, null).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        xVarE.getClass();
        xVarE.replace(new uu4.w("cache_type_send_list", bytes));
    }
}
