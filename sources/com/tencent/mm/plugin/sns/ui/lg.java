package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.xd0;

/* loaded from: classes4.dex */
public final class lg {

    /* renamed from: c */
    public static final kg f159735c = new kg(null);

    /* renamed from: a */
    public xd0 f159736a;

    /* renamed from: b */
    public SnsEcsShareTailView f159737b;

    public static View d(lg lgVar, Context context, boolean z16, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("requireEcsView$default", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        lgVar.getClass();
        SnsMethodCalculate.markStartTimeMs("requireEcsView", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
        if (lgVar.f159737b == null) {
            lgVar.f159737b = new SnsEcsShareTailView(context);
        }
        SnsEcsShareTailView snsEcsShareTailView = lgVar.f159737b;
        kotlin.jvm.internal.o.d(snsEcsShareTailView);
        xd0 xd0Var = lgVar.f159736a;
        kotlin.jvm.internal.o.d(xd0Var);
        int i17 = SnsEcsShareTailView.f157391f;
        SnsMethodCalculate.markStartTimeMs("bindEcsShareInfo$default", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView");
        snsEcsShareTailView.a(xd0Var, false, null, 0L);
        SnsMethodCalculate.markEndTimeMs("bindEcsShareInfo$default", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView");
        if (z16 && snsEcsShareTailView.getParent() != null) {
            ViewParent parent = snsEcsShareTailView.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(snsEcsShareTailView);
        }
        SnsMethodCalculate.markEndTimeMs("requireEcsView", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
        SnsMethodCalculate.markEndTimeMs("requireEcsView$default", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
        return snsEcsShareTailView;
    }

    public final void a(RelativeLayout parent, int i16) {
        SnsMethodCalculate.markStartTimeMs("addEcsViewToDynamicGridBottom", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
        kotlin.jvm.internal.o.g(parent, "parent");
        if (!c()) {
            SnsMethodCalculate.markEndTimeMs("addEcsViewToDynamicGridBottom", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(3, R.id.naf);
        layoutParams.setMargins(i16, is4.a.b(parent.getContext(), 4), i16, 0);
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        View viewD = d(this, context, false, 2, null);
        f159735c.f(viewD, 1, this.f159736a);
        parent.addView(viewD, layoutParams);
        SnsMethodCalculate.markEndTimeMs("addEcsViewToDynamicGridBottom", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getDraftKey", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
        xd0 xd0Var = this.f159736a;
        String strValueOf = xd0Var != null ? xd0Var.f414220f : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        SnsMethodCalculate.markEndTimeMs("getDraftKey", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
        return strValueOf;
    }

    public final boolean c() {
        SnsMethodCalculate.markStartTimeMs("isValid", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
        boolean z16 = this.f159736a != null;
        SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
        return z16;
    }
}
