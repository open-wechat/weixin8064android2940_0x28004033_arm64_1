package com.tencent.mm.xcompat.recyclerview.widget;

/* loaded from: classes15.dex */
public class g2 {

    /* renamed from: a, reason: collision with root package name */
    public int f201156a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f201157b;

    /* renamed from: c, reason: collision with root package name */
    public int f201158c;

    /* renamed from: d, reason: collision with root package name */
    public int f201159d;

    /* renamed from: e, reason: collision with root package name */
    public int f201160e;

    public boolean a() {
        int i16 = this.f201156a;
        int i17 = 2;
        if ((i16 & 7) != 0) {
            int i18 = this.f201159d;
            int i19 = this.f201157b;
            if ((((i18 > i19 ? 1 : i18 == i19 ? 2 : 4) << 0) & i16) == 0) {
                return false;
            }
        }
        if ((i16 & 112) != 0) {
            int i26 = this.f201159d;
            int i27 = this.f201158c;
            if ((((i26 > i27 ? 1 : i26 == i27 ? 2 : 4) << 4) & i16) == 0) {
                return false;
            }
        }
        if ((i16 & 1792) != 0) {
            int i28 = this.f201160e;
            int i29 = this.f201157b;
            if ((((i28 > i29 ? 1 : i28 == i29 ? 2 : 4) << 8) & i16) == 0) {
                return false;
            }
        }
        if ((i16 & 28672) != 0) {
            int i36 = this.f201160e;
            int i37 = this.f201158c;
            if (i36 > i37) {
                i17 = 1;
            } else if (i36 != i37) {
                i17 = 4;
            }
            if ((i16 & (i17 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}
