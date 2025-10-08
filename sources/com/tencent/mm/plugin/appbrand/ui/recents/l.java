package com.tencent.mm.plugin.appbrand.ui.recents;

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final String f84880a;

    /* renamed from: b, reason: collision with root package name */
    public final String f84881b;

    /* renamed from: c, reason: collision with root package name */
    public final k f84882c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicInteger f84883d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f84884e;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f84885f;

    public l(String str, String str2, k kVar) {
        AtomicInteger atomicInteger = new AtomicInteger();
        this.f84883d = atomicInteger;
        this.f84884e = null;
        this.f84885f = null;
        this.f84880a = str;
        this.f84881b = str2;
        this.f84882c = kVar;
        if (!TextUtils.isEmpty(str)) {
            atomicInteger.incrementAndGet();
        }
        if (!TextUtils.isEmpty(str2)) {
            atomicInteger.incrementAndGet();
        }
        if (atomicInteger.get() != 0 || kVar == null) {
            return;
        }
        ((h) kVar).a(null, null);
    }

    public void a() {
        k kVar;
        if (this.f84883d.decrementAndGet() != 0 || (kVar = this.f84882c) == null) {
            return;
        }
        ((h) kVar).a(this.f84884e, this.f84885f);
    }
}
