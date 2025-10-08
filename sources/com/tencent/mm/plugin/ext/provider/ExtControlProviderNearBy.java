package com.tencent.mm.plugin.ext.provider;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import bv4.n0;
import bz1.f;
import bz1.h;
import bz1.i;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.g;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import rg0.j1;
import rt.a0;
import rt.c0;
import rt.e0;
import ru0.c;
import ru0.e;
import ru0.p;
import wq4.pv3;

/* loaded from: classes9.dex */
public final class ExtControlProviderNearBy extends ExtContentProviderBase implements e0 {
    public static final UriMatcher A;
    public static boolean B;
    public static final e4 C;

    /* renamed from: z, reason: collision with root package name */
    public static final String[] f94358z = {"nickname", "avatar", "distance", "signature", "sex"};

    /* renamed from: o, reason: collision with root package name */
    public int f94359o;

    /* renamed from: p, reason: collision with root package name */
    public List f94360p;

    /* renamed from: q, reason: collision with root package name */
    public e f94361q;

    /* renamed from: r, reason: collision with root package name */
    public xu4.e f94362r;

    /* renamed from: s, reason: collision with root package name */
    public Set f94363s;

    /* renamed from: t, reason: collision with root package name */
    public CountDownLatch f94364t;

    /* renamed from: u, reason: collision with root package name */
    public CountDownLatch f94365u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f94366v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f94367w = false;

    /* renamed from: x, reason: collision with root package name */
    public final u0 f94368x = new h(this);

    /* renamed from: y, reason: collision with root package name */
    public final c f94369y = new i(this);

    static {
        String str = a3.f181961b + ".plugin.ext.NearBy";
        UriMatcher uriMatcher = new UriMatcher(-1);
        A = uriMatcher;
        uriMatcher.addURI(str, "male", 1);
        uriMatcher.addURI(str, "female", 2);
        uriMatcher.addURI(str, FlattProperty.PROC_ALL, 0);
        B = false;
        C = new e4(new f(), false);
    }

    public static void n(ExtControlProviderNearBy extControlProviderNearBy) {
        extControlProviderNearBy.getClass();
        if (!j1.a()) {
            m2.j("MicroMsg.ExtControlProviderNearBy", "!MMCore.hasSetUin()", null);
            return;
        }
        j1.d().s(148, extControlProviderNearBy.f94368x);
        e eVar = extControlProviderNearBy.f94361q;
        if (eVar != null) {
            ((p) eVar).k(extControlProviderNearBy.f94369y);
        }
    }

    public static void r(boolean z16) {
        e4 e4Var = C;
        if (!z16) {
            e4Var.c(0L, 0L);
        } else {
            B = true;
            e4Var.c(15000L, 15000L);
        }
    }

