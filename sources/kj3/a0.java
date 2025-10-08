package kj3;

import android.graphics.Matrix;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.d86;
import wq4.fd;
import wq4.ne0;
import wq4.om6;

/* loaded from: classes10.dex */
public final class a0 extends a implements p {

    /* renamed from: g */
    public CharSequence f290591g;

    /* renamed from: h */
    public int f290592h;

    /* renamed from: i */
    public int f290593i;

    /* renamed from: j */
    public int f290594j;

    /* renamed from: k */
    public String f290595k;

    /* renamed from: l */
    public final mj3.b f290596l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(CharSequence charSequence, int i16, int i17, int i18, Matrix matrix) {
        super(e.f290623e);
        kotlin.jvm.internal.o.g(matrix, "matrix");
        this.f290595k = "";
        this.f290596l = new mj3.b(null, 0L, 3, null);
        this.f290591g = charSequence;
        this.f290592h = i16;
        this.f290593i = i17;
        this.f290594j = i18;
        this.f290590f.set(matrix);
        m2.j("MicroMsg.TextItem", toString(), null);
    }

    @Override // kj3.p
    public mj3.b b() {
        return this.f290596l;
    }

    @Override // kj3.p
    public void c(String path, long j16) {
        kotlin.jvm.internal.o.g(path, "path");
        mj3.b bVar = this.f290596l;
        bVar.getClass();
        bVar.f305618a = path;
        bVar.f305619b = j16;
    }

    @Override // kj3.o
    public com.tencent.mm.protobuf.f toProtoBuf() {
        d86 d86Var = new d86();
        d86Var.f397222d = String.valueOf(this.f290591g);
        d86Var.f397225g = f(this.f290590f);
        d86Var.f397224f = this.f290593i;
        d86Var.f397223e = this.f290592h;
        d86Var.f397228m = this.f290595k;
        d86Var.f397227i = e();
        return d86Var;
    }

    public String toString() {
        return "[" + hashCode() + "]text:" + ((Object) this.f290591g) + " color:" + this.f290592h + " bgColor:" + this.f290593i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(CharSequence charSequence, int i16, int i17, String font, int i18, Matrix matrix, int i19, kotlin.jvm.internal.i iVar) {
        super(e.f290623e);
        i18 = (i19 & 16) != 0 ? 0 : i18;
        matrix = (i19 & 32) != 0 ? new Matrix() : matrix;
        kotlin.jvm.internal.o.g(font, "font");
        kotlin.jvm.internal.o.g(matrix, "matrix");
        this.f290595k = "";
        this.f290596l = new mj3.b(null, 0L, 3, null);
        this.f290591g = charSequence;
        this.f290592h = i16;
        this.f290593i = i17;
        this.f290595k = font;
        this.f290594j = i18;
        this.f290590f.set(matrix);
        m2.j("MicroMsg.TextItem", toString(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(fd proto) {
        super(e.f290623e);
        kotlin.jvm.internal.o.g(proto, "proto");
        this.f290595k = "";
        this.f290596l = new mj3.b(null, 0L, 3, null);
        try {
            d86 d86Var = new d86();
            byte[] bArr = proto.f398979e.f405660f.f181696a;
            if (bArr == null) {
                d86Var = null;
            } else {
                try {
                    d86Var.parseFrom(bArr);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            if (d86Var != null) {
                this.f290591g = d86Var.f397222d;
                this.f290592h = d86Var.f397223e;
                this.f290593i = d86Var.f397224f;
                this.f290594j = d86Var.f397226h;
                Matrix matrix = this.f290590f;
                om6 matrix2 = d86Var.f397225g;
                kotlin.jvm.internal.o.f(matrix2, "matrix");
                matrix.setValues(g(matrix2));
                String font = d86Var.f397228m;
                kotlin.jvm.internal.o.f(font, "font");
                this.f290595k = font;
                ne0 ne0Var = d86Var.f397227i;
                if (ne0Var != null) {
                    this.f290587c.d(ne0Var.f405607d, ne0Var.f405608e);
                }
                m2.j("MicroMsg.TextItem", toString(), null);
            }
        } catch (IOException e17) {
            m2.n("MicroMsg.TextItem", e17, "LocationItem parse error", new Object[0]);
        }
    }
}
