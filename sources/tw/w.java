package tw;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import iw1.c0;
import iw1.e0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import oh5.f0;

/* loaded from: classes9.dex */
public final class w {

    /* renamed from: a */
    public final oh5.g f367397a;

    /* renamed from: b */
    public final boolean f367398b;

    /* renamed from: c */
    public final oh5.g f367399c;

    /* renamed from: d */
    public final oh5.g f367400d;

    /* renamed from: e */
    public di5.l f367401e;

    /* renamed from: f */
    public final Map f367402f;

    /* renamed from: g */
    public final kotlinx.coroutines.sync.d f367403g;

    public w(String workspaceName) {
        kotlin.jvm.internal.o.g(workspaceName, "workspaceName");
        this.f367397a = oh5.h.a(new v(workspaceName));
        this.f367398b = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_finder_live_downloader_file_list_check, 0) == 1;
        this.f367399c = oh5.h.a(new u(this));
        this.f367400d = oh5.h.a(new t(this));
        oh5.h.a(new p(this));
        this.f367402f = new LinkedHashMap();
        this.f367403g = kotlinx.coroutines.sync.l.a(false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(tw.w r17, java.lang.String r18, java.lang.String r19, int r20, int r21, java.lang.String r22, boolean r23, di5.p r24, kotlin.coroutines.Continuation r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 645
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tw.w.a(tw.w, java.lang.String, java.lang.String, int, int, java.lang.String, boolean, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0018  */
    /* JADX WARN: Type inference failed for: r6v6, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(tw.w r6, tw.i r7, kotlin.coroutines.Continuation r8) {
        /*
            r6.getClass()
            java.lang.String r0 = "#releaseDownloadJob key="
            boolean r1 = r8 instanceof tw.q
            if (r1 == 0) goto L18
            r1 = r8
            tw.q r1 = (tw.q) r1
            int r2 = r1.f367383i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.f367383i = r2
            goto L1d
        L18:
            tw.q r1 = new tw.q
            r1.<init>(r6, r8)
        L1d:
            java.lang.Object r8 = r1.f367381g
            uh5.a r2 = uh5.a.f373049d
            int r3 = r1.f367383i
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L43
            if (r3 != r4) goto L3b
            java.lang.Object r6 = r1.f367380f
            kotlinx.coroutines.sync.d r6 = (kotlinx.coroutines.sync.d) r6
            java.lang.Object r7 = r1.f367379e
            tw.i r7 = (tw.i) r7
            java.lang.Object r1 = r1.f367378d
            tw.w r1 = (tw.w) r1
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r6
            r6 = r1
            goto L59
        L3b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L43:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.sync.d r8 = r6.f367403g
            r1.f367378d = r6
            r1.f367379e = r7
            r1.f367380f = r8
            r1.f367383i = r4
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            java.lang.Object r1 = r8.b(r5, r1)
            if (r1 != r2) goto L59
            goto L8c
        L59:
            int r1 = r7.f367310c     // Catch: java.lang.Throwable -> L8d
            java.lang.String r2 = r7.f367308a
            int r1 = r1 + (-1)
            r7.f367310c = r1     // Catch: java.lang.Throwable -> L8d
            java.lang.String r1 = "Download.SuperDownloaderWrapCore"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8d
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L8d
            r3.append(r2)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = " ref="
            r3.append(r0)     // Catch: java.lang.Throwable -> L8d
            int r0 = r7.f367310c     // Catch: java.lang.Throwable -> L8d
            r3.append(r0)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L8d
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r5)     // Catch: java.lang.Throwable -> L8d
            int r7 = r7.f367310c     // Catch: java.lang.Throwable -> L8d
            if (r7 > 0) goto L85
            java.util.Map r6 = r6.f367402f     // Catch: java.lang.Throwable -> L8d
            r6.remove(r2)     // Catch: java.lang.Throwable -> L8d
        L85:
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            r8.d(r5)
            oh5.f0 r2 = oh5.f0.f319900a
        L8c:
            return r2
        L8d:
            r6 = move-exception
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            r8.d(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: tw.w.b(tw.w, tw.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0018  */
    /* JADX WARN: Type inference failed for: r12v9, types: [kotlinx.coroutines.sync.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [tw.i] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(tw.w r12, java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            r12.getClass()
            java.lang.String r0 = "#requestUrlDownloadJob key="
            boolean r1 = r14 instanceof tw.r
            if (r1 == 0) goto L18
            r1 = r14
            tw.r r1 = (tw.r) r1
            int r2 = r1.f367389i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.f367389i = r2
            goto L1d
        L18:
            tw.r r1 = new tw.r
            r1.<init>(r12, r14)
        L1d:
            java.lang.Object r14 = r1.f367387g
            uh5.a r2 = uh5.a.f373049d
            int r3 = r1.f367389i
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L43
            if (r3 != r5) goto L3b
            java.lang.Object r12 = r1.f367386f
            kotlinx.coroutines.sync.d r12 = (kotlinx.coroutines.sync.d) r12
            java.lang.Object r13 = r1.f367385e
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r1 = r1.f367384d
            tw.w r1 = (tw.w) r1
            kotlin.ResultKt.throwOnFailure(r14)
            r14 = r12
            r12 = r1
            goto L59
        L3b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L43:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlinx.coroutines.sync.d r14 = r12.f367403g
            r1.f367384d = r12
            r1.f367385e = r13
            r1.f367386f = r14
            r1.f367389i = r5
            kotlinx.coroutines.sync.k r14 = (kotlinx.coroutines.sync.k) r14
            java.lang.Object r1 = r14.b(r4, r1)
            if (r1 != r2) goto L59
            goto L9b
        L59:
            java.util.Map r1 = r12.f367402f     // Catch: java.lang.Throwable -> L9c
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r1 = r1.get(r13)     // Catch: java.lang.Throwable -> L9c
            tw.i r1 = (tw.i) r1     // Catch: java.lang.Throwable -> L9c
            if (r1 != 0) goto L75
            tw.i r1 = new tw.i     // Catch: java.lang.Throwable -> L9c
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            r6 = r1
            r7 = r13
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L9c
            java.util.Map r12 = r12.f367402f     // Catch: java.lang.Throwable -> L9c
            r12.put(r13, r1)     // Catch: java.lang.Throwable -> L9c
        L75:
            r2 = r1
            int r12 = r2.f367310c     // Catch: java.lang.Throwable -> L9c
            int r12 = r12 + r5
            r2.f367310c = r12     // Catch: java.lang.Throwable -> L9c
            java.lang.String r12 = "Download.SuperDownloaderWrapCore"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9c
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L9c
            r1.append(r13)     // Catch: java.lang.Throwable -> L9c
            java.lang.String r13 = " ref="
            r1.append(r13)     // Catch: java.lang.Throwable -> L9c
            int r13 = r2.f367310c     // Catch: java.lang.Throwable -> L9c
            r1.append(r13)     // Catch: java.lang.Throwable -> L9c
            java.lang.String r13 = r1.toString()     // Catch: java.lang.Throwable -> L9c
            com.tencent.mm.sdk.platformtools.m2.j(r12, r13, r4)     // Catch: java.lang.Throwable -> L9c
            kotlinx.coroutines.sync.k r14 = (kotlinx.coroutines.sync.k) r14
            r14.d(r4)
        L9b:
            return r2
        L9c:
            r12 = move-exception
            kotlinx.coroutines.sync.k r14 = (kotlinx.coroutines.sync.k) r14
            r14.d(r4)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: tw.w.c(tw.w, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object d(w wVar, String str, String str2, String str3, Continuation continuation) {
        wVar.getClass();
        m2.j("Download.SuperDownloaderWrapCore", "#unzipToFolder url=" + str + " zipFilePath=" + str2 + " unzipFolder=" + str3, null);
        Object objG = kotlinx.coroutines.l.g(p1.f293216c, new s(wVar, str3, str2, str, null), continuation);
        return objG == uh5.a.f373049d ? objG : f0.f319900a;
    }

    public final String e(String url, String nameAppendix) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(nameAppendix, "nameAppendix");
        boolean z16 = !wk5.n0.K(nameAppendix);
        oh5.g gVar = this.f367399c;
        if (z16) {
            return ((String) ((oh5.n) gVar).getValue()) + '/' + nameAppendix;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append((String) ((oh5.n) gVar).getValue());
        sb6.append('/');
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(url.getBytes()));
        return sb6.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0016  */
    /* JADX WARN: Type inference failed for: r8v10, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            java.lang.String r0 = "url_"
            boolean r1 = r9 instanceof tw.o
            if (r1 == 0) goto L16
            r1 = r9
            tw.o r1 = (tw.o) r1
            int r2 = r1.f367376i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f367376i = r2
            goto L1b
        L16:
            tw.o r1 = new tw.o
            r1.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r1.f367374g
            uh5.a r2 = uh5.a.f373049d
            int r3 = r1.f367376i
            r4 = 0
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L42
            if (r3 != r6) goto L3a
            java.lang.Object r8 = r1.f367373f
            kotlinx.coroutines.sync.d r8 = (kotlinx.coroutines.sync.d) r8
            java.lang.Object r2 = r1.f367372e
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.f367371d
            tw.w r1 = (tw.w) r1
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
            r8 = r2
            goto L6a
        L3a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L42:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r8 == 0) goto L50
            int r9 = r8.length()
            if (r9 != 0) goto L4e
            goto L50
        L4e:
            r9 = r4
            goto L51
        L50:
            r9 = r6
        L51:
            if (r9 == 0) goto L56
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        L56:
            kotlinx.coroutines.sync.d r9 = r7.f367403g
            r1.f367371d = r7
            r1.f367372e = r8
            r1.f367373f = r9
            r1.f367376i = r6
            kotlinx.coroutines.sync.k r9 = (kotlinx.coroutines.sync.k) r9
            java.lang.Object r1 = r9.b(r5, r1)
            if (r1 != r2) goto L69
            return r2
        L69:
            r1 = r7
        L6a:
            java.util.Map r1 = r1.f367402f     // Catch: java.lang.Throwable -> L8d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8d
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L8d
            r2.append(r8)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r8 = r2.toString()     // Catch: java.lang.Throwable -> L8d
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r8 = r1.get(r8)     // Catch: java.lang.Throwable -> L8d
            tw.i r8 = (tw.i) r8     // Catch: java.lang.Throwable -> L8d
            if (r8 == 0) goto L83
            r4 = r6
        L83:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L8d
            kotlinx.coroutines.sync.k r9 = (kotlinx.coroutines.sync.k) r9
            r9.d(r5)
            return r8
        L8d:
            r8 = move-exception
            kotlinx.coroutines.sync.k r9 = (kotlinx.coroutines.sync.k) r9
            r9.d(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: tw.w.f(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
