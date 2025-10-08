package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import com.tencent.mm.R;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class y8 implements com.tencent.mm.sdk.platformtools.k6 {

    /* renamed from: s, reason: collision with root package name */
    public static final Pattern f181521s = Pattern.compile("image/[A-Za-z0-9]+");

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f181522t = Pattern.compile("filename=[A-Za-z0-9@.]+.[A-Za-z0-9]+");

    /* renamed from: d, reason: collision with root package name */
    public final Context f181523d;

    /* renamed from: e, reason: collision with root package name */
    public String f181524e;

    /* renamed from: f, reason: collision with root package name */
    public final String f181525f;

    /* renamed from: g, reason: collision with root package name */
    public String f181526g;

    /* renamed from: h, reason: collision with root package name */
    public String f181527h;

    /* renamed from: i, reason: collision with root package name */
    public final String f181528i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f181529m;

    /* renamed from: n, reason: collision with root package name */
    public final int f181530n;

    /* renamed from: o, reason: collision with root package name */
    public final b9 f181531o;

    /* renamed from: p, reason: collision with root package name */
    public final a9 f181532p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f181533q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f181534r = false;

    public y8(Context context, String str, String str2, String str3, boolean z16, int i16, b9 b9Var, a9 a9Var) {
        this.f181523d = context;
        this.f181524e = str;
        this.f181525f = str2;
        this.f181528i = str3;
        this.f181529m = z16;
        this.f181530n = i16;
        this.f181531o = b9Var;
        this.f181532p = a9Var;
        rd5.u0 u0Var = rd5.t0.f344539d;
        v8 v8Var = new v8(this, context);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(v8Var, 1000L, false);
    }

    public static byte[] e(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            try {
                try {
                    int i16 = inputStream.read(bArr, 0, 8192);
                    if (i16 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i16);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUtil", "inputStreamToBytes failed: %s", e16.getMessage());
                    if (inputStream == null) {
                        return null;
                    }
                    try {
                        inputStream.close();
                        return null;
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUtil", "close input stream failed: %s", e17.getMessage());
                        return null;
                    }
                }
            } catch (Throwable th6) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e18) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUtil", "close input stream failed: %s", e18.getMessage());
                    }
                }
                throw th6;
            }
        }
        byteArrayOutputStream.flush();
        try {
            inputStream.close();
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUtil", "close input stream failed: %s", e19.getMessage());
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c3 A[Catch: Exception -> 0x00fc, TryCatch #2 {Exception -> 0x00fc, blocks: (B:20:0x0054, B:22:0x005e, B:23:0x0068, B:46:0x00b7, B:48:0x00c3, B:50:0x00c9, B:51:0x00ce, B:45:0x00a4), top: B:92:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016c A[Catch: all -> 0x018d, Exception -> 0x0190, TRY_LEAVE, TryCatch #9 {Exception -> 0x0190, all -> 0x018d, blocks: (B:58:0x0121, B:70:0x016c, B:64:0x0148, B:66:0x0150, B:67:0x0156, B:69:0x0166, B:72:0x0179), top: B:101:0x0121 }] */
    @Override // com.tencent.mm.sdk.platformtools.k6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.y8.a():boolean");
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        this.f181534r = true;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f181533q;
        if (r3Var != null && r3Var.isShowing()) {
            r3Var.dismiss();
        }
        if (1 == this.f181530n) {
            this.f181531o.a(this.f181526g);
        } else {
            boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(this.f181527h);
            Context context = this.f181523d;
            if (zK0) {
                co.a.makeText(context, context.getString(R.string.f49426lb1), 1).show();
            } else {
                co.a.makeText(context, this.f181527h, 1).show();
            }
        }
        return true;
    }

    public final void c() throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        int responseCode;
        try {
            httpURLConnection = (HttpURLConnection) new URL(this.f181524e).openConnection();
        } catch (Exception e16) {
            e = e16;
            httpURLConnection = null;
            inputStream = null;
        } catch (Throwable th6) {
            th = th6;
            httpURLConnection = null;
            inputStream = null;
        }
        try {
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty("Cookie", this.f181528i);
            httpURLConnection.setRequestProperty("referer", this.f181525f);
            httpURLConnection.setAllowUserInteraction(true);
            responseCode = httpURLConnection.getResponseCode();
        } catch (Exception e17) {
            e = e17;
            inputStream = null;
        } catch (Throwable th7) {
            th = th7;
            inputStream = null;
            f(httpURLConnection, inputStream, null);
            throw th;
        }
        if (responseCode == 200) {
            String contentType = httpURLConnection.getContentType();
            inputStream = httpURLConnection.getInputStream();
            try {
                try {
                    g(contentType, httpURLConnection.getHeaderField("Content-Disposition"), inputStream, null);
                } catch (Throwable th8) {
                    th = th8;
                    f(httpURLConnection, inputStream, null);
                    throw th;
                }
            } catch (Exception e18) {
                e = e18;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUtil", "init http url connection failed : %s", e.getMessage());
                f(httpURLConnection, inputStream, null);
                return;
            }
            f(httpURLConnection, inputStream, null);
            return;
        }
        if (responseCode == 301 || responseCode == 302) {
            String headerField = httpURLConnection.getHeaderField("Location");
            if (headerField == null) {
                headerField = httpURLConnection.getHeaderField(oa.b.LOCATION);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUtil", "redirect url = %s", headerField);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(headerField)) {
                this.f181524e = headerField;
                c();
                f(httpURLConnection, null, null);
                return;
            }
        }
        this.f181527h = this.f181523d.getString(R.string.f49426lb1);
        f(httpURLConnection, null, null);
    }

    public final String d(String str) {
        String strD;
        if (this.f181530n == 1) {
            com.tencent.mm.vfs.r7 r7Var = com.tencent.mm.vfs.q7.f199827a;
            strD = vj0.b.i0("WebImageCache").o() + "/";
        } else {
            ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
            strD = mt4.c.d();
        }
        String str2 = strD + String.format(Locale.US, "mmexport%s_%d.%s", com.tencent.mm.sdk.platformtools.z2.a(this.f181524e), Long.valueOf(System.currentTimeMillis()), str);
        this.f181526g = str2;
        return str2;
    }

    public final void f(HttpURLConnection httpURLConnection, InputStream inputStream, OutputStream outputStream) throws IOException {
        if (httpURLConnection != null) {
            try {
                httpURLConnection.getInputStream().close();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUtil", e16.getMessage(), null);
            }
            httpURLConnection.disconnect();
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewUtil", e17, "", new Object[0]);
            }
        }
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewUtil", e18, "", new Object[0]);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(java.lang.String r4, java.lang.String r5, java.io.InputStream r6, java.io.OutputStream r7) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.y8.g(java.lang.String, java.lang.String, java.io.InputStream, java.io.OutputStream):void");
    }
}
