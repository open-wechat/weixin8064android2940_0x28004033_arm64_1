package com.tencent.mm.plugin.finder.drama.detail;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import d05.z;

/* loaded from: classes2.dex */
public final class r implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f99492d;

    public r(Activity activity) {
        this.f99492d = activity;
    }

    @Override // w65.d
    public void a(float f16) {
    }

    @Override // w65.d
    public void b() {
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        if (z16) {
            return;
        }
        Activity context = this.f99492d;
        kotlin.jvm.internal.o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        s sVar = (s) zVar.a((AppCompatActivity) context).e(s.class);
        if (sVar != null) {
            sVar.f99500m.remove(this);
        }
    }
}
