package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.kr2;

/* loaded from: classes9.dex */
public final class o3 {

    /* renamed from: a */
    public final ra f99958a;

    /* renamed from: b */
    public final String f99959b;

    /* renamed from: c */
    public int f99960c;

    /* renamed from: d */
    public final boolean f99961d;

    /* renamed from: e */
    public a5 f99962e;

    /* renamed from: f */
    public d5 f99963f;

    public o3(ra redDotCtrInfo, String dicPath, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(redDotCtrInfo, "redDotCtrInfo");
        kotlin.jvm.internal.o.g(dicPath, "dicPath");
        this.f99958a = redDotCtrInfo;
        this.f99959b = dicPath;
        this.f99960c = i16;
        this.f99961d = z16;
        this.f99962e = a5.f99569e;
        this.f99963f = d5.f99650e;
    }

    public final String a() {
        ra raVar = this.f99958a;
        String str = this.f99959b;
        kr2 kr2VarP0 = raVar.P0(str);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(" (ignoreLimit=");
        boolean z16 = false;
        if (kr2VarP0 != null && kr2VarP0.f403384s == 1) {
            z16 = true;
        }
        sb6.append(z16);
        sb6.append(",businessType=");
        sb6.append(raVar.field_businessType);
        sb6.append(",expose=");
        sb6.append(this.f99960c);
        sb6.append(",time=");
        sb6.append(raVar.field_time);
        sb6.append(",is_exempt=");
        sb6.append(kr2VarP0 != null ? Boolean.valueOf(kr2VarP0.I) : null);
        sb6.append(",win_type=");
        sb6.append(this.f99962e);
        sb6.append(",sub=");
        sb6.append(this.f99963f);
        sb6.append(')');
        return sb6.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3)) {
            return false;
        }
        o3 o3Var = (o3) obj;
        return kotlin.jvm.internal.o.b(this.f99958a, o3Var.f99958a) && kotlin.jvm.internal.o.b(this.f99959b, o3Var.f99959b) && this.f99960c == o3Var.f99960c && this.f99961d == o3Var.f99961d;
    }

    public int hashCode() {
        return (((((this.f99958a.hashCode() * 31) + this.f99959b.hashCode()) * 31) + Integer.hashCode(this.f99960c)) * 31) + Boolean.hashCode(this.f99961d);
    }

    public String toString() {
        return "LocalRedDotCollectWrapper(redDotCtrInfo=" + this.f99958a + ", dicPath=" + this.f99959b + ", exposeCnt=" + this.f99960c + ", ban=" + this.f99961d + ')';
    }
}
