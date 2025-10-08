package com.tencent.mm.plugin.scanner.model;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public final class s1 {

    /* renamed from: a, reason: collision with root package name */
    public static final s1 f149694a = new s1();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f149695b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f149696c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f149697d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f149698e = new ConcurrentHashMap();

    public final Bitmap a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return (Bitmap) f149697d.get(str);
    }

    public final void b(long j16, int i16, String errMsg) {
        HashMap map = f149695b;
        k1 k1Var = (k1) map.get(Long.valueOf(j16));
        if (k1Var != null) {
            eo3.h0 h0Var = (eo3.h0) k1Var;
            kotlin.jvm.internal.o.g(errMsg, "errMsg");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsMaskView", "loadResource onLoadResult errCode: %d, errMsg: %s", Integer.valueOf(i16), errMsg);
            if (i16 == 0) {
                String decorationImagePath = h0Var.f222503b.f149332p;
                kotlin.jvm.internal.o.f(decorationImagePath, "decorationImagePath");
                ScanGoodsMaskView.u(h0Var.f222502a, decorationImagePath);
            }
        }
        map.remove(Long.valueOf(j16));
    }

    public final void c(String str) {
        ConcurrentHashMap concurrentHashMap = f149697d;
        Bitmap bitmap = (Bitmap) concurrentHashMap.get(str);
        if (bitmap != null) {
            bitmap.recycle();
        }
        concurrentHashMap.remove(str);
    }
}
