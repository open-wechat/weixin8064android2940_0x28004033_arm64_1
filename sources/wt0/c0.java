package wt0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class c0 implements o {

    /* renamed from: d, reason: collision with root package name */
    public final h0 f417005d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f417006e;

    /* renamed from: f, reason: collision with root package name */
    public final r f417007f;

    /* renamed from: g, reason: collision with root package name */
    public final b f417008g;

    /* renamed from: h, reason: collision with root package name */
    public final v f417009h;

    /* renamed from: i, reason: collision with root package name */
    public final s f417010i;

    /* renamed from: m, reason: collision with root package name */
    public final q f417011m;

    /* renamed from: n, reason: collision with root package name */
    public final String f417012n;

    /* renamed from: o, reason: collision with root package name */
    public final q3 f417013o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f417014p = true;

    public c0(String str, Map map, r rVar, b bVar, v vVar, s sVar, q qVar, String str2, q3 q3Var) {
        this.f417005d = new h0(str, null);
        this.f417006e = map;
        this.f417007f = rVar;
        this.f417008g = bVar;
        this.f417009h = vVar;
        this.f417010i = sVar;
        this.f417011m = qVar;
        this.f417012n = str2;
        this.f417013o = q3Var;
    }

    public static void d(h0 h0Var, Map map, s sVar) {
        try {
            InputStream inputStreamA = h0.a(h0Var, map);
            try {
                if (inputStreamA != null) {
                    OutputStream outputStreamC = ((k) sVar).c(h0Var.f417028b);
                    try {
                        if (outputStreamC != null) {
                            int i16 = wm5.d.f393989a;
                            byte[] bArr = new byte[16384];
                            while (true) {
                                int i17 = inputStreamA.read(bArr);
                                if (-1 == i17) {
                                    break;
                                } else {
                                    outputStreamC.write(bArr, 0, i17);
                                }
                            }
                            outputStreamC.flush();
                            m2.j("Luggage.AppBrandSimpleImageLoader.LoadTask", "doNetworkDownload, imageURL: %s, downloaded", h0Var);
                        } else {
                            m2.e("Luggage.AppBrandSimpleImageLoader.LoadTask", "doNetworkDownload URL.openWrite, get NULL output, url=%s", h0Var);
                        }
                        if (outputStreamC != null) {
                            outputStreamC.close();
                        }
                    } finally {
                    }
                } else {
                    m2.e("Luggage.AppBrandSimpleImageLoader.LoadTask", "doNetworkDownload URL.openRead, get NULL input, url=%s", h0Var);
                }
                if (inputStreamA != null) {
                    inputStreamA.close();
                }
            } finally {
            }
        } catch (IOException e16) {
            m2.e("Luggage.AppBrandSimpleImageLoader.LoadTask", "doNetworkDownload URL.openRead failed, url=%s, e=%s", h0Var, e16);
            ((k) sVar).a(h0Var.f417028b);
        }
    }

    @Override // wt0.o
    public void a() {
        Bitmap bitmapA = ((n) this.f417009h).a(e());
        if (bitmapA != null && !bitmapA.isRecycled()) {
            e();
            x xVar = new x(this, bitmapA);
            q3 q3Var = this.f417013o;
            if (q3Var != null) {
                q3Var.post(xVar);
                return;
            } else {
                x3.h(xVar);
                return;
            }
        }
        b bVar = this.f417008g;
        p pVar = bVar.f416997d;
        h0 h0Var = this.f417005d;
        boolean zD = pVar.d(h0Var.f417028b);
        p pVar2 = bVar.f416997d;
        String str = h0Var.f417028b;
        if (zD) {
            pVar2.a(str, this);
            return;
        }
        pVar2.getClass();
        if (!x8.K0(str)) {
            ((HashMap) pVar2.f417041c).put(str, Boolean.TRUE);
        }
        c();
    }

    @Override // wt0.o
    public void b() {
        b bVar = this.f417008g;
        u uVar = (u) ((ConcurrentHashMap) bVar.f416995b).remove(this.f417012n + e());
        if (uVar != null) {
            ((ConcurrentHashMap) bVar.f416994a).remove(uVar);
        }
    }

    public final void c() {
        List list;
        List list2;
        h0 h0Var = this.f417005d;
        b bVar = this.f417008g;
        try {
            Bitmap bitmapF = f();
            if (bitmapF == null || bitmapF.isRecycled()) {
                return;
            }
            bVar.f416997d.e(h0Var.f417028b);
            p pVar = bVar.f416997d;
            pVar.getClass();
            String str = h0Var.f417028b;
            if (!x8.K0(str) && (list2 = (List) ((HashMap) pVar.f417040b).get(str)) != null) {
                list2.remove(this);
            }
            h(bitmapF);
            pVar.c(str);
        } catch (m0 e16) {
            bVar.f416997d.e(h0Var.f417028b);
            p pVar2 = bVar.f416997d;
            String str2 = h0Var.f417028b;
            pVar2.b(str2);
            h(null);
            if (e16 instanceof j0) {
                ((k) bVar.f416999f).a(str2);
            }
        } catch (IOException e17) {
            m2.n("Luggage.AppBrandSimpleImageLoader.LoadTask", e17, " doIOJobImpl, io exp ", new Object[0]);
            bVar.f416997d.e(h0Var.f417028b);
            p pVar3 = bVar.f416997d;
            pVar3.getClass();
            String str3 = h0Var.f417028b;
            if (!x8.K0(str3) && (list = (List) ((HashMap) pVar3.f417040b).get(str3)) != null) {
                list.remove(this);
            }
            pVar3.c(str3);
            if (e17 instanceof FileNotFoundException) {
                h(null);
            }
        }
    }

    public final String e() {
        return b.h(this.f417005d.f417027a, this.f417007f, this.f417011m);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap f() throws wt0.l0, wt0.j0, wt0.k0, java.io.FileNotFoundException {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wt0.c0.f():android.graphics.Bitmap");
    }

    public final void g(Bitmap bitmap) {
        b bVar = this.f417008g;
        u uVar = (u) ((ConcurrentHashMap) bVar.f416995b).remove(this.f417012n + e());
        if (uVar != null) {
            uVar.onBitmapLoaded(bitmap);
            ((ConcurrentHashMap) bVar.f416994a).remove(uVar);
        }
    }

    public final void h(Bitmap bitmap) {
        if (bitmap != null) {
            bitmap.isRecycled();
        }
        v vVar = this.f417009h;
        r rVar = this.f417007f;
        if (rVar != null && bitmap != null && !bitmap.isRecycled()) {
            Bitmap bitmapC = rVar.c(bitmap);
            if (bitmapC != bitmap) {
                ((n) vVar).getClass();
                bitmap.isRecycled();
            }
            bitmap = bitmapC;
        }
        ((n) vVar).b(e(), bitmap);
        if (bitmap != null) {
            bitmap.isRecycled();
        }
        z zVar = new z(this, bitmap);
        q3 q3Var = this.f417013o;
        if (q3Var != null) {
            q3Var.post(zVar);
        } else {
            x3.h(zVar);
        }
    }
}
