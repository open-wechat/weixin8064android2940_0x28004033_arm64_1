package com.tencent.mm.repairer.config.profile;

import android.content.Context;
import android.widget.Toast;
import com.tencent.mm.repairer.group.RepairerGroupRecommendLabel;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.r0;
import ur4.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/profile/RepairerConfigRecommendLabelClear;", "Lur4/a;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigRecommendLabelClear extends a {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_RecommendLabelClear";
    }

    @Override // ur4.g
    public String c() {
        return "\u63a8\u8350\u6807\u7b7e-\u6e05\u9664\u66dd\u5149\u8bb0\u5f55";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupRecommendLabel.class;
    }

    @Override // ur4.a
    public void g(Context context) {
        o.g(context, "context");
        r4.H("MMKV_Name_ShowOuterRecommendLabels").putStringSet("MMKV_Key_ShowOuterRecommendLabels", r0.f327433d);
        Toast.makeText(context, "\u5df2\u6e05\u9664", 0).show();
    }
}
