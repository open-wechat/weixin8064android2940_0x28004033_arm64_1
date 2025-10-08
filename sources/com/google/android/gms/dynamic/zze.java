package com.google.android.gms.dynamic;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
final class zze implements View.OnClickListener {
    private byte _hellAccFlag_;
    private final /* synthetic */ Context val$context;
    private final /* synthetic */ Intent zzabl;

    public zze(Context context, Intent intent) {
        this.val$context = context;
        this.zzabl = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            Context context = this.val$context;
            Intent intent = this.zzabl;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            a.d(context, arrayList.toArray(), "com/google/android/gms/dynamic/zze", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            a.f(context, "com/google/android/gms/dynamic/zze", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (ActivityNotFoundException unused) {
        }
    }
}
