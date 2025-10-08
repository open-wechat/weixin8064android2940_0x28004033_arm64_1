package a95;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes13.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f1912d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1913e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i95.e f1914f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i95.e f1915g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(a1 a1Var, int i16, i95.e eVar, i95.e eVar2) {
        super(2);
        this.f1912d = a1Var;
        this.f1913e = i16;
        this.f1914f = eVar;
        this.f1915g = eVar2;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Boolean boolValueOf;
        boolean z16;
        Object objM311constructorimpl;
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).longValue();
        a1 a1Var = this.f1912d;
        if (a1Var.f1821k) {
            return Boolean.TRUE;
        }
        m95.d dVar = a1Var.f1814d.f236922e.f260209n;
        if (dVar != null) {
            i95.e eVar = this.f1914f;
            int i16 = this.f1913e;
            boolValueOf = Boolean.valueOf(a1.a(a1Var, i16, dVar, new o0(a1Var, iIntValue, eVar, i16)));
        } else {
            boolValueOf = null;
        }
        a1Var.f1819i.a("local_render", boolValueOf != null ? boolValueOf.booleanValue() : false);
        b95.v vVar = a1Var.f1831u;
        b95.q[] qVarArr = vVar.f13645q;
        int i17 = 0;
        while (true) {
            if (i17 >= vVar.f13644p) {
                break;
            }
            ByteBuffer byteBuffer = vVar.f13649u;
            byteBuffer.clear();
            int iB = vVar.f13639h.b(vVar.f13648t, byteBuffer, i17);
            if (iB < 0) {
                m2.s("MicroMsg.ILinkVoIP.EncoderManager", "doQoSCheck: get params error " + iB, null);
                break;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                d95.u uVarA = d95.u.f209343k.a(byteBuffer);
                if ((uVarA.f209356j & 128) != 0) {
                    byte b16 = uVarA.f209352f;
                    if (b16 == 4) {
                        vVar.f(true, i17, uVarA);
                    } else if (b16 == 8) {
                        vVar.f(false, i17, uVarA);
                    } else {
                        vVar.j(i17, uVarA);
                    }
                } else {
                    b95.q qVar = qVarArr[i17];
                    b95.n nVar = b95.n.f13621b;
                    if (!kotlin.jvm.internal.o.b(qVar, nVar)) {
                        vVar.i(i17);
                        qVarArr[i17] = nVar;
                    }
                }
                objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                m2.n("MicroMsg.ILinkVoIP.EncoderManager", thM314exceptionOrNullimpl, "handle result", new Object[0]);
            }
            i17++;
        }
        vVar.getClass();
        b95.q[] qVarArr2 = vVar.f13645q;
        ArrayList arrayList = new ArrayList(qVarArr2.length);
        int length = qVarArr2.length;
        int i18 = 0;
        int i19 = 0;
        while (i18 < length) {
            int i26 = i19 + 1;
            arrayList.add(Integer.valueOf((qVarArr2[i18].f13623a && vVar.f13646r[i19].f13618c) ? (i19 << 16) | 536870912 : -1));
            i18++;
            i19 = i26;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((Number) next).intValue() >= 0) {
                arrayList2.add(next);
            }
        }
        m95.d dVar2 = a1Var.f1814d.f236922e.f260209n;
        if (dVar2 != null) {
            i95.e eVar2 = this.f1915g;
            int i27 = this.f1913e;
            if (arrayList2.isEmpty()) {
                z16 = true;
            } else {
                ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
                boolean z17 = true;
                while (listIterator.hasPrevious()) {
                    int iIntValue2 = ((Number) listIterator.previous()).intValue();
                    z17 = a1.a(a1Var, iIntValue2, dVar2, new n0(a1Var, iIntValue, eVar2, iIntValue2, i27)) && z17;
                }
                z16 = z17;
            }
        } else {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
