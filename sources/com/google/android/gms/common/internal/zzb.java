package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes11.dex */
final class zzb extends DialogRedirect {
    private final /* synthetic */ Activity val$activity;
    private final /* synthetic */ int val$requestCode;
    private final /* synthetic */ Intent zzsh;

    public zzb(Intent intent, Activity activity, int i16) {
        this.zzsh = intent;
        this.val$activity = activity;
        this.val$requestCode = i16;
    }

    @Override // com.google.android.gms.common.internal.DialogRedirect
    public final void redirect() {
        Intent intent = this.zzsh;
        if (intent != null) {
            Activity activity = this.val$activity;
            int i16 = this.val$requestCode;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(intent);
            Collections.reverse(arrayList);
            a.k(activity, arrayList.toArray(), "com/google/android/gms/common/internal/zzb", "redirect", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
    }
}
