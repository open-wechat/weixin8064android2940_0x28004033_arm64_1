package h9;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public final class q implements k {

    /* renamed from: a, reason: collision with root package name */
    public final Context f260012a;

    /* renamed from: b, reason: collision with root package name */
    public final m0 f260013b;

    /* renamed from: c, reason: collision with root package name */
    public final k f260014c;

    /* renamed from: d, reason: collision with root package name */
    public k f260015d;

    /* renamed from: e, reason: collision with root package name */
    public k f260016e;

    /* renamed from: f, reason: collision with root package name */
    public k f260017f;

    /* renamed from: g, reason: collision with root package name */
    public k f260018g;

    /* renamed from: h, reason: collision with root package name */
    public k f260019h;

    public q(Context context, m0 m0Var, k kVar) {
        this.f260012a = context.getApplicationContext();
        this.f260013b = m0Var;
        kVar.getClass();
        this.f260014c = kVar;
    }

    @Override // h9.k
    public int a(byte[] bArr, int i16, int i17) {
        return this.f260019h.a(bArr, i16, i17);
    }

    @Override // h9.k
    public long b(n nVar) {
        boolean z16 = true;
        j9.a.d(this.f260019h == null);
        String scheme = nVar.f259990a.getScheme();
        int i16 = j9.d0.f278579a;
        Uri uri = nVar.f259990a;
        String scheme2 = uri.getScheme();
        if (!TextUtils.isEmpty(scheme2) && !scheme2.equals("file")) {
            z16 = false;
        }
        Context context = this.f260012a;
        m0 m0Var = this.f260013b;
        if (z16) {
            if (uri.getPath().startsWith("/android_asset/")) {
                if (this.f260016e == null) {
                    this.f260016e = new d(context, m0Var);
                }
                this.f260019h = this.f260016e;
            } else {
                if (this.f260015d == null) {
                    this.f260015d = new v(m0Var);
                }
                this.f260019h = this.f260015d;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f260016e == null) {
                this.f260016e = new d(context, m0Var);
            }
            this.f260019h = this.f260016e;
        } else if ("content".equals(scheme)) {
            if (this.f260017f == null) {
                this.f260017f = new g(context, m0Var);
            }
            this.f260019h = this.f260017f;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            k kVar = this.f260014c;
            if (zEquals) {
                if (this.f260018g == null) {
                    try {
                        this.f260018g = (k) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                    }
                    if (this.f260018g == null) {
                        this.f260018g = kVar;
                    }
                }
                this.f260019h = this.f260018g;
            } else {
                this.f260019h = kVar;
            }
        }
        return this.f260019h.b(nVar);
    }

    @Override // h9.k
    public void close() {
        k kVar = this.f260019h;
        if (kVar != null) {
            try {
                kVar.close();
            } finally {
                this.f260019h = null;
            }
        }
    }

    @Override // h9.k
    public Uri getUri() {
        k kVar = this.f260019h;
        if (kVar == null) {
            return null;
        }
        return kVar.getUri();
    }
}
