package com.tencent.mm.plugin.appbrand.jsapi.contact;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f75777a;

    /* renamed from: b, reason: collision with root package name */
    public final String f75778b;

    /* renamed from: c, reason: collision with root package name */
    public final String f75779c;

    /* renamed from: d, reason: collision with root package name */
    public final String f75780d;

    /* renamed from: e, reason: collision with root package name */
    public final String f75781e;

    public a(String str, String str2, String str3, String str4, String str5) {
        boolean z16 = x8.f182599a;
        this.f75777a = str == null ? "" : str;
        this.f75778b = str2 == null ? "" : str2;
        this.f75779c = str3 == null ? "" : str3;
        this.f75780d = str4 == null ? "" : str4;
        this.f75781e = str5 == null ? "" : str5;
    }

    public String a() {
        String str = this.f75777a;
        boolean zA0 = x8.A0(str);
        String str2 = this.f75781e;
        String str3 = this.f75780d;
        String str4 = this.f75779c;
        String str5 = this.f75778b;
        if (zA0 || x8.A0(str5) || x8.A0(str4) || x8.A0(str3) || x8.A0(str2)) {
            StringBuilder sb6 = new StringBuilder();
            if (str.length() > 0) {
                sb6.append(str);
            }
            if (str5.length() > 0) {
                sb6.append(str5);
            }
            if (str4.length() > 0) {
                sb6.append(str4);
            }
            if (str3.length() > 0) {
                sb6.append(str3);
            }
            if (str2.length() > 0) {
                sb6.append(" ");
                sb6.append(str2);
            }
            return sb6.toString();
        }
        StringBuilder sb7 = new StringBuilder();
        if (str3.length() > 0) {
            sb7.append(str3);
            sb7.append(" ");
        }
        if (str4.length() > 0) {
            sb7.append(str4.concat(" "));
        }
        if (str5.length() > 0) {
            sb7.append(str5.concat(" "));
        }
        if (str.length() > 0) {
            sb7.append(str);
        }
        if (str2.length() > 0) {
            sb7.append(" ");
            sb7.append(str2);
        }
        return sb7.toString();
    }
}
