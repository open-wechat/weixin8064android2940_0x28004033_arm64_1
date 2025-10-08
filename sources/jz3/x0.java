package jz3;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class x0 extends c2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object H(jz3.x0 r18, c75.s0 r19, pz3.a r20, int r21, boolean r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.x0.H(jz3.x0, c75.s0, pz3.a, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String G(int i16, int i17, boolean z16) {
        String string;
        SnsMethodCalculate.markStartTimeMs("createPhotoContentDescription", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemAccessibility");
        SnsMethodCalculate.markStartTimeMs("createPhotoContentDescription", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveItemAccessibilityHelper");
        if (i16 < 0 || i17 <= 0 || i16 >= i17) {
            if (z16) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.k_m);
                kotlin.jvm.internal.o.d(string);
            } else {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.u8);
                kotlin.jvm.internal.o.d(string);
            }
            SnsMethodCalculate.markEndTimeMs("createPhotoContentDescription", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveItemAccessibilityHelper");
        } else {
            if (z16) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.k_o, String.valueOf(i16 + 1), String.valueOf(i17));
                kotlin.jvm.internal.o.d(string);
            } else {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ja0, String.valueOf(i16 + 1), String.valueOf(i17));
                kotlin.jvm.internal.o.d(string);
            }
            SnsMethodCalculate.markEndTimeMs("createPhotoContentDescription", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveItemAccessibilityHelper");
        }
        SnsMethodCalculate.markEndTimeMs("createPhotoContentDescription", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemAccessibility");
        return string;
    }

    public final String getContentAccessibilityDesc() {
        SnsMethodCalculate.markStartTimeMs("getContentAccessibilityDesc", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemAccessibility");
        CharSequence content = getContentText().getContent();
        if (TextUtils.isEmpty(content)) {
            content = "";
        }
        String string = content != null ? content.toString() : null;
        SnsMethodCalculate.markEndTimeMs("getContentAccessibilityDesc", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemAccessibility");
        return string;
    }
}
