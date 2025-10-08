package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class w2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f149751a;

    /* renamed from: b, reason: collision with root package name */
    public final String f149752b;

    /* renamed from: c, reason: collision with root package name */
    public final String f149753c;

    public w2(String str, String str2, String str3) {
        this.f149751a = str == null ? "" : str;
        this.f149752b = str2 == null ? "" : str2;
        this.f149753c = str3 == null ? "" : str3;
    }

    public String a() {
        StringBuilder sb6 = new StringBuilder();
        String str = this.f149751a;
        boolean zA0 = x8.A0(str);
        String str2 = this.f149752b;
        String str3 = this.f149753c;
        if (zA0 || x8.A0(str2) || x8.A0(str3)) {
            if (str3.trim().length() > 0) {
                sb6.append(str3);
            }
            if (str2.trim().length() > 0) {
                sb6.append(str2);
            }
            if (str.trim().length() > 0) {
                sb6.append(str);
            }
        } else {
            if (str.trim().length() > 0) {
                sb6.append(str);
            }
            if (str2.trim().length() > 0) {
                sb6.append(" ");
                sb6.append(str2);
            }
            if (str3.trim().length() > 0) {
                sb6.append(" ");
                sb6.append(str3);
            }
        }
        return sb6.toString();
    }
}
