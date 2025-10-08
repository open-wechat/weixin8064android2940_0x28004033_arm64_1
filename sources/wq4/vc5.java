package wq4;

import com.tencent.midas.api.APMidasPayAPI;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class vc5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public o30 f412407d;

    /* renamed from: e */
    public pn f412408e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vc5)) {
            return false;
        }
        vc5 vc5Var = (vc5) fVar;
        return oy0.f.a(this.f412407d, vc5Var.f412407d) && oy0.f.a(this.f412408e, vc5Var.f412408e);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0041  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L79
            java.lang.String r0 = ""
            if (r0 != r6) goto L8
            goto L79
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L79
            r0.<init>(r6)     // Catch: java.lang.Exception -> L79
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L79
        L11:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L79
            if (r1 == 0) goto L79
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L79
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L79
            r3 = -1354814997(0xffffffffaf3f29eb, float:-1.7386241E-10)
            r4 = 1
            if (r2 == r3) goto L37
            r3 = -1146830912(0xffffffffbba4bfc0, float:-0.005027741)
            if (r2 == r3) goto L2d
            goto L41
        L2d:
            java.lang.String r2 = "business"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L79
            if (r2 == 0) goto L41
            r2 = r4
            goto L42
        L37:
            java.lang.String r2 = "common"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L79
            if (r2 == 0) goto L41
            r2 = 0
            goto L42
        L41:
            r2 = -1
        L42:
            if (r2 == 0) goto L60
            if (r2 == r4) goto L47
            goto L11
        L47:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L79
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L79
            if (r2 == 0) goto L11
            wq4.pn r2 = new wq4.pn     // Catch: java.lang.Exception -> L79
            r2.<init>()     // Catch: java.lang.Exception -> L79
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L79
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L79
            r5.f412408e = r2     // Catch: java.lang.Exception -> L79
            goto L11
        L60:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L79
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L79
            if (r2 == 0) goto L11
            wq4.o30 r2 = new wq4.o30     // Catch: java.lang.Exception -> L79
            r2.<init>()     // Catch: java.lang.Exception -> L79
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L79
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L79
            r5.f412407d = r2     // Catch: java.lang.Exception -> L79
            goto L11
        L79:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.vc5.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            o30 o30Var = this.f412407d;
            if (o30Var != null) {
                aVar.i(1, o30Var.computeSize());
                this.f412407d.writeFields(aVar);
            }
            pn pnVar = this.f412408e;
            if (pnVar != null) {
                aVar.i(2, pnVar.computeSize());
                this.f412408e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            o30 o30Var2 = this.f412407d;
            int i17 = o30Var2 != null ? 0 + gl5.a.i(1, o30Var2.computeSize()) : 0;
            pn pnVar2 = this.f412408e;
            return pnVar2 != null ? i17 + gl5.a.i(2, pnVar2.computeSize()) : i17;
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
        vc5 vc5Var = (vc5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                o30 o30Var3 = new o30();
                if (bArr != null && bArr.length > 0) {
                    o30Var3.parseFrom(bArr);
                }
                vc5Var.f412407d = o30Var3;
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
            pn pnVar3 = new pn();
            if (bArr2 != null && bArr2.length > 0) {
                pnVar3.parseFrom(bArr2);
            }
            vc5Var.f412408e = pnVar3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            o30 o30Var = this.f412407d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, APMidasPayAPI.ACCOUNT_TYPE_COMMON, o30Var, true);
            eVar.d(jSONObject, "business", this.f412408e, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
