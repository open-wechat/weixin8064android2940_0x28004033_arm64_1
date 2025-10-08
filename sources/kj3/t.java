package kj3;

import android.graphics.Matrix;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import wq4.fd;
import wq4.h34;
import wq4.i34;
import wq4.om6;

/* loaded from: classes10.dex */
public final class t extends a {

    /* renamed from: g */
    public final ArrayList f290657g;

    /* renamed from: h */
    public final long f290658h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(List lyricsInfo, Matrix matrix) {
        super(e.f290627i);
        kotlin.jvm.internal.o.g(lyricsInfo, "lyricsInfo");
        kotlin.jvm.internal.o.g(matrix, "matrix");
        ArrayList arrayList = new ArrayList();
        this.f290657g = arrayList;
        arrayList.clear();
        arrayList.addAll(lyricsInfo);
        this.f290590f.set(matrix);
    }

    public final void i(long j16) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f290657g;
        for (Object obj : arrayList3) {
            if (((i34) obj).f401312e < j16) {
                arrayList2.add(obj);
            }
        }
        arrayList.addAll(arrayList2);
        arrayList3.clear();
        arrayList3.addAll(arrayList);
    }

    @Override // kj3.o
    public com.tencent.mm.protobuf.f toProtoBuf() {
        h34 h34Var = new h34();
        float[] fArr = new float[9];
        om6 om6Var = new om6();
        this.f290590f.getValues(fArr);
        for (int i16 = 0; i16 < 9; i16++) {
            om6Var.f406680d.add(Float.valueOf(fArr[i16]));
        }
        h34Var.f400495d.addAll(this.f290657g);
        h34Var.f400496e = om6Var;
        h34Var.f400497f = this.f290658h;
        return h34Var;
    }

    public String toString() {
        return "[" + hashCode() + "]lyrics size:" + this.f290657g.size();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(List lyricsInfo, long j16) {
        this(lyricsInfo, new Matrix());
        kotlin.jvm.internal.o.g(lyricsInfo, "lyricsInfo");
        this.f290658h = j16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(fd proto) {
        super(e.f290627i);
        kotlin.jvm.internal.o.g(proto, "proto");
        this.f290657g = new ArrayList();
        try {
            h34 h34Var = new h34();
            byte[] bArr = proto.f398979e.f405660f.f181696a;
            if (bArr == null) {
                h34Var = null;
            } else {
                try {
                    h34Var.parseFrom(bArr);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            if (h34Var != null) {
                this.f290657g.clear();
                this.f290657g.addAll(h34Var.f400495d);
                Matrix matrix = this.f290590f;
                om6 matrix2 = h34Var.f400496e;
                kotlin.jvm.internal.o.f(matrix2, "matrix");
                matrix.setValues(g(matrix2));
                this.f290658h = h34Var.f400497f;
                m2.j("MicroMsg.LyricsItem", toString(), null);
            }
        } catch (IOException e17) {
            m2.n("MicroMsg.LyricsItem", e17, "LocationItem parse error", new Object[0]);
        }
    }
}
