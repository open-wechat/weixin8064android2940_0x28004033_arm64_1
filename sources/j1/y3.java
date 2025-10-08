package j1;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class y3 extends vh5.l implements di5.q {

    /* renamed from: d */
    public Object f275885d;

    /* renamed from: e */
    public Object f275886e;

    /* renamed from: f */
    public Object f275887f;

    /* renamed from: g */
    public Object f275888g;

    /* renamed from: h */
    public Object f275889h;

    /* renamed from: i */
    public int f275890i;

    /* renamed from: m */
    public /* synthetic */ Object f275891m;

    /* renamed from: n */
    public final /* synthetic */ a4 f275892n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(a4 a4Var, Continuation continuation) {
        super(3, continuation);
        this.f275892n = a4Var;
    }

    public static final void a(List list, a4 a4Var) {
        list.clear();
        synchronized (a4Var.f275537d) {
            ArrayList arrayList = (ArrayList) a4Var.f275544k;
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                list.add((t2) arrayList.get(i16));
            }
            ((ArrayList) a4Var.f275544k).clear();
        }
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        y3 y3Var = new y3(this.f275892n, (Continuation) obj3);
        y3Var.f275891m = (q2) obj2;
        return y3Var.invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x008a A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x0121 -> B:80:0x0085). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x0153 -> B:131:0x0157). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.y3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
