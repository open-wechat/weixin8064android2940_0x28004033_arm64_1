package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class c1 {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f125924a;

    /* renamed from: b, reason: collision with root package name */
    public long f125925b = 5000;

    /* renamed from: c, reason: collision with root package name */
    public Drawable f125926c;

    /* renamed from: d, reason: collision with root package name */
    public int f125927d;

    /* renamed from: e, reason: collision with root package name */
    public long f125928e;

    public c1(int i16) throws Resources.NotFoundException {
        Drawable drawable = com.tencent.mm.sdk.platformtools.a3.f181964e.getDrawable(R.drawable.f38308v7);
        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
        this.f125926c = drawable;
        this.f125927d = -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        ((c1) obj).getClass();
        return true;
    }

    public int hashCode() {
        return Integer.hashCode(0);
    }

    public String toString() {
        return "Action(type=0)";
    }
}
