package com.tencent.xweb;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.ValueCallback;
import gg5.w3;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f204582a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f204583b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f204584c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static eg5.k0 f204585d = null;

    public static Integer a(HashMap map, String str) {
        Integer num = null;
        if (map == null) {
            w3.c("FileReaderXWeb", "getIntegerFromParams params is null");
        } else {
            try {
                Object obj = map.get(str);
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    w3.c("FileReaderXWeb", "getIntegerFromParams value is not integer, key: " + str);
                }
            } catch (Throwable th6) {
                w3.d("FileReaderXWeb", "getIntegerFromParams error", th6);
            }
        }
        return num;
    }

    public static MotionEvent b(HashMap map, String str) {
        MotionEvent motionEvent = null;
        if (map == null) {
            w3.c("FileReaderXWeb", "getMotionEventFromParams params is null");
        } else {
            try {
                Object obj = map.get(str);
                if (obj instanceof MotionEvent) {
                    motionEvent = (MotionEvent) obj;
                } else {
                    w3.c("FileReaderXWeb", "getMotionEventFromParams value is not motion event, key: " + str);
                }
            } catch (Throwable th6) {
                w3.d("FileReaderXWeb", "getMotionEventFromParams error", th6);
            }
        }
        return motionEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(int r17, int r18, hg5.y r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, boolean r23, com.tencent.xweb.j r24, java.util.HashMap r25, com.tencent.xweb.q1 r26, android.app.Activity r27, android.view.ViewGroup r28, com.tencent.xweb.o1 r29, android.webkit.ValueCallback r30) {
        /*
            Method dump skipped, instructions count: 820
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.t.c(int, int, hg5.y, java.lang.String, java.lang.String, java.lang.String, boolean, com.tencent.xweb.j, java.util.HashMap, com.tencent.xweb.q1, android.app.Activity, android.view.ViewGroup, com.tencent.xweb.o1, android.webkit.ValueCallback):void");
    }

    public static void d(String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            w3.c("FileReaderXWeb", "cleanTempFile error, invalid params");
            return;
        }
        Map map = f204583b;
        String str3 = (String) ((HashMap) map).get(str.concat(str2));
        if (str3 != null) {
            ((HashMap) map).remove(str.concat(str2));
            ((HashMap) f204584c).remove(str.concat(str3));
            w3.f("FileReaderXWeb", "cleanTempFile, is uri, delay delete ".concat(str3));
            if (str3.isEmpty()) {
                return;
            }
            fe5.b.f228424a.c(new s(str3), 3000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x031d A[EDGE_INSN: B:173:0x031d->B:130:0x031d BREAK  A[LOOP:3: B:118:0x02b0->B:129:0x031a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x024a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(hg5.y r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, boolean r30, com.tencent.xweb.j r31, java.util.HashMap r32, com.tencent.xweb.q1 r33, android.app.Activity r34, android.view.ViewGroup r35, com.tencent.xweb.o1 r36, android.webkit.ValueCallback r37) {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.t.e(hg5.y, java.lang.String, java.lang.String, java.lang.String, boolean, com.tencent.xweb.j, java.util.HashMap, com.tencent.xweb.q1, android.app.Activity, android.view.ViewGroup, com.tencent.xweb.o1, android.webkit.ValueCallback):void");
    }

    public static void f(String str, int i16, ValueCallback valueCallback, int i17, Context context, j jVar) {
        n.r(str, i16, i17, context, jVar);
        if (valueCallback != null) {
            valueCallback.onReceiveValue(Integer.valueOf(i17));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void g(hg5.y r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, boolean r27, com.tencent.xweb.j r28, java.util.HashMap r29, com.tencent.xweb.q1 r30, android.app.Activity r31, android.view.ViewGroup r32, com.tencent.xweb.o1 r33, android.webkit.ValueCallback r34) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.t.g(hg5.y, java.lang.String, java.lang.String, java.lang.String, boolean, com.tencent.xweb.j, java.util.HashMap, com.tencent.xweb.q1, android.app.Activity, android.view.ViewGroup, com.tencent.xweb.o1, android.webkit.ValueCallback):void");
    }
}
