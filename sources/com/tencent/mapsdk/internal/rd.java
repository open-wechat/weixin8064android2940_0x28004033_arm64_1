package com.tencent.mapsdk.internal;

/* loaded from: classes11.dex */
public final class rd extends lu {

    /* renamed from: a, reason: collision with root package name */
    private re f32577a;

    public rd(re reVar) {
        this.f32577a = reVar;
    }

    @Override // com.tencent.mapsdk.internal.lu
    public final byte[] f(String str) {
        re reVar;
        if (hr.a(str) || !str.startsWith(re.f32578a) || (reVar = this.f32577a) == null) {
            return null;
        }
        return reVar.a(str);
    }
}
