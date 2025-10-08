package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class l70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public lq2 f403811d;

    /* renamed from: e, reason: collision with root package name */
    public lq2 f403812e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l70)) {
            return false;
        }
        l70 l70Var = (l70) fVar;
        return oy0.f.a(this.f403811d, l70Var.f403811d) && oy0.f.a(this.f403812e, l70Var.f403812e);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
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
            r3 = -1803805057(0xffffffff947c1e7f, float:-1.2728763E-26)
            r4 = 1
            if (r2 == r3) goto L37
            r3 = -934592106(0xffffffffc84b4196, float:-208134.34)
            if (r2 == r3) goto L2d
            goto L41
        L2d:
            java.lang.String r2 = "render"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L79
            if (r2 == 0) goto L41
            r2 = 0
            goto L42
        L37:
            java.lang.String r2 = "dark_render"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L79
            if (r2 == 0) goto L41
            r2 = r4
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
            wq4.lq2 r2 = new wq4.lq2     // Catch: java.lang.Exception -> L79
            r2.<init>()     // Catch: java.lang.Exception -> L79
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L79
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L79
            r5.f403812e = r2     // Catch: java.lang.Exception -> L79
            goto L11
        L60:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L79
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L79
            if (r2 == 0) goto L11
            wq4.lq2 r2 = new wq4.lq2     // Catch: java.lang.Exception -> L79
            r2.<init>()     // Catch: java.lang.Exception -> L79
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L79
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L79
            r5.f403811d = r2     // Catch: java.lang.Exception -> L79
            goto L11
        L79:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.l70.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            lq2 lq2Var = this.f403811d;
            if (lq2Var != null) {
                aVar.i(1, lq2Var.computeSize());
                this.f403811d.writeFields(aVar);
            }
            lq2 lq2Var2 = this.f403812e;
            if (lq2Var2 != null) {
                aVar.i(2, lq2Var2.computeSize());
                this.f403812e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            lq2 lq2Var3 = this.f403811d;
            int i17 = lq2Var3 != null ? 0 + gl5.a.i(1, lq2Var3.computeSize()) : 0;
            lq2 lq2Var4 = this.f403812e;
            return lq2Var4 != null ? i17 + gl5.a.i(2, lq2Var4.computeSize()) : i17;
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
        l70 l70Var = (l70) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                lq2 lq2Var5 = new lq2();
                if (bArr != null && bArr.length > 0) {
                    lq2Var5.parseFrom(bArr);
                }
                l70Var.f403811d = lq2Var5;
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
            lq2 lq2Var6 = new lq2();
            if (bArr2 != null && bArr2.length > 0) {
                lq2Var6.parseFrom(bArr2);
            }
            l70Var.f403812e = lq2Var6;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            lq2 lq2Var = this.f403811d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "render", lq2Var, true);
            eVar.d(jSONObject, "dark_render", this.f403812e, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
