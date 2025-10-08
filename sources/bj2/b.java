package bj2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.d0;
import rg0.j1;
import wq4.al2;
import wq4.js2;
import wq4.p41;

/* loaded from: classes2.dex */
public final class b extends jq1.f {

    /* renamed from: e, reason: collision with root package name */
    public boolean f16468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String key) {
        super(key);
        o.g(key, "key");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // jq1.f, jq1.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof bj2.a
            if (r0 == 0) goto L13
            r0 = r6
            bj2.a r0 = (bj2.a) r0
            int r1 = r0.f16467g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16467g = r1
            goto L18
        L13:
            bj2.a r0 = new bj2.a
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f16465e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f16467g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r0 = r0.f16464d
            bj2.b r0 = (bj2.b) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L52
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.e1 r6 = r5.f282110d
            if (r6 == 0) goto L43
            boolean r6 = r6.a()
            if (r6 != r4) goto L43
            r6 = r4
            goto L44
        L43:
            r6 = r3
        L44:
            r5.f16468e = r6
            r0.f16464d = r5
            r0.f16467g = r4
            java.lang.Object r6 = jq1.f.f(r5, r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            r0 = r5
        L52:
            com.tencent.mm.modelbase.f r6 = (com.tencent.mm.modelbase.f) r6
            r0.f16468e = r3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "requestCache: errType = "
            r0.<init>(r1)
            r1 = 0
            if (r6 == 0) goto L68
            int r2 = r6.f66520a
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            goto L69
        L68:
            r3 = r1
        L69:
            r0.append(r3)
            java.lang.String r2 = ", errCode="
            r0.append(r2)
            if (r6 == 0) goto L7b
            int r2 = r6.f66521b
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            goto L7c
        L7b:
            r3 = r1
        L7c:
            r0.append(r3)
            java.lang.String r2 = ", cache="
            r0.append(r2)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "FinderGetRelativeCache"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: bj2.b.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jq1.f, jq1.d
    public void c(Object obj, long j16) {
        com.tencent.mm.modelbase.f result = (com.tencent.mm.modelbase.f) obj;
        o.g(result, "result");
        this.f282108b = result;
        this.f282109c = j16;
    }

    @Override // jq1.f
    public boolean d() {
        if (this.f282108b == null) {
            return false;
        }
        a20 a20Var = a20.f118939a;
        long jLongValue = ((Number) ((o32.g) ((n) a20.f119000e0).getValue()).p()).longValue() * 1000;
        if (jLongValue <= 0) {
            jLongValue = j1.u().d().r(y2.USERINFO_FINDER_MP_PREFETCH_INTERVAL_SEC_INT_SYNC, 0) * 1000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f282109c;
        boolean z16 = this.f16468e || jCurrentTimeMillis < jLongValue;
        m2.j("FinderGetRelativeCache", "checkCacheAvailable: result=" + z16 + ", doNotCheckTime=" + this.f16468e + "cacheValidIntervalMs=" + jLongValue + ", cacheTimeDelta=" + jCurrentTimeMillis, null);
        return z16;
    }

    @Override // jq1.f
    public void e(Object obj) {
        com.tencent.mm.modelbase.f result = (com.tencent.mm.modelbase.f) obj;
        o.g(result, "result");
        int size = ((p41) result.f66523d).getList(1).size();
        if (size <= 0) {
            return;
        }
        m2.j("FinderGetRelativeCache", "recycleCache: size = " + size, null);
        LinkedList<FinderObject> list = ((p41) result.f66523d).getList(1);
        o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        for (FinderObject finderObject : list) {
            js2 js2Var = new js2();
            js2Var.set(0, Long.valueOf(finderObject.getId()));
            js2Var.set(1, finderObject.getObjectNonceId());
            js2Var.set(3, finderObject.getSessionBuffer());
            arrayList.add(js2Var);
        }
        al2 al2Var = new al2();
        al2Var.set(5, 162);
        new g32.f(arrayList, al2Var).j();
    }

    public final p41 g() {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) this.f282108b;
        if (fVar != null) {
            return (p41) fVar.f66523d;
        }
        return null;
    }
}
