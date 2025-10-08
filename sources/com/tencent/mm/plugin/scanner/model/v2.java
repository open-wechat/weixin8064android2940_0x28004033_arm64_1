package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class v2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f149725a;

    /* renamed from: b, reason: collision with root package name */
    public final String f149726b;

    /* renamed from: c, reason: collision with root package name */
    public final String f149727c;

    /* renamed from: d, reason: collision with root package name */
    public final String f149728d;

    /* renamed from: e, reason: collision with root package name */
    public final String f149729e;

    /* renamed from: f, reason: collision with root package name */
    public final String f149730f;

    /* renamed from: g, reason: collision with root package name */
    public final String f149731g;

    public v2(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f149725a = str == null ? "" : str;
        this.f149726b = str2 == null ? "" : str2;
        this.f149727c = str3 == null ? "" : str3;
        this.f149728d = str4 == null ? "" : str4;
        this.f149729e = str5 == null ? "" : str5;
        this.f149730f = str6 == null ? "" : str6;
        this.f149731g = str7 == null ? "" : str7;
    }

    public String a() {
        String str = this.f149725a;
        boolean zA0 = x8.A0(str);
        String str2 = this.f149730f;
        String str3 = this.f149726b;
        String str4 = this.f149727c;
        String str5 = this.f149728d;
        String str6 = this.f149729e;
        String str7 = this.f149731g;
        if (!zA0 && !x8.A0(str3) && !x8.A0(str4) && !x8.A0(str5) && !x8.A0(str6) && !x8.A0(str7)) {
            StringBuilder sb6 = new StringBuilder();
            if (str.length() > 0) {
                sb6.append(str);
                sb6.append("\n");
            }
            if (str3.length() > 0) {
                sb6.append(str3);
                sb6.append("\n");
            }
            if (str4.length() > 0) {
                sb6.append(str4);
                sb6.append("\n");
            }
            if (str5.length() > 0) {
                sb6.append(str5.concat(" "));
            }
            if (str6.length() > 0) {
                sb6.append(str6.concat(" "));
            }
            if (str2.length() > 0) {
                sb6.append(str2);
            }
            if (str5.length() > 0 || str6.length() > 0) {
                sb6.append("\n");
            }
            if (str7.length() > 0) {
                sb6.append(str7);
            }
            String string = sb6.toString();
            return string.endsWith("\n") ? string.substring(0, string.length() - 1) : string;
        }
        StringBuilder sb7 = new StringBuilder();
        if (str7.length() > 0) {
            sb7.append(str7);
            sb7.append("\n");
        }
        if (str6.length() > 0) {
            sb7.append(str6.concat(" "));
        }
        if (str5.length() > 0) {
            sb7.append(str5);
        }
        if (str6.length() > 0 || str5.length() > 0) {
            sb7.append("\n");
        }
        if (str4.length() > 0) {
            sb7.append(str4.concat(" "));
            sb7.append("\n");
        }
        if (str3.length() > 0) {
            sb7.append(str3);
            sb7.append("\n");
        }
        if (str.length() > 0) {
            sb7.append(str);
            sb7.append("\n");
        }
        if (str2.length() > 0) {
            sb7.append(str2);
        }
        String string2 = sb7.toString();
        return string2.endsWith("\n") ? string2.substring(0, string2.length() - 1) : string2;
    }
}
