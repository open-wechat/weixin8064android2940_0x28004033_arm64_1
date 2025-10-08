package xp4;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class l3 {

    /* renamed from: a, reason: collision with root package name */
    public int f426036a;

    /* renamed from: b, reason: collision with root package name */
    public int f426037b;

    /* renamed from: c, reason: collision with root package name */
    public final String f426038c;

    /* renamed from: d, reason: collision with root package name */
    public final int f426039d;

    /* renamed from: e, reason: collision with root package name */
    public Object f426040e;

    /* renamed from: f, reason: collision with root package name */
    public String f426041f;

    /* renamed from: g, reason: collision with root package name */
    public String f426042g;

    /* renamed from: h, reason: collision with root package name */
    public Object f426043h;

    /* renamed from: i, reason: collision with root package name */
    public String f426044i;

    /* renamed from: j, reason: collision with root package name */
    public int f426045j;

    /* renamed from: k, reason: collision with root package name */
    public int f426046k;

    /* renamed from: l, reason: collision with root package name */
    public int f426047l;

    /* renamed from: m, reason: collision with root package name */
    public String f426048m;

    /* renamed from: n, reason: collision with root package name */
    public int f426049n = 0;

    /* renamed from: o, reason: collision with root package name */
    public i8 f426050o = null;

    /* renamed from: p, reason: collision with root package name */
    public int f426051p = 1;

    /* renamed from: q, reason: collision with root package name */
    public String f426052q = null;

    public l3(int i16, int i17, String str, int i18, Object obj) {
        this.f426036a = i16;
        this.f426037b = i17;
        this.f426038c = str;
        this.f426039d = i18;
        this.f426040e = obj;
    }

    public int a() {
        return this.f426047l;
    }

    public Object b(Class cls) {
        if (cls.isInstance(this.f426040e)) {
            return cls.cast(this.f426040e);
        }
        return null;
    }

    public int c() {
        return this.f426046k;
    }

    public String d() {
        Object obj;
        int i16 = this.f426049n;
        if ((i16 != 2 && i16 != 5) || (obj = this.f426040e) == null || !(obj instanceof Bundle)) {
            return "";
        }
        Bundle bundle = (Bundle) obj;
        if (!bundle.containsKey("msgUsername")) {
            return "";
        }
        String string = bundle.getString("msgUsername");
        boolean z16 = x8.f182599a;
        return string == null ? "" : string;
    }

    public String e() {
        Object obj = this.f426040e;
        boolean z16 = obj instanceof Bundle;
        String str = this.f426038c;
        if (z16) {
            String string = ((Bundle) obj).getString("AppendURL_" + str);
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        return str;
    }

    public boolean equals(Object obj) {
        return obj instanceof l3 ? hashCode() == ((l3) obj).hashCode() : super.equals(obj);
    }

    public int hashCode() {
        int iHashCode = super.hashCode();
        String str = this.f426038c;
        if (!x8.K0(str)) {
            iHashCode += str.hashCode();
        }
        int i16 = iHashCode + this.f426039d + this.f426037b + this.f426036a;
        Object obj = this.f426040e;
        return obj != null ? i16 + obj.hashCode() : i16;
    }

    public l3(String str, int i16, Object obj) {
        this.f426038c = str;
        this.f426040e = obj;
        this.f426039d = i16;
    }
}
