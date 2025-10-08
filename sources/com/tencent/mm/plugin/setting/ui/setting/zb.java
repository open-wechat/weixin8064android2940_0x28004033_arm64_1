package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes6.dex */
public final class zb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ cc f152265d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb(cc ccVar) {
        super(0);
        this.f152265d = ccVar;
    }

    @Override // di5.a
    public Object invoke() {
        cc ccVar = this.f152265d;
        Activity context = ccVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        rb rbVar = (rb) zVar.a((AppCompatActivity) context).a(rb.class);
        String str = ccVar.f151447d;
        if (str == null) {
            str = "";
        }
        rbVar.getClass();
        rbVar.M3();
        rbVar.L3(str, false);
        return oh5.f0.f319900a;
    }
}
