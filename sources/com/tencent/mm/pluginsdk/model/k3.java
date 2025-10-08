package com.tencent.mm.pluginsdk.model;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;

/* loaded from: classes6.dex */
public abstract class k3 {
    public abstract String a(Context context, ResolveInfo resolveInfo);

    public abstract bs.u b();

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract boolean g(Context context);

    public abstract boolean h(String str);

    public boolean i(Context context, Intent intent) {
        return false;
    }
}
