package kj3;

import android.graphics.Matrix;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.om6;
import wq4.vp;
import wq4.wq;

/* loaded from: classes10.dex */
public final class d extends a {

    /* renamed from: g */
    public final ArrayList f290619g;

    /* renamed from: h */
    public int f290620h;

    /* renamed from: i */
    public int f290621i;

    /* renamed from: j */
    public String f290622j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e type) {
        super(type);
        kotlin.jvm.internal.o.g(type, "type");
        this.f290619g = new ArrayList();
    }

    public final vp i(long j16) {
        for (vp vpVar : this.f290619g) {
            if (vpVar.f412713e <= j16 && vpVar.f412714f >= j16) {
                return vpVar;
            }
        }
        return null;
    }

    @Override // kj3.o
    /* renamed from: j */
    public wq toProtoBuf() {
        wq wqVar = new wq();
        wqVar.f413625d.addAll(this.f290619g);
        wqVar.f413626e = f(this.f290590f);
        wqVar.f413628g = this.f290621i;
        wqVar.f413627f = this.f290620h;
        wqVar.f413629h = this.f290622j;
        return wqVar;
    }

    public String toString() {
        Iterator it = this.f290619g.iterator();
        while (it.hasNext()) {
            vp vpVar = (vp) it.next();
            long j16 = vpVar.f412713e;
            vpVar.f412712d.h(rv.f32703b);
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e type, ArrayList list, Matrix matrix) {
        super(type);
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(matrix, "matrix");
        ArrayList arrayList = new ArrayList();
        this.f290619g = arrayList;
        arrayList.clear();
        arrayList.addAll(list);
        this.f290590f.set(matrix);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e type, byte[] byteArray) {
        super(type);
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(byteArray, "byteArray");
        this.f290619g = new ArrayList();
        try {
            wq wqVar = new wq();
            try {
                wqVar.parseFrom(byteArray);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
                wqVar = null;
            }
            if (wqVar != null) {
                this.f290619g.clear();
                this.f290619g.addAll(wqVar.f413625d);
                Matrix matrix = this.f290590f;
                om6 matrix2 = wqVar.f413626e;
                kotlin.jvm.internal.o.f(matrix2, "matrix");
                matrix.setValues(g(matrix2));
                this.f290621i = wqVar.f413628g;
                this.f290620h = wqVar.f413627f;
                this.f290622j = wqVar.f413629h;
                toString();
                m2.j("MicroMsg.CaptionItem", "", null);
            }
        } catch (IOException e17) {
            m2.n("MicroMsg.CaptionItem", e17, "LocationItem parse error", new Object[0]);
        }
    }
}
