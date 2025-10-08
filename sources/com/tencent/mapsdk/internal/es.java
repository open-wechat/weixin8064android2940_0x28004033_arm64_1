package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes11.dex */
public abstract class es implements eu {
    @Override // com.tencent.mapsdk.internal.eu
    public Rect a() {
        View[] viewArrB = b();
        Rect rect = new Rect();
        for (View view : viewArrB) {
            rect.union(hs.a(view));
        }
        return rect;
    }

    public abstract View[] b();
}
