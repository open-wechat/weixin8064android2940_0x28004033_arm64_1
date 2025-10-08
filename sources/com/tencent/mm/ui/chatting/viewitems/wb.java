package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public abstract class wb {
    public static void a(nx4.c cVar, db dbVar) {
        com.tencent.mm.pluginsdk.ui.i0 i0Var = ((com.tencent.mm.ui.chatting.component.l2) ((hx4.f) cVar.f315255c.a(hx4.f.class))).f187701m;
        if (i0Var.f180420d) {
            dbVar.f190795c.setTextColor(i0Var.f180417a);
            dbVar.f190795c.setBackgroundResource(R.drawable.caq);
        } else {
            dbVar.f190795c.setTextColor(is4.a.d(cVar.g(), R.color.FG_1));
            dbVar.f190795c.setBackgroundResource(R.drawable.nq);
        }
    }

    public static boolean b(View view) {
        if (view != null && view.getTag(R.id.bqt) != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() - ((Long) view.getTag(R.id.bqt)).longValue();
                if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < 500) {
                    return true;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgGroupSolitatire", "checkSolitaireFoldDoubleClick Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String c(android.content.Context r28, nx4.c r29, java.lang.String r30, java.lang.CharSequence r31, com.tencent.mm.ui.widget.MMNeat7extView r32, com.tencent.mm.storage.i8 r33, int r34) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.wb.c(android.content.Context, nx4.c, java.lang.String, java.lang.CharSequence, com.tencent.mm.ui.widget.MMNeat7extView, com.tencent.mm.storage.i8, int):java.lang.String");
    }
}
