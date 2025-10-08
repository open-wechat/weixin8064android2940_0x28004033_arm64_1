package uy3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f376915a = new c();

    public static int a(c cVar, Context context, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, Object obj) {
        SnsMethodCalculate.markStartTimeMs("calculateInputViewMaxHeight$default", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentFooterHeightProvider");
        if ((i29 & 2) != 0) {
            i16 = d2.a(context);
        }
        if ((i29 & 4) != 0) {
            i17 = lk.e(context, R.dimen.f36438ay);
        }
        if ((i29 & 8) != 0) {
            i18 = nk.h(context);
        }
        if ((i29 & 16) != 0) {
            i19 = nk.c(context);
        }
        if ((i29 & 32) != 0) {
            i26 = nk.b(context).y;
        }
        if ((i29 & 64) != 0) {
            i27 = is4.a.h(context, R.dimen.f36550dv);
        }
        if ((i29 & 128) != 0) {
            i28 = is4.a.h(context, R.dimen.f36550dv);
        }
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("calculateInputViewMaxHeight", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentFooterHeightProvider");
        o.g(context, "context");
        m2.j("MicroMsg.SnsCommentFooter.HeightProvider", "calculateInputViewMaxHeight context:" + context + ", screenHeight:" + i26 + ", keyboardHeight:" + i16 + ", actionBarHeight:" + i17 + ", statusBarHeight:" + i18 + ", bottomHeight:" + i19 + ", paddingTop:" + i27 + ", paddingBottom:" + i28, null);
        int i36 = (((((i26 - i18) - i17) - i19) - i16) / 2) - (i27 + i28);
        SnsMethodCalculate.markEndTimeMs("calculateInputViewMaxHeight", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentFooterHeightProvider");
        SnsMethodCalculate.markEndTimeMs("calculateInputViewMaxHeight$default", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentFooterHeightProvider");
        return i36;
    }
}
