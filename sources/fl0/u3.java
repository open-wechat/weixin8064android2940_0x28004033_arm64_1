package fl0;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.LinkedHashMap;

/* loaded from: classes11.dex */
public final class u3 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public n3 f231201b;

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        n3 n3Var = new n3();
        w3 w3Var = w3.f231231a;
        if (w3Var.b()) {
            w3Var.a().lock(new l3(n3Var));
        }
        this.f231201b = n3Var;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        n3 n3Var = this.f231201b;
        if (n3Var != null) {
            n3 n3Var2 = new n3();
            w3 w3Var = w3.f231231a;
            if (w3Var.b()) {
                w3Var.a().lock(new l3(n3Var2));
            }
            m3 m3Var = new m3(n3Var, n3Var2);
            long j16 = m3Var.f436477d;
            if (j16 > 600000) {
                n3 n3Var3 = (n3) m3Var.f436476c;
                if (!n3Var3.f231070i.isEmpty()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Long l16 = (Long) n3Var3.f231065d.f436542a;
                    c70.r2 r2Var = (c70.r2) bv4.n0.c(c70.r2.class);
                    kotlin.jvm.internal.o.d(l16);
                    ((com.tencent.mm.feature.performance.q) r2Var).sa(l16.longValue(), m3Var, linkedHashMap, new t3(linkedHashMap, l16, j16));
                    String[] strArr = new String[4];
                    strArr[0] = String.valueOf(j16 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
                    strArr[1] = ((d0) n3Var3.f231070i.get(0)).f231035d;
                    strArr[2] = n3Var3.f231070i.size() > 1 ? ((d0) n3Var3.f231070i.get(1)).f231035d : "";
                    strArr[3] = n3Var3.f231070i.size() > 2 ? ((d0) n3Var3.f231070i.get(2)).f231035d : "";
                    zn.a.a(1, "statsNetwork", null, linkedHashMap, strArr);
                }
            }
        }
        this.f231201b = null;
    }
}
