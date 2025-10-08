package com.tencent.mapsdk.internal;

/* loaded from: classes15.dex */
public final class jg extends jl {

    /* renamed from: b, reason: collision with root package name */
    int f31420b;

    private jg(it itVar) {
        super(itVar);
    }

    private void a(int i16) {
        jh[] jhVarArr = this.f31454k;
        if (jhVarArr != null) {
            jh jhVar = jhVarArr[0];
            this.f31455l.remove(Integer.valueOf(jhVar.f31423a));
            this.f31455l.put(Integer.valueOf(i16), jhVar);
        }
        this.f31420b = i16;
    }

    private jg e(long j16) {
        super.b(j16);
        return this;
    }

    private int o() {
        return this.f31420b;
    }

    private it p() {
        return this.f31456m;
    }

    private jg q() {
        return (jg) super.clone();
    }

    @Override // com.tencent.mapsdk.internal.jl, com.tencent.mapsdk.internal.iw
    public final /* bridge */ /* synthetic */ iw b(long j16) {
        super.b(j16);
        return this;
    }

    @Override // com.tencent.mapsdk.internal.jl, com.tencent.mapsdk.internal.iw
    public final /* synthetic */ Object clone() {
        return (jg) super.clone();
    }

    @Override // com.tencent.mapsdk.internal.jl, com.tencent.mapsdk.internal.iw
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ iw clone() {
        return (jg) super.clone();
    }

    @Override // com.tencent.mapsdk.internal.jl
    public final String toString() {
        String str = "ObjectAnimator@" + Integer.toHexString(hashCode()) + ", target " + this.f31456m;
        if (this.f31454k != null) {
            for (int i16 = 0; i16 < this.f31454k.length; i16++) {
                str = str + "\n    " + this.f31454k[i16].toString();
            }
        }
        return str;
    }

    private jg(it itVar, int i16) {
        super(itVar);
        jh[] jhVarArr = this.f31454k;
        if (jhVarArr != null) {
            jh jhVar = jhVarArr[0];
            this.f31455l.remove(Integer.valueOf(jhVar.f31423a));
            this.f31455l.put(Integer.valueOf(i16), jhVar);
        }
        this.f31420b = i16;
    }

    public static jg a(it itVar, int... iArr) {
        jg jgVar = new jg(itVar, 0);
        jgVar.a(iArr);
        return jgVar;
    }

    public static jg a(it itVar, int i16, double... dArr) {
        jg jgVar = new jg(itVar, i16);
        jgVar.a(dArr);
        return jgVar;
    }

    public static jg a(it itVar, jk jkVar, Object[] objArr) {
        jg jgVar = new jg(itVar, 1);
        jgVar.a(objArr);
        jgVar.a((jk<?>) jkVar);
        return jgVar;
    }

    private static jg a(it itVar, jh... jhVarArr) {
        jg jgVar = new jg(itVar);
        jgVar.a(jhVarArr);
        return jgVar;
    }

    @Override // com.tencent.mapsdk.internal.jl
    public final void a(int... iArr) {
        jh[] jhVarArr = this.f31454k;
        if (jhVarArr == null || jhVarArr.length == 0) {
            a(jh.a(this.f31420b, iArr));
        } else {
            super.a(iArr);
        }
    }

    @Override // com.tencent.mapsdk.internal.jl
    public final void a(double... dArr) {
        jh[] jhVarArr = this.f31454k;
        if (jhVarArr == null || jhVarArr.length == 0) {
            a(jh.a(this.f31420b, dArr));
        } else {
            super.a(dArr);
        }
    }

    @Override // com.tencent.mapsdk.internal.jl
    public final void a(Object... objArr) {
        jh[] jhVarArr = this.f31454k;
        if (jhVarArr == null || jhVarArr.length == 0) {
            a(jh.a(this.f31420b, objArr));
        } else {
            super.a(objArr);
        }
    }
}
