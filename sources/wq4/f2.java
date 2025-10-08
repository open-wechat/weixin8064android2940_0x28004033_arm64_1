package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class f2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f398710d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f398711e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) fVar;
        return oy0.f.a(Long.valueOf(this.f398710d), Long.valueOf(f2Var.f398710d)) && oy0.f.a(this.f398711e, f2Var.f398711e);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L77
            java.lang.String r0 = ""
            if (r0 != r8) goto L8
            goto L77
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L77
            r0.<init>(r8)     // Catch: java.lang.Exception -> L77
            java.util.Iterator r8 = r0.keys()     // Catch: java.lang.Exception -> L77
        L11:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> L77
            if (r1 == 0) goto L77
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Exception -> L77
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L77
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L77
            r3 = 420524750(0x1910b2ce, float:7.480735E-24)
            r4 = 0
            r5 = 1
            if (r2 == r3) goto L39
            r3 = 801419952(0x2fc4b2b0, float:3.5779157E-10)
            if (r2 == r3) goto L2e
            goto L44
        L2e:
            java.lang.String r2 = "showTimeMs"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L77
            if (r2 == 0) goto L44
            r2 = r5
            goto L45
        L39:
            java.lang.String r2 = "maasEventType"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L77
            if (r2 == 0) goto L44
            r2 = r4
            goto L45
        L44:
            r2 = -1
        L45:
            if (r2 == 0) goto L70
            if (r2 == r5) goto L4a
            goto L11
        L4a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L77
            boolean r2 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> L77
            if (r2 == 0) goto L11
            org.json.JSONArray r1 = (org.json.JSONArray) r1     // Catch: java.lang.Exception -> L77
        L54:
            int r2 = r1.length()     // Catch: java.lang.Exception -> L77
            if (r4 >= r2) goto L11
            java.util.LinkedList r2 = r7.f398711e     // Catch: java.lang.Exception -> L77
            java.lang.Object r3 = r1.get(r4)     // Catch: java.lang.Exception -> L77
            java.lang.Long r3 = (java.lang.Long) r3     // Catch: java.lang.Exception -> L77
            long r5 = r3.longValue()     // Catch: java.lang.Exception -> L77
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Exception -> L77
            r2.add(r3)     // Catch: java.lang.Exception -> L77
            int r4 = r4 + 1
            goto L54
        L70:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> L77
            r7.f398710d = r1     // Catch: java.lang.Exception -> L77
            goto L11
        L77:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.f2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398711e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f398710d);
            aVar.g(2, 3, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f398710d) + 0 + gl5.a.g(2, 3, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        f2 f2Var = (f2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            f2Var.f398710d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        f2Var.f398711e.add(Long.valueOf(aVar3.i(iIntValue)));
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f398710d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "maasEventType", lValueOf, false);
            eVar.d(jSONObject, "showTimeMs", this.f398711e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
