package com.tencent.mm.pluginsdk.ui.tools;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class k8 {

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f181304f = Pattern.compile("(?:(http|https|file)\\:\\/\\/)?(?:([-A-Za-z0-9$_.+!*'(),;?&=]+(?:\\:[-A-Za-z0-9$_.+!*'(),;?&=]+)?)@)?([a-zA-Z0-9\u00a0-\ud7ff\uf900-\ufdcf\ufdf0-\uffef%_-][a-zA-Z0-9\u00a0-\ud7ff\uf900-\ufdcf\ufdf0-\uffef%_\\.-]*|\\[[0-9a-fA-F:\\.]+\\])?(?:\\:([0-9]*))?(\\/?[^#]*)?.*", 2);

    /* renamed from: a, reason: collision with root package name */
    public final String f181305a;

    /* renamed from: b, reason: collision with root package name */
    public final String f181306b;

    /* renamed from: c, reason: collision with root package name */
    public final int f181307c;

    /* renamed from: d, reason: collision with root package name */
    public final String f181308d;

    /* renamed from: e, reason: collision with root package name */
    public final String f181309e;

    public k8(String str) throws Exception {
        str.getClass();
        this.f181305a = "";
        this.f181306b = "";
        this.f181307c = -1;
        this.f181308d = "/";
        this.f181309e = "";
        Matcher matcher = f181304f.matcher(str);
        if (!matcher.matches()) {
            throw new Exception("Bad address");
        }
        String strGroup = matcher.group(1);
        if (strGroup != null) {
            this.f181305a = strGroup.toLowerCase();
        }
        String strGroup2 = matcher.group(2);
        if (strGroup2 != null) {
            this.f181309e = strGroup2;
        }
        String strGroup3 = matcher.group(3);
        if (strGroup3 != null) {
            this.f181306b = strGroup3;
        }
        String strGroup4 = matcher.group(4);
        if (strGroup4 != null && strGroup4.length() > 0) {
            try {
                this.f181307c = com.tencent.mm.sdk.platformtools.x8.O(strGroup4, -1);
            } catch (NumberFormatException unused) {
                throw new Exception("Bad port");
            }
        }
        String strGroup5 = matcher.group(5);
        if (strGroup5 != null && strGroup5.length() > 0) {
            if (strGroup5.charAt(0) == '/') {
                this.f181308d = strGroup5;
            } else {
                this.f181308d = "/".concat(strGroup5);
            }
        }
        if (this.f181307c == 443 && this.f181305a.equals("")) {
            this.f181305a = "https";
        } else if (this.f181307c == -1) {
            if (this.f181305a.equals("https")) {
                this.f181307c = com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1.CTRL_INDEX;
            } else {
                this.f181307c = 80;
            }
        }
        if (this.f181305a.equals("")) {
            this.f181305a = "http";
        }
    }

    public String toString() {
        String str;
        String str2 = this.f181305a;
        String str3 = "";
        int i16 = this.f181307c;
        if ((i16 == 443 || !str2.equals("https")) && (i16 == 80 || !str2.equals("http"))) {
            str = "";
        } else {
            str = ":" + Integer.toString(i16);
        }
        String str4 = this.f181309e;
        if (str4.length() > 0) {
            str3 = str4 + "@";
        }
        return str2 + "://" + str3 + this.f181306b + str + this.f181308d;
    }
}
