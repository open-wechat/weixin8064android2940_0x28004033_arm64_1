package com.tencent.mm.plugin.finder.activity.uic;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class b extends b22.e {
    @Override // b22.e
    public String a() {
        String string;
        sw0 sw0Var;
        vr2 vr2Var = (vr2) this.f11260a;
        if (vr2Var == null || (sw0Var = (sw0) vr2Var.getCustom(16)) == null || (string = sw0Var.getString(5)) == null) {
            string = this.f11261b;
        }
        return string == null ? "" : string;
    }

    @Override // b22.e
    public void b(AppCompatActivity activity) {
        String stringExtra;
        kotlin.jvm.internal.o.g(activity, "activity");
        Intent intent = activity.getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("key_cover_url")) == null) {
            stringExtra = "";
        }
        this.f11261b = stringExtra;
    }
}
