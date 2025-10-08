package com.tencent.mm.pluginsdk.model;

import android.content.Intent;
import android.content.pm.ResolveInfo;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final ResolveInfo f178560a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f178561b;

    public a(ResolveInfo info, Intent targetIntent) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(targetIntent, "targetIntent");
        this.f178560a = info;
        this.f178561b = targetIntent;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f178560a, aVar.f178560a) && kotlin.jvm.internal.o.b(this.f178561b, aVar.f178561b);
    }

    public int hashCode() {
        return (this.f178560a.hashCode() * 31) + this.f178561b.hashCode();
    }

    public String toString() {
        return "AppIntentInfo(info=" + this.f178560a + ", targetIntent=" + this.f178561b + ')';
    }
}
