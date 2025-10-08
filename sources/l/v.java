package l;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes11.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public Context f294806a;

    /* renamed from: b, reason: collision with root package name */
    public String f294807b;

    /* renamed from: c, reason: collision with root package name */
    public int f294808c;

    /* renamed from: d, reason: collision with root package name */
    public String f294809d;

    /* renamed from: e, reason: collision with root package name */
    public l f294810e;

    /* renamed from: f, reason: collision with root package name */
    public String f294811f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f294812g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f294813h;

    /* renamed from: i, reason: collision with root package name */
    public int f294814i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f294815j;

    /* renamed from: k, reason: collision with root package name */
    public int f294816k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f294817l;

    /* renamed from: m, reason: collision with root package name */
    public int f294818m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f294819n;

    public v() {
        this.f294808c = -1;
        this.f294812g = true;
        this.f294813h = false;
        this.f294814i = 3;
        this.f294815j = false;
        this.f294816k = 0;
        this.f294817l = false;
        this.f294818m = 0;
        this.f294819n = false;
    }

    public v a(int i16) {
        if (i16 <= 0) {
            throw new IllegalArgumentException("timeoutMills".concat(" can not less than 0"));
        }
        this.f294808c = i16;
        return this;
    }

    public v b(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context".concat(" can not be null"));
        }
        this.f294806a = context.getApplicationContext();
        return this;
    }

    public v c(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("channel".concat(" can not be empty"));
        }
        this.f294811f = str;
        return this;
    }

    public v d(l lVar) {
        if (lVar == null) {
            throw new IllegalArgumentException("lookupExtra".concat(" can not be null"));
        }
        this.f294810e = lVar;
        return this;
    }

    public w e() {
        Context context = this.f294806a;
        if (context == null) {
            throw new IllegalStateException("mAppContext".concat(" is not initialized yet"));
        }
        String str = this.f294807b;
        if (str == null) {
            throw new IllegalStateException("mHostname".concat(" is not initialized yet"));
        }
        int i16 = this.f294808c;
        if (-1 == i16) {
            throw new IllegalStateException("mTimeoutMills".concat(" is not initialized yet"));
        }
        String str2 = this.f294809d;
        if (str2 == null) {
            throw new IllegalStateException("mDnsIp".concat(" is not initialized yet"));
        }
        l lVar = this.f294810e;
        if (lVar == null) {
            throw new IllegalStateException("mLookupExtra".concat(" is not initialized yet"));
        }
        String str3 = this.f294811f;
        if (str3 != null) {
            return new w(context, str, i16, str2, lVar, str3, this.f294812g, this.f294813h, this.f294814i, this.f294815j, this.f294816k, this.f294817l, this.f294818m, this.f294819n);
        }
        throw new IllegalStateException("mChannel".concat(" is not initialized yet"));
    }

    public v f(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("dnsIp".concat(" can not be empty"));
        }
        this.f294809d = str;
        return this;
    }

    public v g(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("hostname".concat(" can not be empty"));
        }
        this.f294807b = str;
        return this;
    }

    public v(w wVar) {
        this.f294808c = -1;
        this.f294812g = true;
        this.f294813h = false;
        this.f294814i = 3;
        this.f294815j = false;
        this.f294816k = 0;
        this.f294817l = false;
        this.f294818m = 0;
        this.f294819n = false;
        this.f294806a = wVar.f294820a;
        this.f294807b = wVar.f294821b;
        this.f294808c = wVar.f294822c;
        this.f294809d = wVar.f294823d;
        this.f294810e = wVar.f294824e;
        this.f294811f = wVar.f294825f;
        this.f294812g = wVar.f294826g;
        this.f294813h = wVar.f294827h;
        this.f294814i = wVar.f294828i;
        this.f294815j = wVar.f294829j;
        this.f294816k = wVar.f294830k;
        this.f294817l = wVar.f294831l;
        this.f294818m = wVar.f294832m;
        this.f294819n = wVar.f294833n;
    }
}
