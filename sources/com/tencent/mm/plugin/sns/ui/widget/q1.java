package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import java.util.List;

/* loaded from: classes4.dex */
public final class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final q1 f161380d = new q1();

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$clearExpiredItem$1");
        r6 r6Var = new r6(q7.b("timeline_emoticon_cache"));
        r6[] r6VarArrE = r6Var.E();
        int i16 = 0;
        int length = r6VarArrE != null ? r6VarArrE.length : 0;
        u1 u1Var = u1.f161409a;
        SnsMethodCalculate.markStartTimeMs("access$getEmotionCacheLimitCount$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        SnsMethodCalculate.markEndTimeMs("access$getEmotionCacheLimitCount$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        int i17 = u1.f161411c;
        if (length > i17) {
            r6[] r6VarArrE2 = r6Var.E();
            if (r6VarArrE2 == null) {
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$clearExpiredItem$1");
                return;
            }
            List listU0 = ph5.z.u0(r6VarArrE2);
            ph5.n0.D0(listU0, new p1());
            int size = listU0.size();
            SnsMethodCalculate.markStartTimeMs("access$getEmotionCacheLimitCount$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            SnsMethodCalculate.markEndTimeMs("access$getEmotionCacheLimitCount$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
            int i18 = size - i17;
            if (i18 > 0 && i18 >= 0) {
                while (true) {
                    r6 r6Var2 = (r6) listU0.get(i16);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentEmojiInfoCache", "clearExpiredItem path:" + r6Var2.t(), null);
                    r6Var2.l();
                    if (i16 == i18) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$clearExpiredItem$1");
    }
}
