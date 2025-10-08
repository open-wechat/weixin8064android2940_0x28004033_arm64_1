package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ka4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public ql5 f403001d;

    /* renamed from: e */
    public q20 f403002e;

    /* renamed from: f */
    public float f403003f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ka4)) {
            return false;
        }
        ka4 ka4Var = (ka4) fVar;
        return oy0.f.a(this.f403001d, ka4Var.f403001d) && oy0.f.a(this.f403002e, ka4Var.f403002e) && oy0.f.a(Float.valueOf(this.f403003f), Float.valueOf(ka4Var.f403003f));
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0052  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L95
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto L95
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L95
            r0.<init>(r7)     // Catch: java.lang.Exception -> L95
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> L95
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L95
            if (r1 == 0) goto L95
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> L95
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L95
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L95
            r3 = -938578798(0xffffffffc80e6c92, float:-145842.28)
            r4 = 2
            r5 = 1
            if (r2 == r3) goto L47
            r3 = -351767064(0xffffffffeb0875e8, float:-1.649707E26)
            if (r2 == r3) goto L3d
            r3 = 94842723(0x5a72f63, float:1.5722012E-35)
            if (r2 == r3) goto L33
            goto L52
        L33:
            java.lang.String r2 = "color"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L95
            if (r2 == 0) goto L52
            r2 = r5
            goto L53
        L3d:
            java.lang.String r2 = "coverage"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L95
            if (r2 == 0) goto L52
            r2 = 0
            goto L53
        L47:
            java.lang.String r2 = "radius"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L95
            if (r2 == 0) goto L52
            r2 = r4
            goto L53
        L52:
            r2 = -1
        L53:
            if (r2 == 0) goto L7b
            if (r2 == r5) goto L62
            if (r2 == r4) goto L5a
            goto L11
        L5a:
            double r1 = r0.optDouble(r1)     // Catch: java.lang.Exception -> L95
            float r1 = (float) r1     // Catch: java.lang.Exception -> L95
            r6.f403003f = r1     // Catch: java.lang.Exception -> L95
            goto L11
        L62:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L95
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L95
            if (r2 == 0) goto L11
            wq4.q20 r2 = new wq4.q20     // Catch: java.lang.Exception -> L95
            r2.<init>()     // Catch: java.lang.Exception -> L95
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L95
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L95
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L95
            r6.f403002e = r2     // Catch: java.lang.Exception -> L95
            goto L11
        L7b:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L95
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L95
            if (r2 == 0) goto L11
            wq4.ql5 r2 = new wq4.ql5     // Catch: java.lang.Exception -> L95
            r2.<init>()     // Catch: java.lang.Exception -> L95
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L95
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L95
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L95
            r6.f403001d = r2     // Catch: java.lang.Exception -> L95
            goto L11
        L95:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.ka4.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ql5 ql5Var = this.f403001d;
            if (ql5Var != null) {
                aVar.i(1, ql5Var.computeSize());
                this.f403001d.writeFields(aVar);
            }
            q20 q20Var = this.f403002e;
            if (q20Var != null) {
                aVar.i(2, q20Var.computeSize());
                this.f403002e.writeFields(aVar);
            }
            aVar.d(3, this.f403003f);
            return 0;
        }
        if (i16 == 1) {
            ql5 ql5Var2 = this.f403001d;
            int i17 = ql5Var2 != null ? 0 + gl5.a.i(1, ql5Var2.computeSize()) : 0;
            q20 q20Var2 = this.f403002e;
            if (q20Var2 != null) {
                i17 += gl5.a.i(2, q20Var2.computeSize());
            }
            return i17 + gl5.a.d(3, this.f403003f);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        ka4 ka4Var = (ka4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                ql5 ql5Var3 = new ql5();
                if (bArr != null && bArr.length > 0) {
                    ql5Var3.parseFrom(bArr);
                }
                ka4Var.f403001d = ql5Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            ka4Var.f403003f = aVar3.f(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            q20 q20Var3 = new q20();
            if (bArr2 != null && bArr2.length > 0) {
                q20Var3.parseFrom(bArr2);
            }
            ka4Var.f403002e = q20Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            ql5 ql5Var = this.f403001d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "coverage", ql5Var, true);
            eVar.d(jSONObject, "color", this.f403002e, true);
            eVar.d(jSONObject, "radius", Float.valueOf(this.f403003f), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
