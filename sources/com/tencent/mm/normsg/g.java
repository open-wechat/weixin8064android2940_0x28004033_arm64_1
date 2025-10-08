package com.tencent.mm.normsg;

import android.text.TextUtils;

/* loaded from: classes6.dex */
public class g {

    /* renamed from: aa, reason: collision with root package name */
    private int f68070aa;

    /* renamed from: ab, reason: collision with root package name */
    private String f68071ab;

    /* renamed from: ac, reason: collision with root package name */
    private long f68072ac;

    /* renamed from: ad, reason: collision with root package name */
    private String f68073ad;

    public g(int i16, String str, long j16) {
        this.f68070aa = 0;
        this.f68071ab = "";
        this.f68072ac = 0L;
        this.f68073ad = "";
        if (i16 >= 0) {
            this.f68070aa = i16;
        }
        if (!TextUtils.isEmpty(str)) {
            this.f68071ab = str;
        }
        if (j16 >= 0) {
            this.f68072ac = j16;
        }
        if (TextUtils.isEmpty("")) {
            return;
        }
        this.f68073ad = "";
    }
}
