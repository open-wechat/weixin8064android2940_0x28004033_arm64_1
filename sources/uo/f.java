package uo;

/* loaded from: classes14.dex */
public abstract class f extends a {
    public float A;
    public float B;
    public float[] C;
    public float D;

    public f(vo.d dVar) {
        super(dVar);
        this.A = 0.0f;
        this.B = -1.0f;
        this.C = null;
    }

    @Override // uo.a
    public float[] a(long j16) {
        if (!e()) {
            return null;
        }
        float fJ = j(j16);
        if (this.C == null) {
            this.C = new float[4];
        }
        this.C[0] = fJ - vo.d.d().f385246f;
        float[] fArr = this.C;
        float f16 = this.B;
        fArr[1] = f16;
        fArr[2] = fJ + this.f374531i + this.f374533k;
        fArr[3] = f16 + this.f374532j;
        return fArr;
    }

    public float j(long j16) {
        return b() - ((j16 - this.f374526d) * this.D);
    }
}
