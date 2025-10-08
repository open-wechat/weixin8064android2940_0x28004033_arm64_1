package l;

import android.text.TextUtils;

/* loaded from: classes11.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f294780a;

    /* renamed from: b, reason: collision with root package name */
    public final int f294781b;

    public e(String str, int i16) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("channel".concat(" can not be empty"));
        }
        if ((1 == i16 || 2 == i16 || 3 == i16) ? false : true) {
            throw new IllegalArgumentException("family".concat(" is invalid"));
        }
        this.f294780a = str;
        this.f294781b = i16;
    }

    public String toString() {
        return this.f294780a + "Dns(" + this.f294781b + ")";
    }
}
