package com.tencent.mm.booter;

import java.util.LinkedHashMap;

/* loaded from: classes7.dex */
public final class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f60400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f60401e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f60402f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f60403g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f60404h;

    public c1(LinkedHashMap linkedHashMap, String str, long j16, long j17, long j18) {
        this.f60400d = linkedHashMap;
        this.f60401e = str;
        this.f60402f = j16;
        this.f60403g = j17;
        this.f60404h = j18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String[] strArr = new String[4];
        strArr[0] = this.f60401e;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f60402f);
        sb6.append('-');
        sb6.append(this.f60403g);
        strArr[1] = sb6.toString();
        strArr[2] = String.valueOf(this.f60404h);
        t2 t2Var = t2.f60664a;
        strArr[3] = ((Boolean) ((oh5.n) t2.f60665b).getValue()).booleanValue() ? "1" : "0";
        zn.a.a(1, "notifyDisorder", null, this.f60400d, strArr);
    }
}