    @Override // rt.e0
    public void U(String str) {
        m2.j("MicroMsg.ExtControlProviderNearBy", "notifyChanged: " + str, null);
        if (this.f94366v) {
            m2.j("MicroMsg.ExtControlProviderNearBy", "has finished", null);
        } else {
            o(p(str));
            this.f94365u.countDown();
        }
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public String getType(Uri uri) {
        this.f94359o = -1;
        int iMatch = A.match(uri);
        if (iMatch == 0) {
            this.f94359o = 1;
            return null;
        }
        if (iMatch == 1) {
            this.f94359o = 3;
            return null;
        }
        if (iMatch != 2) {
            this.f94359o = -1;
            return null;
        }
        this.f94359o = 4;
        return null;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    public final void o(pv3 pv3Var) {
        String str;
        if (pv3Var == null || (str = pv3Var.f407688d) == null) {
            m2.e("MicroMsg.ExtControlProviderNearBy", "lbsContactInfo is null or lbsContactInfo's userName is null", null);
            return;
        }
        ((HashSet) this.f94363s).add(str);
        c0 c0Var = (c0) n0.c(c0.class);
        String str2 = pv3Var.f407688d;
        ((w) c0Var).getClass();
        Bitmap bitmapA = g.a(str2);
        m2.j("MicroMsg.ExtControlProviderNearBy", "countDownLatchGet now count: " + this.f94365u.getCount(), null);
        if (bitmapA != null) {
            m2.j("MicroMsg.ExtControlProviderNearBy", "countDownLatchGet countDown now", null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] byteArray = new byte[0];
            if (bitmapA.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
                byteArray = byteArrayOutputStream.toByteArray();
            }
            ((HashSet) this.f94363s).remove(pv3Var.f407688d);
            this.f94362r.a(new Object[]{pv3Var.f407689e, byteArray, pv3Var.f407693i, pv3Var.f407692h, Integer.valueOf(pv3Var.f407694m)});
            m2.j("MicroMsg.ExtControlProviderNearBy", "bitmap recycle %s", bitmapA);
            bitmapA.recycle();
        }
    }

    public final pv3 p(String str) {
        if (str == null || str.length() <= 0) {
            m2.e("MicroMsg.ExtControlProviderNearBy", "username is null or nill", null);
            return null;
        }
        for (pv3 pv3Var : this.f94360p) {
            if (pv3Var.f407688d.equals(str)) {
                return pv3Var;
            }
        }
        return null;
    }

    public final void q() {
        this.f94360p = new ArrayList();
        this.f94362r = new xu4.e(f94358z);
        this.f94364t = new CountDownLatch(1);
        this.f94365u = null;
        this.f94363s = new HashSet();
        this.f94360p = new ArrayList();
        this.f94366v = false;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        m2.j("MicroMsg.ExtControlProviderNearBy", "query() " + uri, null);
        Context context = getContext();
        this.f94337g = c(uri);
        g(context);
        this.f94339i = 15;
        boolean z16 = x8.f182599a;
        this.f94335e = SystemClock.elapsedRealtime();
        if (uri == null) {
            k(3);
            return null;
        }
        if (x8.K0(this.f94337g) || x8.K0(d())) {
            k(3);
            return null;
        }
        if (B) {
            m2.s("MicroMsg.ExtControlProviderNearBy", "isDoingRequest, return null", null);
            k(5);
            return null;
        }
        r(true);
        if (!b()) {
            r(false);
            k(1);
            return this.f94334d;
        }
        if (!i(getContext())) {
            m2.s("MicroMsg.ExtControlProviderNearBy", "invalid appid ! return null", null);
            r(false);
            k(2);
            return null;
        }
        m2.j("MicroMsg.ExtControlProviderNearBy", "find type = " + this.f94359o, null);
        getType(uri);
        if (this.f94359o < 0) {
            m2.e("MicroMsg.ExtControlProviderNearBy", "unkown uri, return null", null);
            r(false);
            k(3);
            return null;
        }
        try {
            q();
            if (j1.a()) {
                j1.d().a(148, this.f94368x);
                x3.h(new bz1.g(this));
            } else {
                m2.j("MicroMsg.ExtControlProviderNearBy", "!MMCore.hasSetUin()", null);
            }
            m2.j("MicroMsg.ExtControlProviderNearBy", "wait for get lbs info", null);
            CountDownLatch countDownLatch = this.f94364t;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (!countDownLatch.await(15000L, timeUnit)) {
                m2.s("MicroMsg.ExtControlProviderNearBy", "countDownLatchWait time out", null);
            }
            if (this.f94365u != null) {
                m2.j("MicroMsg.ExtControlProviderNearBy", "get lbs info success, wait for get lbs friend", null);
                if (!this.f94365u.await(15000L, timeUnit)) {
                    m2.s("MicroMsg.ExtControlProviderNearBy", "countDownLatchGet time out", null);
                }
            } else {
                m2.j("MicroMsg.ExtControlProviderNearBy", "not init countDownGet. return null", null);
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.ExtControlProviderNearBy", e16.getMessage(), null);
            m2.n("MicroMsg.ExtControlProviderNearBy", e16, "", new Object[0]);
            k(4);
        }
        r(false);
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.da().n(this);
        this.f94366v = true;
        if (((HashSet) this.f94363s).size() > 0) {
            Iterator it = ((HashSet) this.f94363s).iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                m2.j("MicroMsg.ExtControlProviderNearBy", "add lbsfriend has no avatar: " + str3, null);
                pv3 pv3VarP = p(str3);
                if (pv3VarP != null && pv3VarP.f407688d != null) {
                    this.f94362r.a(new Object[]{pv3VarP.f407689e, null, pv3VarP.f407693i, pv3VarP.f407692h, Integer.valueOf(pv3VarP.f407694m)});
                }
            }
        } else {
            m2.j("MicroMsg.ExtControlProviderNearBy", "all user has got avatar", null);
        }
        xu4.e eVar = this.f94362r;
        if (eVar == null || eVar.f427795f <= 0) {
            k(4);
        } else {
            k(0);
        }
        m2.j("MicroMsg.ExtControlProviderNearBy", "return now", null);
        return this.f94362r;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
