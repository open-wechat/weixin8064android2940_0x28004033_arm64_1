package com.tencent.wework.api;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes11.dex */
abstract class AbsWwAPIImpl implements IWWAPI {

    /* renamed from: a, reason: collision with root package name */
    public final Context f204117a;

    public AbsWwAPIImpl(Context context) {
        this.f204117a = context;
    }

    public boolean f(Intent intent) {
        return this.f204117a.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }
}
