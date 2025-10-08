package com.tencent.mm.plugin.lite;

import java.util.HashSet;

/* loaded from: classes12.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f135527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f135528e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f135529f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f135530g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s f135531h;

    public q(s sVar, long j16, int i16, String str, String str2) {
        this.f135531h = sVar;
        this.f135527d = j16;
        this.f135528e = i16;
        this.f135529f = str;
        this.f135530g = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = String.format("%d_%d", Long.valueOf(this.f135527d), Integer.valueOf(this.f135528e));
        s sVar = this.f135531h;
        ((HashSet) sVar.f135533a).add(str);
        if (sVar.f135536d.onDispatch(this.f135527d, this.f135529f, s.a(this.f135530g), this.f135528e)) {
            ((HashSet) sVar.f135533a).remove(str);
        } else if (((HashSet) sVar.f135533a).contains(str)) {
            ((HashSet) sVar.f135533a).remove(str);
            LiteAppCenter.storeSendResult(sVar.f135535c, this.f135527d, this.f135528e, "json", "null");
        }
    }
}
