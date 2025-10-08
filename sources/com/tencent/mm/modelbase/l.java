package com.tencent.mm.modelbase;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class l {

    /* renamed from: a */
    public com.tencent.mm.protobuf.f f66574a;

    /* renamed from: b */
    public com.tencent.mm.protobuf.f f66575b;

    /* renamed from: c */
    public String f66576c;

    /* renamed from: d */
    public int f66577d;

    /* renamed from: m */
    public boolean f66586m;

    /* renamed from: e */
    public int f66578e = 0;

    /* renamed from: f */
    public int f66579f = 0;

    /* renamed from: g */
    public boolean f66580g = true;

    /* renamed from: h */
    public int f66581h = 0;

    /* renamed from: i */
    public int f66582i = 0;

    /* renamed from: j */
    public boolean f66583j = false;

    /* renamed from: k */
    public int f66584k = 0;

    /* renamed from: l */
    public int f66585l = 0;

    /* renamed from: n */
    public byte[] f66587n = null;

    /* renamed from: o */
    public int f66588o = 0;

    /* renamed from: p */
    public boolean f66589p = false;

    public o a() {
        int i16;
        int i17;
        int i18;
        if (this.f66574a == null || this.f66575b == null || x8.K0(this.f66576c) || (i16 = this.f66577d) <= 0 || (i17 = this.f66578e) == Integer.MIN_VALUE || (i18 = this.f66579f) == Integer.MIN_VALUE) {
            Object[] objArr = new Object[6];
            objArr[0] = Boolean.valueOf(this.f66574a == null);
            objArr[1] = Boolean.valueOf(this.f66575b == null);
            objArr[2] = Boolean.valueOf(x8.K0(this.f66576c));
            objArr[3] = Boolean.valueOf(this.f66577d <= 0);
            objArr[4] = Boolean.valueOf(this.f66578e == Integer.MIN_VALUE);
            objArr[5] = Boolean.valueOf(this.f66579f == Integer.MIN_VALUE);
            throw new IllegalArgumentException(String.format("%s %s %s %s %s %s", objArr));
        }
        o oVar = new o(this.f66574a, this.f66575b, this.f66576c, i16, i17, i18, this.f66580g, this.f66582i, this.f66581h, this.f66583j, this.f66584k, this.f66586m, null);
        int i19 = this.f66585l;
        if (i19 != 0) {
            oVar.f66629j = i19 | oVar.f66629j;
            oVar.f66630k = this.f66587n;
        }
        int i26 = this.f66588o;
        if (i26 != 0) {
            oVar.setNewDNSBusinessType(i26);
        }
        if (this.f66589p) {
            oVar.setBindCellular(true);
        }
        return oVar;
    }

    public final void b(com.tencent.mm.protobuf.f fVar) {
        this.f66574a = fVar;
    }

    public final void c(com.tencent.mm.protobuf.f fVar) {
        this.f66575b = fVar;
    }
}
