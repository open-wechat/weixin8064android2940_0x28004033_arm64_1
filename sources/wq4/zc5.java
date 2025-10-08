package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class zc5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415925d;

    /* renamed from: e, reason: collision with root package name */
    public xc5 f415926e;

    /* renamed from: f, reason: collision with root package name */
    public vc5 f415927f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zc5)) {
            return false;
        }
        zc5 zc5Var = (zc5) fVar;
        return oy0.f.a(Integer.valueOf(this.f415925d), Integer.valueOf(zc5Var.f415925d)) && oy0.f.a(this.f415926e, zc5Var.f415926e) && oy0.f.a(this.f415927f, zc5Var.f415927f);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L99
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto L99
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L99
            r0.<init>(r7)     // Catch: java.lang.Exception -> L99
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> L99
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L99
            if (r1 == 0) goto L99
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> L99
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L99
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L99
            r3 = 3004913(0x2dd9f1, float:4.21078E-39)
            r4 = 2
            r5 = 1
            if (r2 == r3) goto L47
            r3 = 109780401(0x68b1db1, float:5.2329616E-35)
            if (r2 == r3) goto L3d
            r3 = 951530617(0x38b73479, float:8.735894E-5)
            if (r2 == r3) goto L33
            goto L51
        L33:
            java.lang.String r2 = "content"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L99
            if (r2 == 0) goto L51
            r2 = r5
            goto L52
        L3d:
            java.lang.String r2 = "style"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L99
            if (r2 == 0) goto L51
            r2 = 0
            goto L52
        L47:
            java.lang.String r2 = "attr"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L99
            if (r2 == 0) goto L51
            r2 = r4
            goto L52
        L51:
            r2 = -1
        L52:
            if (r2 == 0) goto L8b
            if (r2 == r5) goto L72
            if (r2 == r4) goto L59
            goto L11
        L59:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L99
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L99
            if (r2 == 0) goto L11
            wq4.vc5 r2 = new wq4.vc5     // Catch: java.lang.Exception -> L99
            r2.<init>()     // Catch: java.lang.Exception -> L99
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L99
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L99
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L99
            r6.f415927f = r2     // Catch: java.lang.Exception -> L99
            goto L11
        L72:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L99
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L99
            if (r2 == 0) goto L11
            wq4.xc5 r2 = new wq4.xc5     // Catch: java.lang.Exception -> L99
            r2.<init>()     // Catch: java.lang.Exception -> L99
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L99
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L99
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L99
            r6.f415926e = r2     // Catch: java.lang.Exception -> L99
            goto L11
        L8b:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L99
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L99
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L99
            r6.f415925d = r1     // Catch: java.lang.Exception -> L99
            goto L11
        L99:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.zc5.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415925d);
            xc5 xc5Var = this.f415926e;
            if (xc5Var != null) {
                aVar.i(2, xc5Var.computeSize());
                this.f415926e.writeFields(aVar);
            }
            vc5 vc5Var = this.f415927f;
            if (vc5Var != null) {
                aVar.i(3, vc5Var.computeSize());
                this.f415927f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415925d) + 0;
            xc5 xc5Var2 = this.f415926e;
            if (xc5Var2 != null) {
                iE += gl5.a.i(2, xc5Var2.computeSize());
            }
            vc5 vc5Var2 = this.f415927f;
            return vc5Var2 != null ? iE + gl5.a.i(3, vc5Var2.computeSize()) : iE;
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
        zc5 zc5Var = (zc5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zc5Var.f415925d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                xc5 xc5Var3 = new xc5();
                if (bArr != null && bArr.length > 0) {
                    xc5Var3.parseFrom(bArr);
                }
                zc5Var.f415926e = xc5Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            vc5 vc5Var3 = new vc5();
            if (bArr2 != null && bArr2.length > 0) {
                vc5Var3.parseFrom(bArr2);
            }
            zc5Var.f415927f = vc5Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f415925d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "style", numValueOf, true);
            eVar.d(jSONObject, "content", this.f415926e, true);
            eVar.d(jSONObject, "attr", this.f415927f, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
