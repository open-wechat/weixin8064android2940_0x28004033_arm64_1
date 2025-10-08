package com.tencent.mm.ui.chatting.adapter;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    public long f186764a;

    /* renamed from: b, reason: collision with root package name */
    public final int f186765b;

    /* renamed from: c, reason: collision with root package name */
    public String f186766c;

    /* renamed from: d, reason: collision with root package name */
    public long f186767d;

    /* renamed from: e, reason: collision with root package name */
    public final String f186768e;

    /* renamed from: f, reason: collision with root package name */
    public String f186769f;

    /* renamed from: g, reason: collision with root package name */
    public final String f186770g;

    /* renamed from: h, reason: collision with root package name */
    public final String f186771h;

    /* renamed from: i, reason: collision with root package name */
    public final Pattern f186772i = Pattern.compile("[._a-zA-Z0-9]+");

    public f0() {
    }

    public int a() {
        return this.f186765b;
    }

    public boolean b(String str) {
        for (char c16 : str.toCharArray()) {
            if (c16 >= '\u4e00' && c16 <= '\u9fbb') {
                return true;
            }
        }
        return false;
    }

    public boolean c(String str, String str2) {
        boolean zStartsWith = false;
        if (!x8.K0(str2)) {
            Matcher matcher = this.f186772i.matcher(str2);
            while (matcher.find()) {
                String strGroup = matcher.group();
                zStartsWith = strGroup.startsWith(str);
                m2.j("MicroMsg.MediaHistoryListAdapter", "[isContains] search:%s group:%s", str, strGroup);
                if (zStartsWith) {
                    break;
                }
            }
        }
        return zStartsWith;
    }

    public boolean d(String str) {
        boolean zB = b(str);
        String str2 = this.f186770g;
        String str3 = this.f186771h;
        if (zB) {
            if (!x8.K0(this.f186766c) && this.f186766c.toLowerCase().contains(str)) {
                return true;
            }
            if (!x8.K0(this.f186769f) && this.f186769f.toLowerCase().contains(str)) {
                return true;
            }
            if (x8.K0(str3) || !str3.toLowerCase().contains(str)) {
                return !x8.K0(str2) && str2.toLowerCase().contains(str);
            }
            return true;
        }
        if (!x8.K0(this.f186766c) && c(str, this.f186766c.toLowerCase())) {
            return true;
        }
        if (!x8.K0(this.f186769f) && c(str, this.f186769f.toLowerCase())) {
            return true;
        }
        if (x8.K0(str3) || !c(str, str3.toLowerCase())) {
            return !x8.K0(str2) && c(str, str2.toLowerCase());
        }
        return true;
    }

    public boolean equals(Object obj) {
        return (obj == null || !(obj instanceof f0)) ? super.equals(obj) : this.f186767d == ((f0) obj).f186767d;
    }

    public f0(long j16, int i16, String str, long j17, String str2, String str3, String str4, String str5) {
        this.f186764a = j16;
        this.f186765b = i16;
        this.f186766c = str;
        this.f186767d = j17;
        this.f186768e = str2;
        this.f186769f = str3;
        this.f186770g = str4;
        this.f186771h = str5;
    }
}
