package com.tencent.mm.plugin.ipcall.ui;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public String f134266a;

    /* renamed from: b, reason: collision with root package name */
    public String f134267b;

    /* renamed from: c, reason: collision with root package name */
    public int f134268c;

    /* renamed from: d, reason: collision with root package name */
    public String f134269d;

    public a(String str, String str2, int i16, String str3) {
        this.f134266a = str;
        this.f134267b = str2;
        this.f134268c = i16;
        this.f134269d = str3;
    }

    public int a() {
        if (this.f134268c == 0) {
            return 0;
        }
        String[] strArr = IPCallCountryCodeScrollbar.f134096r;
        for (int i16 = 0; i16 < 26; i16++) {
            if (strArr[i16].equals(String.valueOf((char) this.f134268c))) {
                return this.f134268c;
            }
        }
        return "#".charAt(0);
    }
}
