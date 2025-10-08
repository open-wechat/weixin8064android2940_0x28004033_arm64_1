package vz1;

/* loaded from: classes10.dex */
public class s1 extends gl.f3 {
    public static final ht4.e0 U = gl.f3.initAutoDBInfo(s1.class);

    public float E0() {
        return Math.max(0.0f, Math.min(99.0f, this.field_offset / this.field_totalLen) * 100.0f);
    }

    public boolean F0() {
        return this.field_status == 3;
    }

    @Override // gl.f3, ht4.f0
    public ht4.e0 getDBInfo() {
        return U;
    }
}
