package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public me4.l0 f170227a;

    /* renamed from: b, reason: collision with root package name */
    public String f170228b;

    /* renamed from: c, reason: collision with root package name */
    public double f170229c;

    /* renamed from: d, reason: collision with root package name */
    public String f170230d;

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f170227a != null) {
            stringBuffer.append("|faovrComposeId: " + this.f170227a.f304569d);
        }
        stringBuffer.append("|bankName: " + this.f170228b);
        stringBuffer.append("|bankFavorAmount: " + this.f170229c);
        stringBuffer.append("|bankType: " + this.f170230d);
        return stringBuffer.toString();
    }
}
