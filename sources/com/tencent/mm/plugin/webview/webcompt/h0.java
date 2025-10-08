package com.tencent.mm.plugin.webview.webcompt;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appcache.u3;
import com.tencent.mm.pluginsdk.model.s3;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.s6;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.h2;
import wq4.zr3;

/* loaded from: classes6.dex */
public final class h0 {
    public h0(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.tencent.mm.plugin.webview.webcompt.h0 r4, kotlin.coroutines.Continuation r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof com.tencent.mm.plugin.webview.webcompt.o
            if (r0 == 0) goto L16
            r0 = r5
            com.tencent.mm.plugin.webview.webcompt.o r0 = (com.tencent.mm.plugin.webview.webcompt.o) r0
            int r1 = r0.f177681f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f177681f = r1
            goto L1b
        L16:
            com.tencent.mm.plugin.webview.webcompt.o r0 = new com.tencent.mm.plugin.webview.webcompt.o
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f177679d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f177681f
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3e
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.f177681f = r3
            java.lang.Object r4 = r4.d(r0)
            if (r4 != r1) goto L3e
            goto L5a
        L3e:
            java.lang.String r4 = com.tencent.mm.plugin.webview.webcompt.f1.f177617n
            boolean r4 = wk5.n0.K(r4)
            r4 = r4 ^ r3
            oh5.f0 r1 = oh5.f0.f319900a
            if (r4 == 0) goto L4a
            goto L5a
        L4a:
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.z9.f182649a
            java.lang.String r5 = "PROCESS_MAIN"
            kotlin.jvm.internal.o.f(r4, r5)
            com.tencent.mm.ipcinvoker.type.IPCVoid r5 = com.tencent.mm.ipcinvoker.type.IPCVoid.f64407d
            com.tencent.mm.plugin.webview.webcompt.p r0 = com.tencent.mm.plugin.webview.webcompt.p.f177686d
            com.tencent.mm.plugin.webview.webcompt.q r2 = com.tencent.mm.plugin.webview.webcompt.q.f177690d
            com.tencent.mm.ipcinvoker.f.a(r4, r5, r0, r2)
        L5a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.webcompt.h0.a(com.tencent.mm.plugin.webview.webcompt.h0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final z b(h0 h0Var) {
        h0Var.getClass();
        return (z) ((oh5.n) f1.f177616m).getValue();
    }

    public static final String c(h0 h0Var, zr3 zr3Var) {
        h0Var.getClass();
        return vj0.b.e() + "webcompt/" + zr3Var.f416346d + '/' + zr3Var.f416348f;
    }

    public static void e(h0 h0Var, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            z17 = true;
        }
        h0Var.getClass();
        m mVar = m.f177671a;
        if (z16) {
            r6[] r6VarArrF = new r6(f1.f177620q + "jsapi/").F(mVar);
            kotlin.jvm.internal.o.d(r6VarArrF);
            int length = r6VarArrF.length;
            for (int i17 = 0; i17 < length; i17++) {
                r6VarArrF[i17].l();
            }
        }
        if (z17) {
            r6[] r6VarArrF2 = new r6(f1.f177620q).F(mVar);
            kotlin.jvm.internal.o.d(r6VarArrF2);
            for (r6 r6Var : r6VarArrF2) {
                r6Var.l();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.tencent.mm.plugin.webview.webcompt.l
            if (r0 == 0) goto L13
            r0 = r8
            com.tencent.mm.plugin.webview.webcompt.l r0 = (com.tencent.mm.plugin.webview.webcompt.l) r0
            int r1 = r0.f177666g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f177666g = r1
            goto L18
        L13:
            com.tencent.mm.plugin.webview.webcompt.l r0 = new com.tencent.mm.plugin.webview.webcompt.l
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f177664e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f177666g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f177663d
            com.tencent.mm.plugin.webview.webcompt.h0 r0 = (com.tencent.mm.plugin.webview.webcompt.h0) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5e
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.f177663d = r7
            r0.f177666g = r3
            th5.n r8 = new th5.n
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r8.<init>(r0)
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z9.f182649a
            java.lang.String r2 = "PROCESS_MAIN"
            kotlin.jvm.internal.o.f(r0, r2)
            com.tencent.mm.ipcinvoker.type.IPCVoid r2 = com.tencent.mm.ipcinvoker.type.IPCVoid.f64407d
            com.tencent.mm.plugin.webview.webcompt.r r3 = com.tencent.mm.plugin.webview.webcompt.r.f177698d
            com.tencent.mm.plugin.webview.webcompt.s r4 = new com.tencent.mm.plugin.webview.webcompt.s
            r4.<init>(r8)
            com.tencent.mm.ipcinvoker.f.a(r0, r2, r3, r4)
            java.lang.Object r8 = r8.a()
            if (r8 != r1) goto L5d
            return r1
        L5d:
            r0 = r7
        L5e:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r0.getClass()
            java.lang.String r0 = "webcompt_mmkv"
            com.tencent.mm.sdk.platformtools.r4 r1 = com.tencent.mm.sdk.platformtools.r4.H(r0)
            java.lang.String r2 = "getMMKV(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            java.lang.String r3 = "lastSavePkgVersion"
            r4 = 0
            int r1 = r1.n(r3, r4)
            if (r1 == r8) goto Lac
            com.tencent.mm.plugin.webview.webcompt.h0 r4 = com.tencent.mm.plugin.webview.webcompt.f1.f177608e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "checkPkgVersion lastSaveVersion="
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r5 = ", currentVersion="
            r4.append(r5)
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "MicroMsg.WebComponent"
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r5, r4, r6)
            if (r1 <= 0) goto La2
            com.tencent.mm.plugin.webview.webcompt.f1.f177619p = r6
            java.lang.String r1 = ""
            com.tencent.mm.plugin.webview.webcompt.f1.f177617n = r1
        La2:
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.H(r0)
            kotlin.jvm.internal.o.f(r0, r2)
            r0.x(r3, r8)
        Lac:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.webcompt.h0.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String f() {
        e eVarH = h();
        StringBuilder sb6 = new StringBuilder("\n            [debug]\n            debug: ");
        boolean z16 = false;
        if (l1.a().f("debug")) {
            z16 = l1.a().getBoolean("debug", false);
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        sb6.append(z16);
        sb6.append("\n\n            [lib]\n            version: ");
        sb6.append(eVarH.f177599e);
        sb6.append("\n            res: ");
        sb6.append(eVarH.f177597c);
        sb6.append("\n\n            ");
        sb6.append(ph5.n0.e0(eVarH.f177596b, "\n\n", null, null, 0, null, null, 62, null));
        sb6.append("\n\n            ");
        sb6.append(ph5.n0.e0(eVarH.f177595a, "\n\n", null, null, 0, null, null, 62, null));
        sb6.append("\n            ");
        return wk5.b0.b(sb6.toString());
    }

    public final String g(String str) {
        return f1.f177620q + str;
    }

    public final e h() {
        return (e) ((oh5.n) f1.f177621r).getValue();
    }

    public final String i(String path, LinkedList linkedList) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z16;
        h0 h0Var = f1.f177608e;
        m2.j("MicroMsg.WebComponent", "getLocalScript: %s", path);
        boolean z17 = false;
        if (l1.a().f("debug")) {
            z16 = l1.a().getBoolean("debug", false);
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16) {
            r6 r6Var = new r6(g("jsapi" + path));
            if (r6Var.m()) {
                if (linkedList != null) {
                    linkedList.add(new g(path, null, d.f177585f, 2, null));
                }
                return s6.b(r6Var, null, 1, null);
            }
            r6 r6Var2 = new r6(g("jsapi/webcompt.wcpkg"));
            if (r6Var2.m()) {
                if (linkedList != null) {
                    linkedList.add(new g(path, null, d.f177586g, 2, null));
                }
                h8 h8Var = new h8(r6Var2);
                try {
                    h8Var.a();
                    String strM = f1.f177608e.m(h8Var, path);
                    ai5.b.a(h8Var, null);
                    return strM;
                } finally {
                }
            }
        }
        i iVarJ = j();
        kotlin.jvm.internal.o.g(path, "path");
        String key = "WebComp_Script_".concat(path);
        ConcurrentHashMap concurrentHashMap = s3.f179151a;
        kotlin.jvm.internal.o.g(key, "key");
        if (t3.b()) {
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.s(1009, 220);
            WeakReference weakReference = (WeakReference) s3.f179151a.get(key);
            strM = weakReference != null ? (String) weakReference.get() : null;
            if (strM != null) {
                fVar.s(1009, TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP);
            }
        }
        if (strM != null) {
            if (strM.length() > 0) {
                z17 = true;
            }
        }
        if (!z17) {
            strM = f1.f177608e.m(iVarJ.f177633a, path);
            if (t3.b()) {
                s3.f179151a.put(key, new WeakReference(strM));
            }
        }
        if (linkedList != null) {
            linkedList.add(new g(path, f1.f177608e.h().f177597c, null, 4, null));
        }
        return strM;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0061 A[Catch: Exception -> 0x0082, TRY_LEAVE, TryCatch #0 {Exception -> 0x0082, blocks: (B:27:0x0017, B:29:0x0027, B:31:0x002f, B:33:0x003f, B:34:0x0061), top: B:41:0x0017 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.webview.webcompt.i j() {
        /*
            r9 = this;
            java.lang.String r0 = "MicroMsg.WebComponent"
            java.lang.String r1 = "ScriptManager use pkg res:"
            java.lang.String r2 = "ScriptManager use assets res"
            com.tencent.mm.plugin.webview.webcompt.i r3 = com.tencent.mm.plugin.webview.webcompt.f1.f177619p
            if (r3 != 0) goto Lad
            com.tencent.mm.plugin.appbrand.appcache.r r3 = new com.tencent.mm.plugin.appbrand.appcache.r
            android.content.Context r4 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r5 = "jsapi/webcompt.wcpkg"
            r3.<init>(r4, r5)
            r3.a()
            r4 = 0
            com.tencent.mm.plugin.webview.webcompt.h0 r5 = com.tencent.mm.plugin.webview.webcompt.f1.f177608e     // Catch: java.lang.Exception -> L82
            int r6 = r5.k(r3)     // Catch: java.lang.Exception -> L82
            java.lang.String r7 = com.tencent.mm.plugin.webview.webcompt.f1.f177617n     // Catch: java.lang.Exception -> L82
            boolean r7 = wk5.n0.K(r7)     // Catch: java.lang.Exception -> L82
            r7 = r7 ^ 1
            if (r7 == 0) goto L61
            java.lang.String r7 = com.tencent.mm.plugin.webview.webcompt.f1.f177617n     // Catch: java.lang.Exception -> L82
            boolean r7 = com.tencent.mm.vfs.w6.k(r7)     // Catch: java.lang.Exception -> L82
            if (r7 == 0) goto L61
            com.tencent.mm.plugin.appbrand.appcache.h8 r7 = new com.tencent.mm.plugin.appbrand.appcache.h8     // Catch: java.lang.Exception -> L82
            java.lang.String r8 = com.tencent.mm.plugin.webview.webcompt.f1.f177617n     // Catch: java.lang.Exception -> L82
            r7.<init>(r8)     // Catch: java.lang.Exception -> L82
            r7.a()     // Catch: java.lang.Exception -> L82
            int r8 = r5.k(r7)     // Catch: java.lang.Exception -> L82
            if (r8 <= r6) goto L61
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L82
            r2.<init>(r1)     // Catch: java.lang.Exception -> L82
            r2.append(r8)     // Catch: java.lang.Exception -> L82
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L82
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)     // Catch: java.lang.Exception -> L82
            com.tencent.mm.plugin.webview.webcompt.e r1 = r5.h()     // Catch: java.lang.Exception -> L82
            com.tencent.mm.plugin.webview.webcompt.f r2 = com.tencent.mm.plugin.webview.webcompt.f.f177604f     // Catch: java.lang.Exception -> L82
            r1.getClass()     // Catch: java.lang.Exception -> L82
            r1.f177597c = r2     // Catch: java.lang.Exception -> L82
            com.tencent.mm.plugin.webview.webcompt.e r1 = r5.h()     // Catch: java.lang.Exception -> L82
            r1.f177599e = r8     // Catch: java.lang.Exception -> L82
            r3 = r7
            goto La5
        L61:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L82
            r1.<init>(r2)     // Catch: java.lang.Exception -> L82
            r1.append(r6)     // Catch: java.lang.Exception -> L82
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L82
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)     // Catch: java.lang.Exception -> L82
            com.tencent.mm.plugin.webview.webcompt.e r1 = r5.h()     // Catch: java.lang.Exception -> L82
            com.tencent.mm.plugin.webview.webcompt.f r2 = com.tencent.mm.plugin.webview.webcompt.f.f177605g     // Catch: java.lang.Exception -> L82
            r1.getClass()     // Catch: java.lang.Exception -> L82
            r1.f177597c = r2     // Catch: java.lang.Exception -> L82
            com.tencent.mm.plugin.webview.webcompt.e r1 = r5.h()     // Catch: java.lang.Exception -> L82
            r1.f177599e = r6     // Catch: java.lang.Exception -> L82
            goto La5
        L82:
            r1 = move-exception
            com.tencent.mm.plugin.webview.webcompt.h0 r2 = com.tencent.mm.plugin.webview.webcompt.f1.f177608e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "pkg handle error: "
            r2.<init>(r5)
            java.lang.String r1 = r1.getMessage()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r4)
            com.tencent.mm.plugin.webview.webcompt.s1 r0 = new com.tencent.mm.plugin.webview.webcompt.s1
            r0.<init>()
            com.tencent.mm.plugin.webview.webcompt.b r1 = com.tencent.mm.plugin.webview.webcompt.b.P
            r0.a(r1)
        La5:
            com.tencent.mm.plugin.webview.webcompt.i r0 = new com.tencent.mm.plugin.webview.webcompt.i
            r0.<init>(r3)
            com.tencent.mm.plugin.webview.webcompt.f1.f177619p = r0
            r3 = r0
        Lad:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.webcompt.h0.j():com.tencent.mm.plugin.webview.webcompt.i");
    }

    public final int k(u3 u3Var) {
        try {
            String strM = m(u3Var, "/meta.json");
            if (strM.length() == 0) {
                return 0;
            }
            return new lf0.g(strM).optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION);
        } catch (Exception e16) {
            h0 h0Var = f1.f177608e;
            m2.e("MicroMsg.WebComponent", "parse IWxaPkg.version Error:" + e16.getMessage(), null);
            return 0;
        }
    }

    public final void l(boolean z16) {
        if (f1.f177618o.size() < 3) {
            if (z16 || !(!r0.isEmpty())) {
                kotlinx.coroutines.l.d(h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new f0(null), 2, null);
            }
        }
    }

    public final String m(u3 u3Var, String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        InputStream inputStreamC = u3Var.c(str);
        if (inputStreamC == null) {
            return "";
        }
        try {
            String str2 = new String(ai5.a.c(inputStreamC), wk5.c.f393260a);
            ai5.b.a(inputStreamC, null);
            return str2;
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ai5.b.a(inputStreamC, th6);
                throw th7;
            }
        }
    }
}
