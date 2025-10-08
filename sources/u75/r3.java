package u75;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes13.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f371150d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371151e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f85.f f371152f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f85.f f371153g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(c4 c4Var, int i16, f85.f fVar, f85.f fVar2) {
        super(2);
        this.f371150d = c4Var;
        this.f371151e = i16;
        this.f371152f = fVar;
        this.f371153g = fVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r20v4, types: [int] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IOException {
        Boolean boolValueOf;
        v vVar;
        q[] qVarArr;
        ?? r102;
        int i16;
        c4 c4Var;
        int i17;
        short s16;
        int i18;
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).longValue();
        c4 c4Var2 = this.f371150d;
        if (c4Var2.f370890l) {
            return Boolean.TRUE;
        }
        d85.k kVar = c4Var2.f370882d;
        l85.d dVar = kVar.f209096e.f219807n;
        if (dVar != null) {
            f85.f fVar = this.f371152f;
            int i19 = this.f371151e;
            boolValueOf = Boolean.valueOf(c4.a(c4Var2, i19, dVar, new q3(c4Var2, iIntValue, fVar, i19)));
        } else {
            boolValueOf = null;
        }
        int i26 = 0;
        c4Var2.f370888j.a("local_render", boolValueOf != null ? boolValueOf.booleanValue() : false);
        int i27 = 0;
        while (true) {
            vVar = c4Var2.f370899u;
            int i28 = vVar.f371222p;
            qVarArr = vVar.f371223q;
            if (i27 >= i28) {
                break;
            }
            ByteBuffer byteBuffer = vVar.f371227u;
            byteBuffer.clear();
            y75.c cVar = vVar.f371217h;
            cVar.getClass();
            int iC = cVar.f432804c.C(vVar.f371226t, byteBuffer, i27);
            if (iC < 0) {
                n85.c.f309425a.w("MicroMsg.ILinkVoIP.EncoderManager", "doQoSCheck: get params error " + iC, new Object[i26]);
                break;
            }
            byteBuffer.clear();
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            short s17 = byteBuffer.getShort();
            byte b16 = byteBuffer.get();
            byte b17 = byteBuffer.get();
            byte b18 = byteBuffer.get();
            byte b19 = byteBuffer.get();
            byte b26 = byteBuffer.get();
            byte b27 = byteBuffer.get();
            byte b28 = byteBuffer.get();
            byte b29 = byteBuffer.get();
            short s18 = byteBuffer.getShort();
            if (s18 < 5) {
                s18 = a85.v.f1629m[s18];
            }
            short s19 = a85.v.f1627k[b18];
            if (s18 > 100) {
                i17 = iIntValue;
                s16 = 10000 / s18;
            } else {
                i17 = iIntValue;
                s16 = s18;
            }
            c4 c4Var3 = c4Var2;
            int i29 = (s16 < 10 || b18 < 4) ? s19 : a85.v.f1628l[(b18 / 2) - 2][(s16 - 8) / 5];
            short s26 = s18 >= 100 ? s19 : i29 == true ? 1 : 0;
            if (s18 < 100) {
                i29 = s19;
            }
            boolean z16 = b26 == 1;
            boolean z17 = b27 == 1;
            short s27 = s26;
            a85.v vVar2 = new a85.v(s26, i29, s17, b16, b17, b19, z16, z17, b28 == 1, b29, null);
            if ((b29 & 128) == 0) {
                i18 = 0;
                i18 = 0;
                q qVar = qVarArr[i27];
                n nVar = n.f371060b;
                if (!kotlin.jvm.internal.o.b(qVar, nVar)) {
                    vVar.i(i27);
                    qVarArr[i27] = nVar;
                }
            } else if (b19 == 4) {
                vVar.f(true, i27, vVar2);
                i18 = 0;
            } else if (b19 == 8) {
                i18 = 0;
                vVar.f(false, i27, vVar2);
            } else {
                i18 = 0;
                i18 = 0;
                i18 = 0;
                if (!(qVarArr[i27] instanceof p)) {
                    p pVar = new p(vVar2);
                    qVarArr[i27] = pVar;
                    vVar.b(i27, pVar);
                }
                q qVar2 = qVarArr[i27];
                qVar2.f371124a = !z17;
                if (qVar2 instanceof o) {
                    a85.v vVar3 = ((o) qVar2).f371067b;
                    if ((vVar3.f1630a == s27 && vVar3.f1631b == i29) ? false : true) {
                        vVar.f371221o.invoke(vVar2);
                        p pVar2 = new p(vVar2);
                        qVarArr[i27] = pVar2;
                        vVar.b(i27, pVar2);
                    }
                }
            }
            i27++;
            iIntValue = i17;
            c4Var2 = c4Var3;
            i26 = i18;
        }
        int i36 = iIntValue;
        c4 c4Var4 = c4Var2;
        ArrayList arrayList = new ArrayList(qVarArr.length);
        int length = qVarArr.length;
        int i37 = i26;
        int i38 = i37;
        while (i37 < length) {
            int i39 = i38 + 1;
            arrayList.add(Integer.valueOf((qVarArr[i37].f371124a && vVar.f371224r[i38].f371028c) ? (i38 << 16) | 536870912 : -1));
            i37++;
            i38 = i39;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((((Number) next).intValue() >= 0 ? true : i26) != false) {
                arrayList2.add(next);
            }
        }
        l85.d dVar2 = kVar.f209096e.f219807n;
        ?? r56 = i26;
        if (dVar2 != null) {
            if (arrayList2.isEmpty()) {
                r56 = 1;
            } else {
                ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
                loop3: while (true) {
                    r102 = true;
                    while (listIterator.hasPrevious()) {
                        int iIntValue2 = ((Number) listIterator.previous()).intValue();
                        i16 = i36;
                        c4Var = c4Var4;
                        if (!c4.a(c4Var, iIntValue2, dVar2, new p3(c4Var, i16, this.f371153g, iIntValue2)) || r102 == false) {
                            r102 = i26;
                            i36 = i16;
                            c4Var4 = c4Var;
                        }
                    }
                    i36 = i16;
                    c4Var4 = c4Var;
                }
                r56 = r102;
            }
        }
        return Boolean.valueOf((boolean) r56);
    }
}
