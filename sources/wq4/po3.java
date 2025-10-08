package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class po3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407543d;

    /* renamed from: e, reason: collision with root package name */
    public wo3 f407544e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof po3)) {
            return false;
        }
        po3 po3Var = (po3) fVar;
        return oy0.f.a(this.f407543d, po3Var.f407543d) && oy0.f.a(this.f407544e, po3Var.f407544e);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L68
            java.lang.String r0 = ""
            if (r0 != r6) goto L7
            goto L68
        L7:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L68
            r0.<init>(r6)     // Catch: java.lang.Exception -> L68
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L68
        L10:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L68
            if (r1 == 0) goto L68
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L68
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L68
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L68
            r3 = -1545796299(0xffffffffa3dd0535, float:-2.3963073E-17)
            r4 = 1
            if (r2 == r3) goto L36
            r3 = -737588055(0xffffffffd4094ca9, float:-2.3587867E12)
            if (r2 == r3) goto L2c
            goto L40
        L2c:
            java.lang.String r2 = "icon_url"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L68
            if (r2 == 0) goto L40
            r2 = r4
            goto L41
        L36:
            java.lang.String r2 = "icon_image_key"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L68
            if (r2 == 0) goto L40
            r2 = 0
            goto L41
        L40:
            r2 = -1
        L41:
            if (r2 == 0) goto L5f
            if (r2 == r4) goto L46
            goto L10
        L46:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L68
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L68
            if (r2 == 0) goto L10
            wq4.wo3 r2 = new wq4.wo3     // Catch: java.lang.Exception -> L68
            r2.<init>()     // Catch: java.lang.Exception -> L68
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L68
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L68
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L68
            r5.f407544e = r2     // Catch: java.lang.Exception -> L68
            goto L10
        L5f:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L68
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L68
            r5.f407543d = r1     // Catch: java.lang.Exception -> L68
            goto L10
        L68:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.po3.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407543d;
            if (str != null) {
                aVar.j(1, str);
            }
            wo3 wo3Var = this.f407544e;
            if (wo3Var != null) {
                aVar.i(2, wo3Var.computeSize());
                this.f407544e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f407543d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            wo3 wo3Var2 = this.f407544e;
            return wo3Var2 != null ? iJ + gl5.a.i(2, wo3Var2.computeSize()) : iJ;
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
        po3 po3Var = (po3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            po3Var.f407543d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            wo3 wo3Var3 = new wo3();
            if (bArr != null && bArr.length > 0) {
                wo3Var3.parseFrom(bArr);
            }
            po3Var.f407544e = wo3Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f407543d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "icon_image_key", str, true);
            eVar.d(jSONObject, "icon_url", this.f407544e, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
