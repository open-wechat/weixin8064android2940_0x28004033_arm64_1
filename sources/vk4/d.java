package vk4;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f383991a = new d();

    public final String a(String shareLink, String str) {
        kotlin.jvm.internal.o.g(shareLink, "shareLink");
        if (shareLink.length() == 0) {
            return shareLink;
        }
        Uri uri = Uri.parse(shareLink);
        if (!x8.K0(uri.getQueryParameter("promoterShareLink")) || x8.K0(str)) {
            return shareLink;
        }
        String queryParameter = Uri.parse(str).getQueryParameter("promoterShareLink");
        if (x8.K0(queryParameter)) {
            return shareLink;
        }
        String string = uri.buildUpon().appendQueryParameter("promoterShareLink", queryParameter).build().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r0 == 0) goto L1d
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r0 != 0) goto L1d
            android.net.Uri r0 = android.net.Uri.parse(r5)
            java.lang.String r1 = "promoterShareLink"
            java.lang.String r0 = r0.getQueryParameter(r1)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 != 0) goto L1d
            goto L1e
        L1d:
            r0 = r4
        L1e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getLastGMsgIdWithUrl current url is "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = ", local id is "
            r1.append(r5)
            r1.append(r4)
            java.lang.String r4 = ", result is "
            r1.append(r4)
            r1.append(r0)
            java.lang.String r4 = r1.toString()
            r5 = 0
            java.lang.String r1 = "MpWebviewShareLinkHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vk4.d.b(java.lang.String, java.lang.String):java.lang.String");
    }
}
