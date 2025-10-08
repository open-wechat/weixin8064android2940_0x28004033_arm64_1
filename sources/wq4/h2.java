package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class h2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public g2 f400473d;

    /* renamed from: e, reason: collision with root package name */
    public c2 f400474e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) fVar;
        return oy0.f.a(this.f400473d, h2Var.f400473d) && oy0.f.a(this.f400474e, h2Var.f400474e);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L7b
            java.lang.String r0 = ""
            if (r0 != r6) goto L8
            goto L7b
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L7b
            r0.<init>(r6)     // Catch: java.lang.Exception -> L7b
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L7b
        L11:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L7b
            if (r1 == 0) goto L7b
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L7b
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L7b
            r3 = -1421285633(0xffffffffab48e6ff, float:-7.1374845E-13)
            r4 = 1
            if (r2 == r3) goto L38
            r3 = 1549205500(0x5c56fffc, float:2.4206841E17)
            if (r2 == r3) goto L2d
            goto L43
        L2d:
            java.lang.String r2 = "userRecord"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L7b
            if (r2 == 0) goto L43
            r2 = 0
            goto L44
        L38:
            java.lang.String r2 = "validTip"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L7b
            if (r2 == 0) goto L43
            r2 = r4
            goto L44
        L43:
            r2 = -1
        L44:
            if (r2 == 0) goto L62
            if (r2 == r4) goto L49
            goto L11
        L49:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L7b
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L7b
            if (r2 == 0) goto L11
            wq4.c2 r2 = new wq4.c2     // Catch: java.lang.Exception -> L7b
            r2.<init>()     // Catch: java.lang.Exception -> L7b
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L7b
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L7b
            r5.f400474e = r2     // Catch: java.lang.Exception -> L7b
            goto L11
        L62:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L7b
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L7b
            if (r2 == 0) goto L11
            wq4.g2 r2 = new wq4.g2     // Catch: java.lang.Exception -> L7b
            r2.<init>()     // Catch: java.lang.Exception -> L7b
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L7b
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L7b
            r5.f400473d = r2     // Catch: java.lang.Exception -> L7b
            goto L11
        L7b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.h2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            g2 g2Var = this.f400473d;
            if (g2Var != null) {
                aVar.i(1, g2Var.computeSize());
                this.f400473d.writeFields(aVar);
            }
            c2 c2Var = this.f400474e;
            if (c2Var != null) {
                aVar.i(2, c2Var.computeSize());
                this.f400474e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            g2 g2Var2 = this.f400473d;
            int i17 = g2Var2 != null ? 0 + gl5.a.i(1, g2Var2.computeSize()) : 0;
            c2 c2Var2 = this.f400474e;
            return c2Var2 != null ? i17 + gl5.a.i(2, c2Var2.computeSize()) : i17;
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
        h2 h2Var = (h2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                g2 g2Var3 = new g2();
                if (bArr != null && bArr.length > 0) {
                    g2Var3.parseFrom(bArr);
                }
                h2Var.f400473d = g2Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            c2 c2Var3 = new c2();
            if (bArr2 != null && bArr2.length > 0) {
                c2Var3.parseFrom(bArr2);
            }
            h2Var.f400474e = c2Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            g2 g2Var = this.f400473d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "userRecord", g2Var, false);
            eVar.d(jSONObject, "validTip", this.f400474e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
