package com.tencent.xweb;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class q0 {

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f204508f = Pattern.compile("(?:(http|https|file)\\:\\/\\/)?(?:([-A-Za-z0-9$_.+!*'(),;?&=]+(?:\\:[-A-Za-z0-9$_.+!*'(),;?&=]+)?)@)?([a-zA-Z0-9\u00a0-\ud7ff\uf900-\ufdcf\ufdf0-\uffef%_-][a-zA-Z0-9\u00a0-\ud7ff\uf900-\ufdcf\ufdf0-\uffef%_\\.-]*|\\[[0-9a-fA-F:\\.]+\\])?(?:\\:([0-9]*))?(\\/?[^#]*)?.*", 2);

    /* renamed from: a, reason: collision with root package name */
    public final String f204509a;

    /* renamed from: b, reason: collision with root package name */
    public final String f204510b;

    /* renamed from: c, reason: collision with root package name */
    public final int f204511c;

    /* renamed from: d, reason: collision with root package name */
    public final String f204512d;

    /* renamed from: e, reason: collision with root package name */
    public final String f204513e;

    public q0(String str) {
        str.getClass();
        this.f204509a = "";
        this.f204510b = "";
        this.f204511c = -1;
        this.f204512d = "/";
        this.f204513e = "";
        Matcher matcher = f204508f.matcher(str);
        if (!matcher.matches()) {
            throw new p0("Bad address");
        }
        String strGroup = matcher.group(1);
        if (strGroup != null) {
            this.f204509a = strGroup.toLowerCase(Locale.ROOT);
        }
        String strGroup2 = matcher.group(2);
        if (strGroup2 != null) {
            this.f204513e = strGroup2;
        }
        String strGroup3 = matcher.group(3);
        if (strGroup3 != null) {
            this.f204510b = strGroup3;
        }
        String strGroup4 = matcher.group(4);
        if (strGroup4 != null && strGroup4.length() > 0) {
            try {
                this.f204511c = Integer.parseInt(strGroup4);
            } catch (NumberFormatException unused) {
                throw new p0("Bad port");
            }
        }
        String strGroup5 = matcher.group(5);
        if (strGroup5 != null && strGroup5.length() > 0) {
            if (strGroup5.charAt(0) == '/') {
                this.f204512d = strGroup5;
            } else {
                this.f204512d = "/".concat(strGroup5);
            }
        }
        if (this.f204511c == 443 && this.f204509a.equals("")) {
            this.f204509a = "https";
        } else if (this.f204511c == -1) {
            if (this.f204509a.equals("https")) {
                this.f204511c = com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1.CTRL_INDEX;
            } else {
                this.f204511c = 80;
            }
        }
        if (this.f204509a.equals("")) {
            this.f204509a = "http";
        }
    }

    public String toString() {
        String str;
        String str2 = this.f204509a;
        String str3 = "";
        int i16 = this.f204511c;
        if ((i16 == 443 || !str2.equals("https")) && (i16 == 80 || !str2.equals("http"))) {
            str = "";
        } else {
            str = ":" + i16;
        }
        String str4 = this.f204513e;
        if (str4.length() > 0) {
            str3 = str4 + "@";
        }
        return str2 + "://" + str3 + this.f204510b + str + this.f204512d;
    }
}
