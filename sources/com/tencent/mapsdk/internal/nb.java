package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
import com.tencent.tencentmap.mapsdk.maps.TencentMapContext;

/* loaded from: classes11.dex */
public final class nb extends TextView {

    /* renamed from: a, reason: collision with root package name */
    private boolean f31926a;

    public nb(Context context, TencentMapContext tencentMapContext) {
        super(context);
        if (this.f31926a || tencentMapContext == null) {
            return;
        }
        this.f31926a = true;
        Typeface typeface = tencentMapContext.getTypeface();
        if (typeface != null) {
            setTypeface(typeface);
        }
    }

    private void a(TencentMapContext tencentMapContext) {
        if (this.f31926a || tencentMapContext == null) {
            return;
        }
        this.f31926a = true;
        Typeface typeface = tencentMapContext.getTypeface();
        if (typeface != null) {
            setTypeface(typeface);
        }
    }
}
