package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.modelmulti.SourceImgInfo;

/* loaded from: classes3.dex */
public final class u2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f189375a;

    /* renamed from: b, reason: collision with root package name */
    public final String f189376b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f189377c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f189378d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f189379e;

    /* renamed from: f, reason: collision with root package name */
    public final String f189380f;

    /* renamed from: g, reason: collision with root package name */
    public final SourceImgInfo f189381g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f189382h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f189383i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f189384j;

    public u2(int i16, String str, boolean z16, boolean z17, boolean z18, String str2, SourceImgInfo sourceImgInfo, boolean z19, Integer num, boolean z26) {
        this.f189375a = i16;
        this.f189376b = str;
        this.f189377c = z16;
        this.f189378d = z17;
        this.f189379e = z18;
        this.f189380f = str2;
        this.f189381g = sourceImgInfo;
        this.f189382h = z19;
        this.f189383i = num;
        this.f189384j = z26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u2)) {
            return false;
        }
        u2 u2Var = (u2) obj;
        return this.f189375a == u2Var.f189375a && kotlin.jvm.internal.o.b(this.f189376b, u2Var.f189376b) && this.f189377c == u2Var.f189377c && this.f189378d == u2Var.f189378d && this.f189379e == u2Var.f189379e && kotlin.jvm.internal.o.b(this.f189380f, u2Var.f189380f) && kotlin.jvm.internal.o.b(this.f189381g, u2Var.f189381g) && this.f189382h == u2Var.f189382h && kotlin.jvm.internal.o.b(this.f189383i, u2Var.f189383i) && this.f189384j == u2Var.f189384j;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f189375a) * 31;
        String str = this.f189376b;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f189377c)) * 31) + Boolean.hashCode(this.f189378d)) * 31) + Boolean.hashCode(this.f189379e)) * 31;
        String str2 = this.f189380f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SourceImgInfo sourceImgInfo = this.f189381g;
        int iHashCode4 = (((iHashCode3 + (sourceImgInfo == null ? 0 : sourceImgInfo.hashCode())) * 31) + Boolean.hashCode(this.f189382h)) * 31;
        Integer num = this.f189383i;
        return ((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.f189384j);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("ImageGalleryOPLayerViewConfig(position=");
        sb6.append(this.f189375a);
        sb6.append(", hdLeghtStr=");
        sb6.append(this.f189376b);
        sb6.append(", isVideo=");
        sb6.append(this.f189377c);
        sb6.append(", showJumpMiniProgram=");
        sb6.append(this.f189378d);
        sb6.append(", showReadOrigin=");
        sb6.append(this.f189379e);
        sb6.append(", launchAppBrandBtnDesc=");
        sb6.append(this.f189380f);
        sb6.append(", showImageLink=");
        sb6.append(this.f189381g != null);
        sb6.append(", originMediaShow=");
        sb6.append(this.f189382h);
        sb6.append(", originMediaProgress=");
        sb6.append(this.f189383i);
        sb6.append(", disabledOpLayer=");
        sb6.append(this.f189384j);
        sb6.append(')');
        return sb6.toString();
    }
}
