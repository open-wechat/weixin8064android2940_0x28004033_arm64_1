package com.tencent.mapsdk.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class rp {

    /* renamed from: c, reason: collision with root package name */
    private static final String f32678c = "https://confinfo.map.qq.com/confinfo?";

    /* renamed from: a, reason: collision with root package name */
    Context f32679a;

    /* renamed from: b, reason: collision with root package name */
    WeakReference<a> f32680b;

    public interface a {
        void f();
    }

    public class b extends AsyncTask<Context, Void, Void> {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:29:0x008f A[PHI: r9
  0x008f: PHI (r9v14 com.tencent.mapsdk.internal.rp$a) = (r9v12 com.tencent.mapsdk.internal.rp$a), (r9v30 com.tencent.mapsdk.internal.rp$a) binds: [B:54:0x00e8, B:28:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Void doInBackground(android.content.Context... r9) throws java.io.IOException {
            /*
                r8 = this;
                int r0 = com.tencent.mapsdk.internal.rm.a()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "https://confinfo.map.qq.com/confinfo?apiKey="
                r1.<init>(r2)
                r2 = 0
                if (r9 == 0) goto L1e
                int r3 = r9.length
                if (r3 <= 0) goto L1e
                r9 = r9[r2]
                android.content.Context r9 = r9.getApplicationContext()
                java.lang.String r9 = com.tencent.mapsdk.internal.rp.a(r9)
                r1.append(r9)
            L1e:
                com.tencent.map.tools.net.NetManager r9 = com.tencent.map.tools.net.NetManager.getInstance()
                com.tencent.map.tools.net.NetRequest$NetRequestBuilder r9 = r9.builder()
                java.lang.String r1 = r1.toString()
                com.tencent.map.tools.net.NetRequest$NetRequestBuilder r9 = r9.url(r1)
                r1 = 3000(0xbb8, float:4.204E-42)
                com.tencent.map.tools.net.NetRequest$NetRequestBuilder r9 = r9.timeOut(r1)
                com.tencent.map.tools.net.NetResponse r9 = r9.doStream()
                r1 = 1
                r3 = 0
                java.io.InputStream r4 = r9.dataStream     // Catch: java.lang.Throwable -> Lbf
                byte[] r5 = com.tencent.mapsdk.internal.kt.b(r4)     // Catch: java.lang.Throwable -> Lc0
                if (r5 == 0) goto L93
                int r6 = r5.length     // Catch: java.lang.Throwable -> Lc0
                if (r6 != 0) goto L46
                goto L93
            L46:
                java.lang.String r6 = new java.lang.String     // Catch: java.lang.Throwable -> Lc0
                r6.<init>(r5)     // Catch: java.lang.Throwable -> Lc0
                org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lc0
                r5.<init>(r6)     // Catch: java.lang.Throwable -> Lc0
                java.lang.String r6 = "error"
                r7 = -1
                int r6 = r5.optInt(r6, r7)     // Catch: java.lang.Throwable -> Lc0
                if (r6 != 0) goto L67
                java.lang.String r6 = "info"
                org.json.JSONObject r5 = r5.optJSONObject(r6)     // Catch: java.lang.Throwable -> Lc0
                if (r5 == 0) goto L67
                java.lang.String r6 = "scenic"
                int r0 = r5.optInt(r6, r0)     // Catch: java.lang.Throwable -> Lc0
            L67:
                if (r4 == 0) goto L6c
                com.tencent.mapsdk.internal.kt.a(r4)
            L6c:
                java.io.InputStream r9 = r9.dataStream
                com.tencent.mapsdk.internal.kt.a(r9)
                int r9 = com.tencent.mapsdk.internal.rm.a()
                if (r0 == r9) goto L78
                r2 = r1
            L78:
                if (r2 == 0) goto Leb
                com.tencent.mapsdk.internal.rp r9 = com.tencent.mapsdk.internal.rp.this
                android.content.Context r9 = r9.f32679a
                if (r9 == 0) goto Leb
                com.tencent.mapsdk.internal.rm.a(r9, r0)
                com.tencent.mapsdk.internal.rp r9 = com.tencent.mapsdk.internal.rp.this
                java.lang.ref.WeakReference<com.tencent.mapsdk.internal.rp$a> r9 = r9.f32680b
                java.lang.Object r9 = r9.get()
                com.tencent.mapsdk.internal.rp$a r9 = (com.tencent.mapsdk.internal.rp.a) r9
                if (r9 == 0) goto Leb
            L8f:
                r9.f()
                goto Leb
            L93:
                if (r4 == 0) goto L98
                com.tencent.mapsdk.internal.kt.a(r4)
            L98:
                java.io.InputStream r9 = r9.dataStream
                com.tencent.mapsdk.internal.kt.a(r9)
                int r9 = com.tencent.mapsdk.internal.rm.a()
                if (r0 == r9) goto La4
                r2 = r1
            La4:
                if (r2 == 0) goto Lbe
                com.tencent.mapsdk.internal.rp r9 = com.tencent.mapsdk.internal.rp.this
                android.content.Context r9 = r9.f32679a
                if (r9 == 0) goto Lbe
                com.tencent.mapsdk.internal.rm.a(r9, r0)
                com.tencent.mapsdk.internal.rp r9 = com.tencent.mapsdk.internal.rp.this
                java.lang.ref.WeakReference<com.tencent.mapsdk.internal.rp$a> r9 = r9.f32680b
                java.lang.Object r9 = r9.get()
                com.tencent.mapsdk.internal.rp$a r9 = (com.tencent.mapsdk.internal.rp.a) r9
                if (r9 == 0) goto Lbe
                r9.f()
            Lbe:
                return r3
            Lbf:
                r4 = r3
            Lc0:
                if (r4 == 0) goto Lc5
                com.tencent.mapsdk.internal.kt.a(r4)
            Lc5:
                if (r9 == 0) goto Lcc
                java.io.InputStream r9 = r9.dataStream
                com.tencent.mapsdk.internal.kt.a(r9)
            Lcc:
                int r9 = com.tencent.mapsdk.internal.rm.a()
                if (r0 == r9) goto Ld3
                r2 = r1
            Ld3:
                if (r2 == 0) goto Leb
                com.tencent.mapsdk.internal.rp r9 = com.tencent.mapsdk.internal.rp.this
                android.content.Context r9 = r9.f32679a
                if (r9 == 0) goto Leb
                com.tencent.mapsdk.internal.rm.a(r9, r0)
                com.tencent.mapsdk.internal.rp r9 = com.tencent.mapsdk.internal.rp.this
                java.lang.ref.WeakReference<com.tencent.mapsdk.internal.rp$a> r9 = r9.f32680b
                java.lang.Object r9 = r9.get()
                com.tencent.mapsdk.internal.rp$a r9 = (com.tencent.mapsdk.internal.rp.a) r9
                if (r9 == 0) goto Leb
                goto L8f
            Leb:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.rp.b.doInBackground(android.content.Context[]):java.lang.Void");
        }

        public /* synthetic */ b(rp rpVar, byte b16) {
            this();
        }
    }

    public rp(Context context, a aVar) {
        this.f32679a = context;
        this.f32680b = new WeakReference<>(aVar);
    }

    private void a() {
        new b(this, (byte) 0).execute(this.f32679a);
    }

    private static int a(String str, int i16) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = new JSONObject(str);
        return (jSONObject.optInt("error", -1) != 0 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("info")) == null) ? i16 : jSONObjectOptJSONObject.optInt("scenic", i16);
    }

    private static /* synthetic */ int b(String str, int i16) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = new JSONObject(str);
        return (jSONObject.optInt("error", -1) != 0 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("info")) == null) ? i16 : jSONObjectOptJSONObject.optInt("scenic", i16);
    }

    public static String a(Context context) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (context == null) {
            return "";
        }
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        return (applicationInfo == null || (bundle = applicationInfo.metaData) == null) ? "" : bundle.getString("TencentMapSDK");
    }
}
