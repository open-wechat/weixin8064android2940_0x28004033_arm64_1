package com.tencent.mm.vfs;

import android.net.Uri;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class z7 implements Comparable {

    /* renamed from: i, reason: collision with root package name */
    public static final z7 f199962i = new z7(null, null, null, null, null);

    /* renamed from: d, reason: collision with root package name */
    public final String f199963d;

    /* renamed from: e, reason: collision with root package name */
    public final String f199964e;

    /* renamed from: f, reason: collision with root package name */
    public final String f199965f;

    /* renamed from: g, reason: collision with root package name */
    public final String f199966g;

    /* renamed from: h, reason: collision with root package name */
    public final String f199967h;

    public z7(String str, String str2, String str3, String str4, String str5) {
        this.f199963d = str;
        this.f199964e = str2;
        if ((str != null || str2 != null) && str3 != null && !str3.isEmpty() && str3.charAt(0) != '/') {
            str3 = "/".concat(str3);
        }
        this.f199965f = str3;
        this.f199966g = str4;
        this.f199967h = str5;
    }

    public static z7 a(String str) {
        String strSubstring;
        String str2;
        String str3;
        int iIndexOf;
        if (str.isEmpty() || str.charAt(0) == '/' || (iIndexOf = str.indexOf(58)) < 0) {
            strSubstring = str;
            str2 = null;
            str3 = null;
        } else {
            String strSubstring2 = str.substring(0, iIndexOf);
            int length = str.length();
            int i16 = iIndexOf + 2;
            if (length > i16 && str.charAt(iIndexOf + 1) == '/' && str.charAt(i16) == '/') {
                int i17 = iIndexOf + 3;
                int i18 = i17;
                while (i18 < length) {
                    char cCharAt = str.charAt(i18);
                    if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?') {
                        break;
                    }
                    i18++;
                }
                String strSubstring3 = str.substring(i17, i18);
                strSubstring = i18 < length ? str.substring(i18 + 1) : null;
                str2 = strSubstring2;
                str3 = strSubstring3;
            } else {
                strSubstring = str.substring(iIndexOf + 1);
                str2 = strSubstring2;
                str3 = null;
            }
        }
        return new z7(str2, str3, strSubstring, null, null);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return toString().compareTo(((z7) obj).toString());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof z7)) {
            return false;
        }
        z7 z7Var = (z7) obj;
        return e8.e(this.f199963d, z7Var.f199963d) && e8.e(this.f199964e, z7Var.f199964e) && e8.e(this.f199965f, z7Var.f199965f) && e8.e(this.f199966g, z7Var.f199966g) && e8.e(this.f199967h, z7Var.f199967h);
    }

    public Uri h() {
        return new Uri.Builder().scheme(this.f199963d).authority(this.f199964e).path(this.f199965f).query(this.f199966g).fragment(this.f199967h).build();
    }

    public int hashCode() {
        return Arrays.hashCode(new String[]{this.f199963d, this.f199964e, this.f199965f, this.f199966g, this.f199967h});
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        String str = this.f199963d;
        if (str != null && !str.isEmpty()) {
            sb6.append(str);
            sb6.append(':');
        }
        String str2 = this.f199964e;
        if (str2 != null && !str2.isEmpty()) {
            sb6.append("//");
            sb6.append(str2);
        }
        String str3 = this.f199965f;
        if (str3 != null) {
            sb6.append(str3);
        }
        return sb6.toString();
    }

    public z7(Uri uri) {
        this.f199963d = uri.getScheme();
        this.f199964e = uri.getAuthority();
        this.f199965f = uri.getPath();
        this.f199966g = uri.getQuery();
        this.f199967h = uri.getFragment();
    }
}
