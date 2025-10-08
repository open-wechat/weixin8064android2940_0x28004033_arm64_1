package com.tencent.xweb;

import gg5.w3;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class r1 {
    public static void a(String str, String str2) {
        try {
            if (t.f204585d != null) {
                w3.f("FileReaderXWeb", "finishReadFile pre updater exist, cancel it");
                hg5.t tVar = ((hg5.p) t.f204585d).f261535c;
                if (tVar != null) {
                    tVar.o(4, -1);
                }
                t.f204585d = null;
            }
            Map map = t.f204582a;
            String str3 = (String) ((HashMap) map).get(str + str2);
            if (str3 == null) {
                return;
            }
            ((HashMap) map).remove(str + str2);
            hg5.h hVarD = hg5.m.d(str3);
            if (hVarD instanceof hg5.y) {
                w3.f("FileReaderXWeb", "finishReadFile ".concat(str3));
                HashMap map2 = new HashMap();
                map2.put("file_path", str2);
                map2.put("token", str);
                ((hg5.y) hVarD).x(map2);
            } else {
                w3.c("FileReaderXWeb", "finishReadFile unknown plugin: ".concat(str3));
            }
            t.d(str, str2);
        } catch (Throwable th6) {
            w3.d("FileReaderXWeb", "finishReadFile error", th6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0050 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:29:0x0009, B:32:0x0011, B:35:0x0018, B:37:0x0028, B:38:0x002e, B:40:0x0036, B:41:0x0048, B:42:0x0050), top: B:48:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.xweb.p1 b(java.lang.String r5, java.lang.String r6) {
        /*
            java.util.Map r0 = com.tencent.xweb.t.f204582a
            java.lang.String r0 = "getViewStatus error, unknown plugin: "
            r1 = 0
            java.lang.String r2 = "FileReaderXWeb"
            if (r5 == 0) goto L50
            boolean r3 = r5.isEmpty()     // Catch: java.lang.Throwable -> L56
            if (r3 != 0) goto L50
            if (r6 == 0) goto L50
            boolean r3 = r6.isEmpty()     // Catch: java.lang.Throwable -> L56
            if (r3 == 0) goto L18
            goto L50
        L18:
            java.util.Map r3 = com.tencent.xweb.t.f204582a     // Catch: java.lang.Throwable -> L56
            java.lang.String r6 = r5.concat(r6)     // Catch: java.lang.Throwable -> L56
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch: java.lang.Throwable -> L56
            java.lang.Object r6 = r3.get(r6)     // Catch: java.lang.Throwable -> L56
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L56
            if (r6 != 0) goto L2e
            java.lang.String r5 = "getViewStatus error, not reading"
            gg5.w3.c(r2, r5)     // Catch: java.lang.Throwable -> L56
            goto L5c
        L2e:
            hg5.h r3 = hg5.m.d(r6)     // Catch: java.lang.Throwable -> L56
            boolean r4 = r3 instanceof hg5.y     // Catch: java.lang.Throwable -> L56
            if (r4 == 0) goto L48
            java.util.HashMap r6 = new java.util.HashMap     // Catch: java.lang.Throwable -> L56
            r6.<init>()     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = "token"
            r6.put(r0, r5)     // Catch: java.lang.Throwable -> L56
            hg5.y r3 = (hg5.y) r3     // Catch: java.lang.Throwable -> L56
            com.tencent.xweb.p1 r1 = r3.E(r6)     // Catch: java.lang.Throwable -> L56
            goto L5c
        L48:
            java.lang.String r5 = r0.concat(r6)     // Catch: java.lang.Throwable -> L56
            gg5.w3.c(r2, r5)     // Catch: java.lang.Throwable -> L56
            goto L5c
        L50:
            java.lang.String r5 = "getViewStatus error, invalid param"
            gg5.w3.c(r2, r5)     // Catch: java.lang.Throwable -> L56
            goto L5c
        L56:
            r5 = move-exception
            java.lang.String r6 = "getViewStatus error"
            gg5.w3.d(r2, r6, r5)
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.r1.b(java.lang.String, java.lang.String):com.tencent.xweb.p1");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(java.lang.String r14, java.lang.String r15, java.lang.String r16, boolean r17, java.util.HashMap r18, com.tencent.xweb.q1 r19, android.app.Activity r20, android.view.ViewGroup r21, com.tencent.xweb.o1 r22, android.webkit.ValueCallback r23) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.r1.c(java.lang.String, java.lang.String, java.lang.String, boolean, java.util.HashMap, com.tencent.xweb.q1, android.app.Activity, android.view.ViewGroup, com.tencent.xweb.o1, android.webkit.ValueCallback):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007a A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #0 {all -> 0x0081, blocks: (B:29:0x000a, B:32:0x0012, B:35:0x0019, B:37:0x0029, B:38:0x0030, B:40:0x0038, B:41:0x0072, B:42:0x007a), top: B:48:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d(java.lang.String r5, java.lang.String r6, int r7, float r8, int r9, int r10) {
        /*
            java.util.Map r0 = com.tencent.xweb.t.f204582a
            java.lang.String r0 = "setViewToStatus error, unknown plugin: "
            r1 = 0
            java.lang.String r2 = "FileReaderXWeb"
            if (r5 == 0) goto L7a
            boolean r3 = r5.isEmpty()     // Catch: java.lang.Throwable -> L81
            if (r3 != 0) goto L7a
            if (r6 == 0) goto L7a
            boolean r3 = r6.isEmpty()     // Catch: java.lang.Throwable -> L81
            if (r3 == 0) goto L19
            goto L7a
        L19:
            java.util.Map r3 = com.tencent.xweb.t.f204582a     // Catch: java.lang.Throwable -> L81
            java.lang.String r6 = r5.concat(r6)     // Catch: java.lang.Throwable -> L81
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch: java.lang.Throwable -> L81
            java.lang.Object r6 = r3.get(r6)     // Catch: java.lang.Throwable -> L81
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L81
            if (r6 != 0) goto L30
            java.lang.String r5 = "setViewToStatus error, not reading"
            gg5.w3.c(r2, r5)     // Catch: java.lang.Throwable -> L81
            goto L88
        L30:
            hg5.h r3 = hg5.m.d(r6)     // Catch: java.lang.Throwable -> L81
            boolean r4 = r3 instanceof hg5.y     // Catch: java.lang.Throwable -> L81
            if (r4 == 0) goto L72
            java.util.HashMap r6 = new java.util.HashMap     // Catch: java.lang.Throwable -> L81
            r6.<init>()     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = "token"
            r6.put(r0, r5)     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "set_index"
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L81
            r6.put(r5, r7)     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "set_zoom"
            java.lang.Float r7 = java.lang.Float.valueOf(r8)     // Catch: java.lang.Throwable -> L81
            r6.put(r5, r7)     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "set_x"
            java.lang.Integer r7 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L81
            r6.put(r5, r7)     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "set_y"
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L81
            r6.put(r5, r7)     // Catch: java.lang.Throwable -> L81
            hg5.y r3 = (hg5.y) r3     // Catch: java.lang.Throwable -> L81
            boolean r1 = r3.K(r6)     // Catch: java.lang.Throwable -> L81
            goto L88
        L72:
            java.lang.String r5 = r0.concat(r6)     // Catch: java.lang.Throwable -> L81
            gg5.w3.c(r2, r5)     // Catch: java.lang.Throwable -> L81
            goto L88
        L7a:
            java.lang.String r5 = "setViewToStatus error, invalid param"
            gg5.w3.c(r2, r5)     // Catch: java.lang.Throwable -> L81
            goto L88
        L81:
            r5 = move-exception
            java.lang.String r6 = "setViewToStatus error"
            gg5.w3.d(r2, r6, r5)
        L88:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.r1.d(java.lang.String, java.lang.String, int, float, int, int):boolean");
    }
}
