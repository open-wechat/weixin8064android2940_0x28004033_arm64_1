package com.tencent.mm.plugin.finder.convert;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class l8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f98250d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(od odVar) {
        super(0);
        this.f98250d = odVar;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent;
        AppCompatActivity context = this.f98250d.f98484f.getF115726d().getContext();
        int intExtra = 0;
        if (context != null && (intent = context.getIntent()) != null) {
            intExtra = intent.getIntExtra("key_feed_report_enter_type", 0);
        }
        return Integer.valueOf(intExtra);
    }
}
