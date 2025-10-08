package com.tencent.mm.plugin.setting.ui.setting;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public class x9 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y9 f152187a;

    public x9(y9 y9Var) {
        this.f152187a = y9Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            mp3.a.a(true);
            y9 y9Var = this.f152187a;
            float fN = is4.a.n(y9Var.f152232d.getContext());
            y9Var.f152232d.getContext();
            int iE = js4.b.e(fN);
            com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putFloat("before_care_mode_text_size_scale_key", fN);
            Boolean bool = Boolean.TRUE;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FontUtil", "TEXT_SIZE_BEFOR_CARE_MODE_KEY put result:%s, currentFont:%s ", bool, Float.valueOf(fN));
            com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putInt("before_care_mode_text_size_index_key", iE);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FontUtil", "set TEXT_INDEX_BEFOR_CARE_MODE_KEY result:%s, sliderIndex:%s", bool, Integer.valueOf(iE));
            AppCompatActivity activity = y9Var.f152232d.getContext();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((z8) d05.z.f207384a.a(activity).a(z8.class)).f152261f = true;
            AppCompatActivity activity2 = y9Var.f152232d.getContext();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((z8) d05.z.f207384a.a(activity2).a(z8.class)).I3();
        }
    }
}
