package kj3;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.cs4;
import wq4.fd;
import wq4.ne0;
import wq4.om6;

/* loaded from: classes10.dex */
public final class y extends a implements p {

    /* renamed from: g, reason: collision with root package name */
    public final String f290692g;

    /* renamed from: h, reason: collision with root package name */
    public long f290693h;

    /* renamed from: i, reason: collision with root package name */
    public String f290694i;

    /* renamed from: j, reason: collision with root package name */
    public int f290695j;

    /* renamed from: k, reason: collision with root package name */
    public int f290696k;

    /* renamed from: l, reason: collision with root package name */
    public float f290697l;

    /* renamed from: m, reason: collision with root package name */
    public float f290698m;

    /* renamed from: n, reason: collision with root package name */
    public float f290699n;

    /* renamed from: o, reason: collision with root package name */
    public final RectF f290700o;

    /* renamed from: p, reason: collision with root package name */
    public final mj3.b f290701p;

    /* renamed from: q, reason: collision with root package name */
    public r f290702q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(String pagPath, Matrix matrix, int i16, kotlin.jvm.internal.i iVar) {
        super(e.f290630o);
        matrix = (i16 & 2) != 0 ? new Matrix() : matrix;
        kotlin.jvm.internal.o.g(pagPath, "pagPath");
        kotlin.jvm.internal.o.g(matrix, "matrix");
        this.f290694i = "";
        this.f290695j = 160;
        this.f290696k = 160;
        this.f290699n = 1.0f;
        this.f290700o = new RectF();
        this.f290701p = new mj3.b(null, 0L, 3, null);
        this.f290692g = pagPath;
        this.f290590f.set(matrix);
    }

    @Override // kj3.p
    public mj3.b b() {
        return this.f290701p;
    }

    @Override // kj3.p
    public void c(String path, long j16) {
        kotlin.jvm.internal.o.g(path, "path");
        mj3.b bVar = this.f290701p;
        bVar.getClass();
        bVar.f305618a = path;
        bVar.f305619b = j16;
    }

    public final RectF i() {
        return this.f290700o;
    }

    public final long j() {
        return this.f290693h;
    }

    public final void k(r rVar) {
        this.f290702q = rVar;
    }

    public final void l(long j16) {
        this.f290693h = j16;
    }

    public final void m(int i16) {
        this.f290696k = i16;
    }

    public final void n(float f16) {
        this.f290699n = f16;
    }

    public final void o(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f290694i = str;
    }

    public final void p(int i16) {
        this.f290695j = i16;
    }

    public final void q(Matrix matrix) {
        kotlin.jvm.internal.o.g(matrix, "matrix");
        float[] fArr = {0.0f, 0.0f};
        matrix.mapPoints(fArr, new float[]{this.f290695j / 2.0f, this.f290696k / 2.0f});
        this.f290697l = fArr[0];
        this.f290698m = fArr[1] - this.f290700o.top;
        float[] fArr2 = new float[9];
        matrix.getValues(fArr2);
        double d16 = fArr2[0];
        double d17 = fArr2[3];
        double d18 = fArr2[4];
        this.f290699n = (float) Math.sqrt((d16 * d16) + (d17 * d17));
        float fAtan2 = (float) Math.atan2(d17, d18);
        r rVar = this.f290702q;
        if (rVar != null) {
            rVar.c(this.f290697l, this.f290698m, this.f290699n, fAtan2);
        }
    }

    @Override // kj3.o
    public com.tencent.mm.protobuf.f toProtoBuf() {
        cs4 cs4Var = new cs4();
        cs4Var.f396747d = this.f290692g;
        cs4Var.f396748e = this.f290694i;
        cs4Var.f396749f = f(this.f290590f);
        cs4Var.f396750g = e();
        return cs4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(fd proto) {
        super(e.f290630o);
        kotlin.jvm.internal.o.g(proto, "proto");
        String pagPath = "";
        this.f290694i = "";
        this.f290695j = 160;
        this.f290696k = 160;
        this.f290699n = 1.0f;
        this.f290700o = new RectF();
        this.f290701p = new mj3.b(null, 0L, 3, null);
        cs4 cs4Var = new cs4();
        byte[] bArr = proto.f398979e.f405660f.f181696a;
        if (bArr == null) {
            cs4Var = null;
        } else {
            try {
                cs4Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (cs4Var != null) {
            pagPath = cs4Var.f396747d;
            kotlin.jvm.internal.o.f(pagPath, "pagPath");
            String text = cs4Var.f396748e;
            kotlin.jvm.internal.o.f(text, "text");
            this.f290694i = text;
            Matrix matrix = this.f290590f;
            om6 matrix2 = cs4Var.f396749f;
            kotlin.jvm.internal.o.f(matrix2, "matrix");
            matrix.setValues(g(matrix2));
            q(this.f290590f);
            ne0 ne0Var = cs4Var.f396750g;
            if (ne0Var != null) {
                this.f290587c.d(ne0Var.f405607d, ne0Var.f405608e);
            }
        }
        this.f290692g = pagPath;
    }
}
