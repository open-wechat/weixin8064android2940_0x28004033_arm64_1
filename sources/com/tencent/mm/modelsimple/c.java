package com.tencent.mm.modelsimple;

import android.content.Context;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.a3;

@cv4.b
/* loaded from: classes10.dex */
public class c extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.matrix.lifecycle.g f67154d = new a(this);

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        if (a3.q()) {
            AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(this.f67154d);
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
    }
}
