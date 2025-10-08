package f1;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f225312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c3.e0 f225313e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c3.v f225314f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(c5 c5Var, c3.e0 e0Var, c3.v vVar) {
        super(1);
        this.f225312d = c5Var;
        this.f225313e = e0Var;
        this.f225314f = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iF;
        int iE;
        a2.p0 p0VarA;
        ArrayList arrayList;
        int i16;
        boolean z16;
        c2.i drawBehind = (c2.i) obj;
        kotlin.jvm.internal.o.g(drawBehind, "$this$drawBehind");
        c5 c5Var = this.f225312d;
        d5 d5Var = c5Var.f224979g;
        if (d5Var != null) {
            a2.u canvas = ((c2.b) drawBehind.u()).a();
            a2.n0 selectionPaint = c5Var.f224989q;
            kotlin.jvm.internal.o.g(canvas, "canvas");
            c3.e0 value = this.f225313e;
            kotlin.jvm.internal.o.g(value, "value");
            c3.v offsetMapping = this.f225314f;
            kotlin.jvm.internal.o.g(offsetMapping, "offsetMapping");
            w2.k1 textLayoutResult = d5Var.f225005a;
            kotlin.jvm.internal.o.g(textLayoutResult, "textLayoutResult");
            kotlin.jvm.internal.o.g(selectionPaint, "selectionPaint");
            long j16 = value.f19283b;
            if (!w2.m1.b(j16) && (iF = w2.m1.f(j16)) != (iE = w2.m1.e(j16))) {
                w2.g gVar = textLayoutResult.f388563b;
                gVar.getClass();
                boolean z17 = iF >= 0 && iF <= iE;
                w2.j jVar = gVar.f388511a;
                if (!(z17 && iE <= jVar.f388545a.f388478d.length())) {
                    throw new IllegalArgumentException(("Start(" + iF + ") or End(" + iE + ") is out of range [0.." + jVar.f388545a.f388478d.length() + "), or start > end!").toString());
                }
                if (iF == iE) {
                    p0VarA = a2.k.a();
                } else {
                    List list = gVar.f388518h;
                    int iA = w2.k.a(list, iF);
                    a2.p0 p0VarA2 = a2.k.a();
                    ArrayList arrayList2 = (ArrayList) list;
                    int size = arrayList2.size();
                    while (iA < size) {
                        w2.m mVar = (w2.m) arrayList2.get(iA);
                        int i17 = mVar.f388571b;
                        if (i17 >= iE) {
                            break;
                        }
                        if (i17 != mVar.f388572c) {
                            int iB = mVar.b(iF);
                            int iB2 = mVar.b(iE);
                            e3.c cVar = (e3.c) mVar.f388570a;
                            cVar.getClass();
                            if (iB < 0 || iB > iB2) {
                                arrayList = arrayList2;
                                z16 = false;
                            } else {
                                arrayList = arrayList2;
                                z16 = true;
                            }
                            e3.e eVar = cVar.f218079a;
                            if (z16) {
                                int i18 = size;
                                if (iB2 <= eVar.f218089d.length()) {
                                    Path path = new Path();
                                    x2.t tVar = cVar.f218082d;
                                    tVar.getClass();
                                    tVar.f419513b.getSelectionPath(iB, iB2, path);
                                    int i19 = tVar.f419515d;
                                    if (i19 != 0 && !path.isEmpty()) {
                                        path.offset(0.0f, i19);
                                    }
                                    a2.i iVar = new a2.i(path);
                                    long jA = z1.f.a(0.0f, mVar.f388575f);
                                    Matrix matrix = iVar.f724d;
                                    matrix.reset();
                                    matrix.setTranslate(z1.e.c(jA), z1.e.d(jA));
                                    iVar.f721a.transform(matrix);
                                    i16 = i18;
                                    a2.o0.a(p0VarA2, iVar, 0L, 2, null);
                                }
                            }
                            throw new AssertionError("Start(" + iB + ") or End(" + iB2 + ") is out of Range(0.." + eVar.f218089d.length() + "), or start > end!");
                        }
                        arrayList = arrayList2;
                        i16 = size;
                        iA++;
                        size = i16;
                        arrayList2 = arrayList;
                    }
                    p0VarA = p0VarA2;
                }
                canvas.n(p0VarA, selectionPaint);
            }
            w2.l1.f388569a.a(canvas, textLayoutResult);
        }
        return oh5.f0.f319900a;
    }
}
