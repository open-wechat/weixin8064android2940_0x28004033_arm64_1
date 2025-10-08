package com.tencent.mm.ui.chatting;

import android.content.Context;
import com.tencent.mm.R;
import java.util.Set;

/* loaded from: classes7.dex */
public abstract class e3 {
    public static void a(Context context, Set set, rn0.i1 i1Var) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeDelMsg", "do delete msg fail, context is null", null);
            return;
        }
        if (set == null || set.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeDelMsg", "do delete msg fail, select ids is empty", null);
            return;
        }
        com.tencent.mm.ui.chatting.component.e5.f187304q.a(new d3(set, tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.bot), true, false, null), i1Var));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10811, 4, Integer.valueOf(set.size()));
    }
}
