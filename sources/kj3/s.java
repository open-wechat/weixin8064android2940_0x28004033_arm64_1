package kj3;

import android.graphics.Matrix;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.fd;
import wq4.k24;
import wq4.om6;

/* loaded from: classes10.dex */
public final class s extends a {

    /* renamed from: g, reason: collision with root package name */
    public final String f290653g;

    /* renamed from: h, reason: collision with root package name */
    public final String f290654h;

    /* renamed from: i, reason: collision with root package name */
    public final float f290655i;

    /* renamed from: j, reason: collision with root package name */
    public final float f290656j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(String cityName, String poiName, float f16, float f17, Matrix matrix) {
        super(e.f290625g);
        kotlin.jvm.internal.o.g(cityName, "cityName");
        kotlin.jvm.internal.o.g(poiName, "poiName");
        kotlin.jvm.internal.o.g(matrix, "matrix");
        this.f290653g = "";
        this.f290654h = "";
        this.f290653g = cityName;
        this.f290654h = poiName;
        this.f290656j = f17;
        this.f290655i = f16;
        this.f290590f = matrix;
        String string = toString();
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.LocationItem", string, null);
    }

    @Override // kj3.o
    public com.tencent.mm.protobuf.f toProtoBuf() {
        k24 k24Var = new k24();
        k24Var.f402829d = this.f290653g;
        k24Var.f402830e = this.f290654h;
        k24Var.f402831f = f(this.f290590f);
        k24Var.f402832g = this.f290655i;
        k24Var.f402833h = this.f290656j;
        return k24Var;
    }

    public String toString() {
        return "[" + hashCode() + "]poiName:" + this.f290654h + " cityName:" + this.f290653g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(fd proto) {
        super(e.f290623e);
        kotlin.jvm.internal.o.g(proto, "proto");
        this.f290653g = "";
        this.f290654h = "";
        try {
            k24 k24Var = new k24();
            byte[] bArr = proto.f398979e.f405660f.f181696a;
            if (bArr == null) {
                k24Var = null;
            } else {
                try {
                    k24Var.parseFrom(bArr);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            if (k24Var != null) {
                String cityName = k24Var.f402829d;
                kotlin.jvm.internal.o.f(cityName, "cityName");
                this.f290653g = cityName;
                String poiName = k24Var.f402830e;
                kotlin.jvm.internal.o.f(poiName, "poiName");
                this.f290654h = poiName;
                this.f290655i = k24Var.f402832g;
                this.f290656j = k24Var.f402833h;
                Matrix matrix = this.f290590f;
                om6 matrix2 = k24Var.f402831f;
                kotlin.jvm.internal.o.f(matrix2, "matrix");
                matrix.setValues(g(matrix2));
            }
            String string = toString();
            int i16 = uk.b.f373543a;
            m2.j("MicroMsg.LocationItem", string, null);
        } catch (IOException e17) {
            int i17 = uk.b.f373543a;
            m2.n("MicroMsg.LocationItem", e17, "LocationItem parse error", new Object[0]);
        }
    }
}
