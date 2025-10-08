package pw3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class o {
    public static final void a(Context context, View view, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("checkResetLikeViewPadding", "com.tencent.mm.plugin.sns.data.SnsAdCommentUtil");
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("checkResetLikeViewPadding", "com.tencent.mm.plugin.sns.data.SnsAdCommentUtil");
        } else {
            if (view == null) {
                SnsMethodCalculate.markEndTimeMs("checkResetLikeViewPadding", "com.tencent.mm.plugin.sns.data.SnsAdCommentUtil");
                return;
            }
            int iB = (z16 && my3.a.f307780a.a()) ? is4.a.b(context, 6) : is4.a.b(context, 4);
            view.setPadding(view.getPaddingLeft(), iB, view.getPaddingRight(), iB);
            SnsMethodCalculate.markEndTimeMs("checkResetLikeViewPadding", "com.tencent.mm.plugin.sns.data.SnsAdCommentUtil");
        }
    }
}
