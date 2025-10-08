package s;

import android.text.TextUtils;

/* loaded from: classes11.dex */
public final class n implements l.l {

    /* renamed from: b, reason: collision with root package name */
    public final String f351256b;

    /* renamed from: c, reason: collision with root package name */
    public final String f351257c;

    /* renamed from: d, reason: collision with root package name */
    public final String f351258d;

    public n(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("bizId".concat(" can not be empty"));
        }
        this.f351256b = str;
        this.f351257c = str2;
        this.f351258d = str3;
    }

    public String toString() {
        return "LookupExtra{bizId='" + this.f351256b + "', bizKey='" + this.f351257c + "', token='" + this.f351258d + "'}";
    }
}
