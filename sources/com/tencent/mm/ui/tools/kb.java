package com.tencent.mm.ui.tools;

import android.content.Context;
import android.content.res.ColorStateList;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class kb {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList[] f197228a;

    public kb(Context context) {
        this.f197228a = new ColorStateList[]{is4.a.e(context, R.color.f36253yp), is4.a.e(context, R.color.f36254yq)};
    }

    public static ColorStateList a(Context context) {
        nh5.a.g(null, context != null);
        return new kb(context).f197228a[1];
    }
}
