package fk2;

import wq4.gw4;
import wq4.u06;
import wq4.xj6;
import wq4.yq4;

/* loaded from: classes2.dex */
public final class b4 {
    public b4(kotlin.jvm.internal.i iVar) {
    }

    public final void a(StringBuffer sb6, String key, Integer num) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        kotlin.jvm.internal.o.g(key, "key");
        if (num != null && num.intValue() == 0) {
            return;
        }
        sb6.append(key + '=' + num + '\n');
    }

    public final void b(StringBuffer sb6, String key, Long l16) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        kotlin.jvm.internal.o.g(key, "key");
        if (l16 != null && l16.longValue() == 0) {
            return;
        }
        sb6.append(key + '=' + l16 + '\n');
    }

    public final void c(u06 stats, String tag) {
        kotlin.jvm.internal.o.g(stats, "stats");
        kotlin.jvm.internal.o.g(tag, "tag");
        StringBuffer stringBuffer = new StringBuffer("[Stats]\n");
        b4 b4Var = d4.f230249p0;
        b4Var.b(stringBuffer, "feedId", Long.valueOf(stats.getLong(0)));
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        xj6 xj6Var = (xj6) stats.getCustom(2);
        b4Var.a(stringBuffer, "vidPlayLen", xj6Var != null ? Integer.valueOf(xj6Var.getInteger(0)) : null);
        xj6 xj6Var2 = (xj6) stats.getCustom(2);
        b4Var.a(stringBuffer, "stayTime", xj6Var2 != null ? Integer.valueOf(xj6Var2.getInteger(1)) : null);
        xj6 xj6Var3 = (xj6) stats.getCustom(2);
        b4Var.b(stringBuffer, "stayTimeMs", xj6Var3 != null ? Long.valueOf(xj6Var3.getLong(2)) : null);
        xj6 xj6Var4 = (xj6) stats.getCustom(2);
        b4Var.b(stringBuffer, "vidPlayTimeMs", xj6Var4 != null ? Long.valueOf(xj6Var4.getLong(3)) : null);
        xj6 xj6Var5 = (xj6) stats.getCustom(2);
        b4Var.b(stringBuffer, "vidPlayingTimeMs", xj6Var5 != null ? Long.valueOf(xj6Var5.getLong(4)) : null);
        xj6 xj6Var6 = (xj6) stats.getCustom(2);
        b4Var.b(stringBuffer, "exposeTimeMs", xj6Var6 != null ? Long.valueOf(xj6Var6.getLong(5)) : null);
        xj6 xj6Var7 = (xj6) stats.getCustom(2);
        b4Var.b(stringBuffer, "startPlayTime", xj6Var7 != null ? Long.valueOf(xj6Var7.getLong(6)) : null);
        xj6 xj6Var8 = (xj6) stats.getCustom(2);
        b4Var.b(stringBuffer, "endPlayTime", xj6Var8 != null ? Long.valueOf(xj6Var8.getLong(7)) : null);
        xj6 xj6Var9 = (xj6) stats.getCustom(2);
        b4Var.b(stringBuffer, "lastPlayTime", xj6Var9 != null ? Long.valueOf(xj6Var9.getLong(8)) : null);
        xj6 xj6Var10 = (xj6) stats.getCustom(2);
        b4Var.b(stringBuffer, "stopTimes", xj6Var10 != null ? Long.valueOf(xj6Var10.getLong(9)) : null);
        xj6 xj6Var11 = (xj6) stats.getCustom(2);
        b4Var.a(stringBuffer, "autoPlay", xj6Var11 != null ? Integer.valueOf(xj6Var11.getInteger(10)) : null);
        yq4 yq4Var = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, oa.a.SHARE, yq4Var != null ? Integer.valueOf(yq4Var.getInteger(7)) : null);
        yq4 yq4Var2 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "forward_times", yq4Var2 != null ? Integer.valueOf(yq4Var2.getInteger(4)) : null);
        yq4 yq4Var3 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "feed_stay_time", yq4Var3 != null ? Integer.valueOf(yq4Var3.getInteger(2)) : null);
        yq4 yq4Var4 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "vid_replay_times", yq4Var4 != null ? Integer.valueOf(yq4Var4.getInteger(3)) : null);
        yq4 yq4Var5 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "max_vid_play_progress", yq4Var5 != null ? Integer.valueOf(yq4Var5.getInteger(1)) : null);
        yq4 yq4Var6 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "pageTurn", yq4Var6 != null ? Integer.valueOf(yq4Var6.getInteger(0)) : null);
        yq4 yq4Var7 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "clickComment", yq4Var7 != null ? Integer.valueOf(yq4Var7.getInteger(5)) : null);
        yq4 yq4Var8 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "clickHead", yq4Var8 != null ? Integer.valueOf(yq4Var8.getInteger(6)) : null);
        yq4 yq4Var9 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "likeStatus", yq4Var9 != null ? Integer.valueOf(yq4Var9.getInteger(9)) : null);
        yq4 yq4Var10 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "followStatus", yq4Var10 != null ? Integer.valueOf(yq4Var10.getInteger(8)) : null);
        yq4 yq4Var11 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "favStatus", yq4Var11 != null ? Integer.valueOf(yq4Var11.getInteger(11)) : null);
        yq4 yq4Var12 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "notInterestAction", yq4Var12 != null ? Integer.valueOf(yq4Var12.getInteger(15)) : null);
        yq4 yq4Var13 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "fastSlip", yq4Var13 != null ? Integer.valueOf(yq4Var13.getInteger(12)) : null);
        yq4 yq4Var14 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "sortId", yq4Var14 != null ? Integer.valueOf(yq4Var14.getInteger(13)) : null);
        yq4 yq4Var15 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "maxVidPlayLen", yq4Var15 != null ? Integer.valueOf(yq4Var15.getInteger(14)) : null);
        yq4 yq4Var16 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "clickTopicTimes", yq4Var16 != null ? Integer.valueOf(yq4Var16.getInteger(16)) : null);
        yq4 yq4Var17 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "expandTextTimes", yq4Var17 != null ? Integer.valueOf(yq4Var17.getInteger(17)) : null);
        yq4 yq4Var18 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "shareMomentTimes", yq4Var18 != null ? Integer.valueOf(yq4Var18.getInteger(18)) : null);
        yq4 yq4Var19 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "clickPoiTimes", yq4Var19 != null ? Integer.valueOf(yq4Var19.getInteger(19)) : null);
        yq4 yq4Var20 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "collapseTextTimes", yq4Var20 != null ? Integer.valueOf(yq4Var20.getInteger(20)) : null);
        yq4 yq4Var21 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "commentLikeTimes", yq4Var21 != null ? Integer.valueOf(yq4Var21.getInteger(21)) : null);
        yq4 yq4Var22 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "clickFeedMenu", yq4Var22 != null ? Integer.valueOf(yq4Var22.getInteger(22)) : null);
        yq4 yq4Var23 = (yq4) stats.getCustom(3);
        b4Var.a(stringBuffer, "complainTimes", yq4Var23 != null ? Integer.valueOf(yq4Var23.getInteger(23)) : null);
        b4Var.b(stringBuffer, "actionTimeMs", Long.valueOf(stats.getLong(6)));
        b4Var.a(stringBuffer, "feedScene", Integer.valueOf(stats.getInteger(7)));
        String string = stats.getString(8);
        b4Var.a(stringBuffer, "sessionBuffer", string != null ? Integer.valueOf(string.length()) : null);
        yq4 yq4Var24 = (yq4) stats.getCustom(3);
        gw4 gw4Var = yq4Var24 != null ? (gw4) yq4Var24.getCustom(29) : null;
        if (gw4Var != null) {
            stringBuffer.append("picStats = " + gw4Var.toJSON() + '\n');
        }
        com.tencent.mm.sdk.platformtools.m2.j(tag, stringBuffer.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:508:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.u06 d(fk2.d4 r29, wq4.al2 r30) {
        /*
            Method dump skipped, instructions count: 2011
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.b4.d(fk2.d4, wq4.al2):wq4.u06");
    }
}
