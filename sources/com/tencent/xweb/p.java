package com.tencent.xweb;

import android.graphics.Bitmap;
import android.util.Pair;
import android.view.MotionEvent;
import android.webkit.ValueCallback;
import gg5.w3;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class p implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ o1 f204356a;

    public p(o1 o1Var) {
        this.f204356a = o1Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Object obj2;
        Pair pair = (Pair) obj;
        if (pair != null && (obj2 = pair.first) != null) {
            Object obj3 = pair.second;
            if (obj3 instanceof HashMap) {
                try {
                    HashMap map = (HashMap) obj3;
                    String str = null;
                    f = null;
                    f = null;
                    Float f16 = null;
                    bitmap = null;
                    bitmap = null;
                    Bitmap bitmap = null;
                    str = null;
                    str = null;
                    if ("ac_onViewStatusChange".equals(obj2)) {
                        Integer numA = t.a(map, "ac_viewIndex");
                        if (numA == null) {
                            w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", viewIndex is null");
                            return;
                        }
                        if (map == null) {
                            w3.c("FileReaderXWeb", "getFloatFromParams params is null");
                        } else {
                            try {
                                Object obj4 = map.get("ac_viewZoom");
                                if (obj4 instanceof Float) {
                                    f16 = (Float) obj4;
                                } else {
                                    w3.c("FileReaderXWeb", "getFloatFromParams value is not float, key: ac_viewZoom");
                                }
                            } catch (Throwable th6) {
                                w3.d("FileReaderXWeb", "getFloatFromParams error", th6);
                            }
                        }
                        if (f16 == null) {
                            w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", viewZoom is null");
                            return;
                        }
                        Integer numA2 = t.a(map, "ac_curWidth");
                        if (numA2 == null) {
                            w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", viewCurWidth is null");
                            return;
                        }
                        Integer numA3 = t.a(map, "ac_curHeight");
                        if (numA3 == null) {
                            w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", viewCurHeight is null");
                            return;
                        }
                        Integer numA4 = t.a(map, "ac_viewTransX");
                        if (numA4 == null) {
                            w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", viewTransX is null");
                            return;
                        }
                        Integer numA5 = t.a(map, "ac_viewTransY");
                        if (numA5 != null) {
                            this.f204356a.g(numA.intValue(), f16.floatValue(), numA2.intValue(), numA3.intValue(), numA4.intValue(), numA5.intValue());
                            return;
                        }
                        w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", viewTransY is null");
                        return;
                    }
                    boolean zEquals = "ac_onPageCountUpdate".equals(pair.first);
                    o1 o1Var = this.f204356a;
                    if (zEquals) {
                        Integer numA6 = t.a(map, "ac_totalCount");
                        if (numA6 != null) {
                            o1Var.e(numA6.intValue());
                            return;
                        }
                        w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", totalCount is null");
                        return;
                    }
                    if ("ac_onPageChange".equals(pair.first)) {
                        Integer numA7 = t.a(map, "ac_pageIndex");
                        if (numA7 == null) {
                            w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", pageIndex is null");
                            return;
                        }
                        Integer numA8 = t.a(map, "ac_pageWidth");
                        if (numA8 == null) {
                            w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", pageWidth is null");
                            return;
                        }
                        Integer numA9 = t.a(map, "ac_pageHeight");
                        if (numA9 != null) {
                            o1Var.f(numA7.intValue(), numA8.intValue(), numA9.intValue());
                            return;
                        }
                        w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", pageHeight is null");
                        return;
                    }
                    if ("ac_onThumbnailLoad".equals(pair.first)) {
                        Integer numA10 = t.a(map, "ac_pageIndex");
                        if (map == null) {
                            w3.c("FileReaderXWeb", "getBitmapFromParams params is null");
                        } else {
                            try {
                                Object obj5 = map.get("ac_thumbnail");
                                if (obj5 instanceof Bitmap) {
                                    bitmap = (Bitmap) obj5;
                                } else {
                                    w3.c("FileReaderXWeb", "getBitmapFromParams value is not bitmap, key: ac_thumbnail");
                                }
                            } catch (Throwable th7) {
                                w3.d("FileReaderXWeb", "getBitmapFromParams error", th7);
                            }
                        }
                        if (numA10 != null && bitmap != null) {
                            o1Var.d(numA10.intValue(), bitmap);
                            return;
                        }
                        w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", pageIndex/thumbnail is null");
                        return;
                    }
                    if ("ac_onSingleTap".equals(pair.first)) {
                        MotionEvent motionEventB = t.b(map, "ac_motionEvent");
                        if (motionEventB != null) {
                            o1Var.h(motionEventB);
                            return;
                        }
                        w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", motion event is null");
                        return;
                    }
                    if ("ac_onDoubleTap".equals(pair.first)) {
                        MotionEvent motionEventB2 = t.b(map, "ac_motionEvent");
                        if (motionEventB2 != null) {
                            o1Var.onDoubleTap(motionEventB2);
                            return;
                        }
                        w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", motion event is null");
                        return;
                    }
                    if (!"ac_onGeneralCallback".equals(pair.first)) {
                        if ("ac_onReachEnd".equals(pair.first)) {
                            o1Var.i();
                            return;
                        }
                        if ("ac_onUserOperated".equals(pair.first)) {
                            o1Var.c();
                            return;
                        } else {
                            if ("ac_onUserCancel".equals(pair.first)) {
                                o1Var.a();
                                return;
                            }
                            w3.c("FileReaderXWeb", "actionCallback unknown value: " + ((String) pair.first));
                            return;
                        }
                    }
                    if (map == null) {
                        w3.c("FileReaderXWeb", "getStringFromParams params is null");
                    } else {
                        try {
                            Object obj6 = map.get("ac_generalCallbackName");
                            if (obj6 instanceof String) {
                                str = (String) obj6;
                            } else {
                                w3.c("FileReaderXWeb", "getStringFromParams value is not string, key: ac_generalCallbackName");
                            }
                        } catch (Throwable th8) {
                            w3.d("FileReaderXWeb", "getStringFromParams error", th8);
                        }
                    }
                    if (str != null) {
                        o1Var.b(str, map);
                        return;
                    }
                    w3.c("FileReaderXWeb", "actionCallback " + ((String) pair.first) + ", general callback name is null");
                    return;
                } catch (Throwable unused) {
                    w3.c("FileReaderXWeb", "actionCallback onReceiveValue error, hashMap invalid");
                    return;
                }
            }
        }
        w3.c("FileReaderXWeb", "actionCallback onReceiveValue error, value invalid");
    }
}
