package dg1;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class h extends zf1.a {

    /* renamed from: c, reason: collision with root package name */
    public static h f211115c;

    /* renamed from: b, reason: collision with root package name */
    public Map f211116b = null;

    public h() throws Throwable {
        d();
    }

    public static g c(String str) throws Throwable {
        if (f211115c == null) {
            h hVar = new h();
            f211115c = hVar;
            zf1.a.a(hVar);
        }
        h hVar2 = f211115c;
        if (hVar2.f211116b == null) {
            hVar2.d();
        }
        return (g) ((HashMap) hVar2.f211116b).get(str);
    }

    @Override // zf1.a
    public void b() {
        f211115c = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00c5 A[Catch: Exception -> 0x00c8, TRY_LEAVE, TryCatch #4 {Exception -> 0x00c8, blocks: (B:55:0x00c0, B:57:0x00c5), top: B:65:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() throws java.lang.Throwable {
        /*
            r7 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r7.f211116b = r0
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.AssetManager r0 = r0.getAssets()
            r1 = 0
            java.lang.String r2 = "emojiconf"
            java.io.InputStream r0 = r0.open(r2)     // Catch: java.lang.Throwable -> La2 java.io.IOException -> La7
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L98 java.io.IOException -> L9d
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L98 java.io.IOException -> L9d
            java.lang.String r4 = "utf-8"
            r3.<init>(r0, r4)     // Catch: java.lang.Throwable -> L98 java.io.IOException -> L9d
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L98 java.io.IOException -> L9d
        L21:
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            if (r1 == 0) goto L8d
            java.lang.String r3 = "icon_"
            boolean r1 = r1.contains(r3)     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            if (r1 == 0) goto L21
            dg1.g r1 = new dg1.g     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            r1.<init>()     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
        L34:
            java.lang.String r3 = r2.readLine()     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            if (r3 == 0) goto L21
            java.lang.String r4 = "img"
            boolean r4 = r3.contains(r4)     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            if (r4 == 0) goto L43
            goto L21
        L43:
            java.lang.String r4 = "="
            int r4 = r3.indexOf(r4)     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            int r4 = r4 + 1
            int r5 = r3.length()     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            if (r4 < r5) goto L52
            goto L21
        L52:
            java.lang.String r4 = r3.substring(r4)     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            java.lang.String r5 = "iphone"
            boolean r5 = r3.startsWith(r5)     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            if (r5 == 0) goto L61
            r1.f211112b = r4     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            goto L83
        L61:
            java.lang.String r5 = "android"
            boolean r5 = r3.startsWith(r5)     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            if (r5 == 0) goto L6c
            r1.f211111a = r4     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            goto L83
        L6c:
            java.lang.String r5 = "s60v3"
            boolean r5 = r3.startsWith(r5)     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            if (r5 == 0) goto L78
            r1.f211113c = r4     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            goto L83
        L78:
            java.lang.String r5 = "s60v5"
            boolean r3 = r3.startsWith(r5)     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            if (r3 == 0) goto L83
            r1.f211114d = r4     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
        L83:
            java.util.Map r3 = r7.f211116b     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            java.lang.String r4 = r1.f211111a     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            r3.put(r4, r1)     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L96
            goto L34
        L8b:
            r1 = move-exception
            goto Lbe
        L8d:
            r2.close()     // Catch: java.lang.Exception -> Lbd
            if (r0 == 0) goto Lbd
        L92:
            r0.close()     // Catch: java.lang.Exception -> Lbd
            goto Lbd
        L96:
            r1 = move-exception
            goto Lab
        L98:
            r2 = move-exception
            r6 = r2
            r2 = r1
            r1 = r6
            goto Lbe
        L9d:
            r2 = move-exception
            r6 = r2
            r2 = r1
            r1 = r6
            goto Lab
        La2:
            r0 = move-exception
            r2 = r1
            r1 = r0
            r0 = r2
            goto Lbe
        La7:
            r0 = move-exception
            r2 = r1
            r1 = r0
            r0 = r2
        Lab:
            java.lang.String r3 = "MicroMsg.EmojiCovertMap"
            java.lang.String r4 = ""
            r5 = 0
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L8b
            com.tencent.mm.sdk.platformtools.m2.n(r3, r1, r4, r5)     // Catch: java.lang.Throwable -> L8b
            if (r2 == 0) goto Lba
            r2.close()     // Catch: java.lang.Exception -> Lbd
        Lba:
            if (r0 == 0) goto Lbd
            goto L92
        Lbd:
            return
        Lbe:
            if (r2 == 0) goto Lc3
            r2.close()     // Catch: java.lang.Exception -> Lc8
        Lc3:
            if (r0 == 0) goto Lc8
            r0.close()     // Catch: java.lang.Exception -> Lc8
        Lc8:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: dg1.h.d():void");
    }
}
