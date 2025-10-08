package com.tencent.mm.normsg;

import android.text.TextUtils;

/* loaded from: classes9.dex */
public class d {

    /* renamed from: ca, reason: collision with root package name */
    private String f68060ca;

    /* renamed from: cb, reason: collision with root package name */
    private boolean f68061cb;

    /* renamed from: cc, reason: collision with root package name */
    private long f68062cc;

    public d(String str, boolean z16, long j16) {
        this.f68060ca = "";
        this.f68061cb = true;
        this.f68062cc = 0L;
        if (!TextUtils.isEmpty(str)) {
            this.f68060ca = str;
        }
        this.f68061cb = z16;
        this.f68062cc = j16;
    }
}
