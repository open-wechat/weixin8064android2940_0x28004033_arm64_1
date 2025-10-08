package com.tencent.mm.feature.emoji;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class r2 implements androidx.activity.result.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r3 f62607a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f62608b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62609c;

    public r2(r3 r3Var, String str, String str2) {
        this.f62607a = r3Var;
        this.f62608b = str;
        this.f62609c = str2;
    }

    @Override // androidx.activity.result.b
    public void a(Object obj) {
        ActivityResult activityResult = (ActivityResult) obj;
        Intent intent = activityResult.f4895e;
        r3 r3Var = this.f62607a;
        String str = r3Var.f62610d;
        StringBuilder sb6 = new StringBuilder("downloadEmoticon: purchase ");
        int i16 = activityResult.f4894d;
        sb6.append(i16);
        sb6.append(", data:");
        sb6.append(activityResult.f4895e);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (i16 != -1 || intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("key_err_code", 0);
        com.tencent.mm.sdk.platformtools.m2.j(r3Var.f62610d, "downloadEmoticon: purchase " + intExtra + "; " + intent.getStringExtra("key_err_msg"), null);
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_response_product_ids");
        intent.getStringArrayListExtra("key_response_series_ids");
        String str2 = this.f62609c;
        String str3 = this.f62608b;
        if (intExtra != 0) {
            if (intExtra != 100000002) {
                return;
            }
            rg0.j1.n().f345592b.g(new du1.l(str3, "", str2, null));
            return;
        }
        if (stringArrayListExtra == null || !stringArrayListExtra.contains(str3)) {
            return;
        }
        rg0.j1.n().f345592b.g(new du1.l(str3, "", str2, null));
    }
}
