package com.tencent.mm.plugin.setting.ui.setting;

import java.util.List;

/* loaded from: classes5.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f151756a;

    /* renamed from: b, reason: collision with root package name */
    public final int f151757b;

    /* renamed from: c, reason: collision with root package name */
    public final int f151758c;

    /* renamed from: d, reason: collision with root package name */
    public final int f151759d;

    /* renamed from: e, reason: collision with root package name */
    public int f151760e;

    /* renamed from: f, reason: collision with root package name */
    public List f151761f;

    /* renamed from: g, reason: collision with root package name */
    public final String f151762g;

    /* renamed from: h, reason: collision with root package name */
    public final int f151763h;

    /* renamed from: i, reason: collision with root package name */
    public final int f151764i;

    public l(int i16, int i17, int i18, int i19, int i26, List list, String qrUrl, int i27, int i28, int i29, kotlin.jvm.internal.i iVar) {
        i19 = (i29 & 8) != 0 ? 0 : i19;
        i26 = (i29 & 16) != 0 ? 0 : i26;
        list = (i29 & 32) != 0 ? null : list;
        qrUrl = (i29 & 64) != 0 ? "" : qrUrl;
        i27 = (i29 & 128) != 0 ? 0 : i27;
        i28 = (i29 & 256) != 0 ? 0 : i28;
        kotlin.jvm.internal.o.g(qrUrl, "qrUrl");
        this.f151756a = i16;
        this.f151757b = i17;
        this.f151758c = i18;
        this.f151759d = i19;
        this.f151760e = i26;
        this.f151761f = list;
        this.f151762g = qrUrl;
        this.f151763h = i27;
        this.f151764i = i28;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f151756a == lVar.f151756a && this.f151757b == lVar.f151757b && this.f151758c == lVar.f151758c && this.f151759d == lVar.f151759d && this.f151760e == lVar.f151760e && kotlin.jvm.internal.o.b(this.f151761f, lVar.f151761f) && kotlin.jvm.internal.o.b(this.f151762g, lVar.f151762g) && this.f151763h == lVar.f151763h && this.f151764i == lVar.f151764i;
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.f151756a) * 31) + Integer.hashCode(this.f151757b)) * 31) + Integer.hashCode(this.f151758c)) * 31) + Integer.hashCode(this.f151759d)) * 31) + Integer.hashCode(this.f151760e)) * 31;
        List list = this.f151761f;
        return ((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.f151762g.hashCode()) * 31) + Integer.hashCode(this.f151763h)) * 31) + Integer.hashCode(this.f151764i);
    }

    public String toString() {
        return "QRInfo(sortIndex=" + this.f151756a + ", qrcodeStyle=" + this.f151757b + ", bgType=" + this.f151758c + ", bgResource=" + this.f151759d + ", bgDominatorColorSize=" + this.f151760e + ", bgDominators=" + this.f151761f + ", qrUrl=" + this.f151762g + ", gradientCodeColor1=" + this.f151763h + ", gradientCodeColor2=" + this.f151764i + ')';
    }
}
