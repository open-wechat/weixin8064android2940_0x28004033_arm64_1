package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h1 {

    /* renamed from: c, reason: collision with root package name */
    public static final h1 f161289c = new h1();

    /* renamed from: a, reason: collision with root package name */
    public yg0.a f161290a = null;

    /* renamed from: b, reason: collision with root package name */
    public int f161291b = 0;

    public static h1 a() {
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.ui.widget.SnsComment2LinePreloadTextViewConfig");
        h1 h1Var = f161289c;
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ui.widget.SnsComment2LinePreloadTextViewConfig");
        return h1Var;
    }

    public yg0.a b() {
        SnsMethodCalculate.markStartTimeMs("getTextViewConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsComment2LinePreloadTextViewConfig");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        int iB = is4.a.b(context, (int) (is4.a.q(context) * 15.0f));
        yg0.a aVar = this.f161290a;
        if (aVar == null || ((int) aVar.f436579l) != iB) {
            yg0.b bVarA = yg0.b.a();
            bVarA.f436583a.f436579l = iB;
            int color = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_0_5);
            yg0.a aVar2 = bVarA.f436583a;
            aVar2.f436580m = color;
            aVar2.f436574g = 16;
            aVar2.f436573f = TextUtils.TruncateAt.END;
            this.f161290a = aVar2;
        }
        yg0.a aVar3 = this.f161290a;
        SnsMethodCalculate.markEndTimeMs("getTextViewConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsComment2LinePreloadTextViewConfig");
        return aVar3;
    }
}
