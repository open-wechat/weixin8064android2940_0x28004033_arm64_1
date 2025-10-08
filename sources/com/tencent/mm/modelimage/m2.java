package com.tencent.mm.modelimage;

import android.graphics.Bitmap;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class m2 implements d30.y {

    /* renamed from: a, reason: collision with root package name */
    public final List f66992a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public l2 f66993b = null;

    /* renamed from: c, reason: collision with root package name */
    public boolean f66994c = false;

    public static String c(String str) {
        try {
            String strEncode = URLEncoder.encode(str, rv.f32703b);
            if (x8.K0(strEncode)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UrlImageCacheService", "encode result is null: " + str, null);
                return null;
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(vj0.b.l());
            int length = strEncode.length();
            int i16 = 0;
            while (i16 < length) {
                sb6.append('/');
                int i17 = i16 + 20;
                if (i17 < length) {
                    sb6.append(strEncode.substring(i16, i17));
                    i16 = i17;
                } else {
                    sb6.append(strEncode.substring(i16, length));
                    i16 = length;
                }
            }
            return sb6.toString();
        } catch (UnsupportedEncodingException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UrlImageCacheService", "try encode unsupport character: " + str, null);
            return null;
        }
    }

    @Override // d30.y
    public void a(Bitmap bitmap, byte[] bArr) throws NoSuchAlgorithmException {
        boolean zD0;
        d30.l0 l0Var;
        d30.l0 l0Var2;
        if (bitmap == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UrlImageCacheService", "load from url failed: " + this.f66993b.f66971a, null);
            if (!this.f66994c && (l0Var2 = (d30.l0) this.f66993b.f66973c.get()) != null) {
                l0Var2.a(this.f66993b.f66971a, bitmap, null);
            }
            this.f66993b = null;
            e();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UrlImageCacheService", "load from %s successed", this.f66993b.f66971a);
        if (x8.K0(this.f66993b.f66972b) || bArr == null) {
            zD0 = true;
        } else {
            String strG = rj.k.g(bArr);
            zD0 = x8.D0(strG, this.f66993b.f66972b);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UrlImageCacheService", "orgmd5:%s newmd5:%s checkReuslt:%s", this.f66993b.f66972b, strG, Boolean.valueOf(zD0));
        }
        if (zD0) {
            String strC = c(this.f66993b.f66971a);
            new j2(this).execute(new k2(strC, bitmap));
            if (!this.f66994c) {
                c2.da().c(this.f66993b.f66971a, bitmap);
                d30.l0 l0Var3 = (d30.l0) this.f66993b.f66973c.get();
                if (l0Var3 != null) {
                    l0Var3.a(this.f66993b.f66971a, bitmap, strC);
                }
            }
        } else if (!this.f66994c && (l0Var = (d30.l0) this.f66993b.f66973c.get()) != null) {
            l0Var.a(this.f66993b.f66971a, null, "");
        }
        this.f66993b = null;
        e();
    }

    public final void b(String str, d30.l0 l0Var) {
        if (x8.K0(str) || l0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UrlImageCacheService", "url is null or nil, or callback is null", null);
            return;
        }
        l2 l2Var = this.f66993b;
        if (l2Var != null && l2Var.f66971a.equals(str) && this.f66993b.f66973c.get() == l0Var) {
            this.f66994c = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UrlImageCacheService", "cancel task that is loading, url:%s", str);
            return;
        }
        List<l2> list = this.f66992a;
        for (l2 l2Var2 : list) {
            if (l2Var2.f66971a.equals(str) && l2Var2.f66973c.get() == l0Var) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UrlImageCacheService", "cancel task, url:%s", str);
                ((LinkedList) list).remove(l2Var2);
                return;
            }
        }
    }

    public final void d(String str, String str2, d30.l0 l0Var) {
        if (x8.K0(str) || l0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UrlImageCacheService", "url is null or nil, or callback is null", null);
            return;
        }
        l2 l2Var = this.f66993b;
        if (l2Var != null && l2Var.f66971a.equals(str) && this.f66993b.f66973c.get() == l0Var) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UrlImageCacheService", "url and callback is loading", null);
            return;
        }
        List<l2> list = this.f66992a;
        for (l2 l2Var2 : list) {
            if (l2Var2.f66971a.equals(str) && l2Var2.f66973c.get() == l0Var) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UrlImageCacheService", "url and callback is loading", null);
                return;
            }
        }
        ((LinkedList) list).add(new l2(str, str2, l0Var));
        e();
    }

    public final void e() {
        d30.l0 l0Var;
        if (!x3.e()) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UrlImageCacheService", "err call tryLoadImage:%s", new c4());
        }
        if (this.f66993b == null) {
            List list = this.f66992a;
            if (((LinkedList) list).size() == 0) {
                return;
            }
            this.f66993b = (l2) ((LinkedList) list).get(0);
            ((LinkedList) list).remove(0);
            this.f66994c = false;
            Bitmap bitmapB = c2.da().b(this.f66993b.f66971a);
            if (bitmapB == null) {
                new i2(this).execute(this.f66993b.f66971a);
                return;
            }
            l2 l2Var = this.f66993b;
            String str = l2Var.f66971a;
            if (!this.f66994c && (l0Var = (d30.l0) l2Var.f66973c.get()) != null) {
                String str2 = this.f66993b.f66971a;
                l0Var.a(str2, bitmapB, c(str2));
            }
            this.f66993b = null;
            e();
        }
    }
}
