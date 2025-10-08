package com.tencent.mm.plugin.scanner;

import android.graphics.PointF;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final class f0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Float.valueOf(((PointF) obj).y), Float.valueOf(((PointF) obj2).y));
    }
}
