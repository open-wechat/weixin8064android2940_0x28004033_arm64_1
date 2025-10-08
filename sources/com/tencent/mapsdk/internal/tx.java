package com.tencent.mapsdk.internal;

import android.content.Context;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;

/* loaded from: classes11.dex */
public final class tx implements oq {

    /* renamed from: a, reason: collision with root package name */
    private Context f33674a;

    /* renamed from: b, reason: collision with root package name */
    private final mz f33675b;

    /* renamed from: c, reason: collision with root package name */
    private String f33676c;

    public tx(Context context, String str) {
        if (context == null) {
            this.f33675b = null;
            return;
        }
        Context applicationContext = context.getApplicationContext();
        this.f33674a = applicationContext;
        this.f33675b = mz.a(applicationContext, (TencentMapOptions) null);
        this.f33676c = str;
    }

    @Override // com.tencent.mapsdk.internal.oq
    public final String a() {
        mz mzVar = this.f33675b;
        if (mzVar != null) {
            return mzVar.d();
        }
        return null;
    }

    @Override // com.tencent.mapsdk.internal.oq
    public final String b() {
        mz mzVar = this.f33675b;
        if (mzVar == null) {
            return null;
        }
        kt.a(mzVar.f31909b);
        return mzVar.f31909b;
    }

    @Override // com.tencent.mapsdk.internal.oq
    public final String c() {
        mz mzVar = this.f33675b;
        if (mzVar != null) {
            return mzVar.a(this.f33676c);
        }
        return null;
    }

    @Override // com.tencent.mapsdk.internal.oq
    public final String d() {
        mz mzVar = this.f33675b;
        if (mzVar != null) {
            return mzVar.c(this.f33676c);
        }
        return null;
    }

    @Override // com.tencent.mapsdk.internal.oq
    public final String e() {
        mz mzVar = this.f33675b;
        if (mzVar != null) {
            return mzVar.b(this.f33676c);
        }
        return null;
    }

    @Override // com.tencent.mapsdk.internal.oq
    public final String f() {
        return null;
    }

    @Override // com.tencent.mapsdk.internal.oq
    public final String g() {
        return null;
    }

    @Override // com.tencent.mapsdk.internal.oq
    public final String h() {
        return null;
    }

    @Override // com.tencent.mapsdk.internal.oq
    public final String i() {
        mz mzVar = this.f33675b;
        if (mzVar == null) {
            return null;
        }
        kt.a(mzVar.f31910c);
        return mzVar.f31910c;
    }

    @Override // com.tencent.mapsdk.internal.oq
    public final String j() {
        return null;
    }
}
