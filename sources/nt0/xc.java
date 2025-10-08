package nt0;

import android.content.Context;
import com.tencent.mm.R;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public class xc extends ed {
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b A[RETURN] */
    @Override // nt0.ed
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a(java.lang.String r5, com.tencent.mm.pointers.PInt r6) {
        /*
            r4 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L9
            java.lang.String r5 = ""
            return r5
        L9:
            java.util.Map r0 = r4.f314205a
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r0 = r0.get(r5)
            f4.d r0 = (f4.d) r0
            r1 = 0
            if (r0 != 0) goto L18
            r0 = r1
            goto L26
        L18:
            java.lang.Object r2 = r0.f225779b
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r6.value = r2
            java.lang.Object r0 = r0.f225778a
            java.lang.String r0 = (java.lang.String) r0
        L26:
            if (r0 == 0) goto L29
            return r0
        L29:
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.d9.f182035a
            java.util.Set r2 = nt0.jd.f314292a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r5)
            java.lang.String r3 = "@"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            int r2 = com.tencent.mm.sdk.platformtools.q9.f182457a
            com.tencent.mm.sdk.platformtools.r4 r2 = nt0.jd.g(r2)
            if (r2 == 0) goto L50
            java.lang.String r0 = r2.getString(r0, r1)
            if (r0 == 0) goto L51
            goto L59
        L50:
            r0 = r1
        L51:
            org.json.JSONObject r2 = nt0.ad.f314088a
            if (r2 == 0) goto L59
            java.lang.String r0 = r2.optString(r5, r1)
        L59:
            if (r0 == 0) goto L6d
            r6 = 0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.util.Map r1 = r4.f314205a
            f4.d r2 = new f4.d
            r2.<init>(r0, r6)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            r1.put(r5, r2)
            return r0
        L6d:
            int r0 = com.tencent.mm.sdk.platformtools.q9.f182457a
            com.tencent.mm.sdk.platformtools.r4 r0 = nt0.jd.f(r0)
            if (r0 == 0) goto L7c
            java.lang.String r0 = r0.getString(r5, r1)
            if (r0 == 0) goto L7d
            goto L85
        L7c:
            r0 = r1
        L7d:
            org.json.JSONObject r2 = nt0.cd.f314155a
            if (r2 == 0) goto L85
            java.lang.String r0 = r2.optString(r5, r1)
        L85:
            if (r0 == 0) goto L9b
            r1 = 1
            r6.value = r1
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            java.util.Map r1 = r4.f314205a
            f4.d r2 = new f4.d
            r2.<init>(r0, r6)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            r1.put(r5, r2)
            return r0
        L9b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: nt0.xc.a(java.lang.String, com.tencent.mm.pointers.PInt):java.lang.String");
    }

    @Override // com.tencent.mm.sdk.platformtools.k9
    public void reload() {
        this.f314205a = new ConcurrentHashMap();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        synchronized (cd.class) {
            if (!cd.f314157c) {
                cd.f314157c = true;
                try {
                    int i16 = !sl.a.c() ? R.raw.domain_mainland : R.raw.domain_oversea;
                    if (cd.f314155a == null || cd.f314156b != i16) {
                        ed.c(context, i16, new bd(i16));
                        synchronized (cd.class) {
                            cd.f314157c = false;
                        }
                    } else {
                        synchronized (cd.class) {
                            cd.f314157c = false;
                        }
                    }
                } catch (Throwable th6) {
                    synchronized (cd.class) {
                        cd.f314157c = false;
                        throw th6;
                    }
                }
            }
        }
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        synchronized (ad.class) {
            if (ad.f314090c) {
                return;
            }
            ad.f314090c = true;
            try {
                String strB = sl.a.b();
                if (ad.f314088a != null && ad.f314089b.equals(strB)) {
                    synchronized (ad.class) {
                        ad.f314090c = false;
                    }
                } else {
                    ed.b(context2, strB, new zc(strB));
                    synchronized (ad.class) {
                        ad.f314090c = false;
                    }
                }
            } catch (Throwable th7) {
                synchronized (ad.class) {
                    ad.f314090c = false;
                    throw th7;
                }
            }
        }
    }
}
