package wq4;

import com.tencent.tav.core.AssetExtension;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class xc5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public p50 f414207d;

    /* renamed from: e */
    public p50 f414208e;

    /* renamed from: f */
    public p50 f414209f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xc5)) {
            return false;
        }
        xc5 xc5Var = (xc5) fVar;
        return oy0.f.a(this.f414207d, xc5Var.f414207d) && oy0.f.a(this.f414208e, xc5Var.f414208e) && oy0.f.a(this.f414209f, xc5Var.f414209f);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0051  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) {
        /*
            r6 = this;
            if (r7 == 0) goto La5
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto La5
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> La5
            r0.<init>(r7)     // Catch: java.lang.Exception -> La5
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> La5
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> La5
            if (r1 == 0) goto La5
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> La5
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> La5
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> La5
            r3 = -1335224239(0xffffffffb06a1851, float:-8.516326E-10)
            r4 = 2
            r5 = 1
            if (r2 == r3) goto L47
            r3 = 1330532588(0x4f4e50ec, float:3.4614098E9)
            if (r2 == r3) goto L3d
            r3 = 1379043793(0x523289d1, float:1.9170409E11)
            if (r2 == r3) goto L33
            goto L51
        L33:
            java.lang.String r2 = "original"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> La5
            if (r2 == 0) goto L51
            r2 = 0
            goto L52
        L3d:
            java.lang.String r2 = "thumbnail"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> La5
            if (r2 == 0) goto L51
            r2 = r5
            goto L52
        L47:
            java.lang.String r2 = "detail"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> La5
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
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> La5
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> La5
            if (r2 == 0) goto L11
            wq4.p50 r2 = new wq4.p50     // Catch: java.lang.Exception -> La5
            r2.<init>()     // Catch: java.lang.Exception -> La5
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> La5
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> La5
            r2.fromJson(r1)     // Catch: java.lang.Exception -> La5
            r6.f414209f = r2     // Catch: java.lang.Exception -> La5
            goto L11
        L72:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> La5
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> La5
            if (r2 == 0) goto L11
            wq4.p50 r2 = new wq4.p50     // Catch: java.lang.Exception -> La5
            r2.<init>()     // Catch: java.lang.Exception -> La5
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> La5
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> La5
            r2.fromJson(r1)     // Catch: java.lang.Exception -> La5
            r6.f414208e = r2     // Catch: java.lang.Exception -> La5
            goto L11
        L8b:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> La5
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> La5
            if (r2 == 0) goto L11
            wq4.p50 r2 = new wq4.p50     // Catch: java.lang.Exception -> La5
            r2.<init>()     // Catch: java.lang.Exception -> La5
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> La5
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> La5
            r2.fromJson(r1)     // Catch: java.lang.Exception -> La5
            r6.f414207d = r2     // Catch: java.lang.Exception -> La5
            goto L11
        La5:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.xc5.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            p50 p50Var = this.f414207d;
            if (p50Var != null) {
                aVar.i(1, p50Var.computeSize());
                this.f414207d.writeFields(aVar);
            }
            p50 p50Var2 = this.f414208e;
            if (p50Var2 != null) {
                aVar.i(2, p50Var2.computeSize());
                this.f414208e.writeFields(aVar);
            }
            p50 p50Var3 = this.f414209f;
            if (p50Var3 != null) {
                aVar.i(3, p50Var3.computeSize());
                this.f414209f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            p50 p50Var4 = this.f414207d;
            int i17 = p50Var4 != null ? 0 + gl5.a.i(1, p50Var4.computeSize()) : 0;
            p50 p50Var5 = this.f414208e;
            if (p50Var5 != null) {
                i17 += gl5.a.i(2, p50Var5.computeSize());
            }
            p50 p50Var6 = this.f414209f;
            return p50Var6 != null ? i17 + gl5.a.i(3, p50Var6.computeSize()) : i17;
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
        xc5 xc5Var = (xc5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                p50 p50Var7 = new p50();
                if (bArr != null && bArr.length > 0) {
                    p50Var7.parseFrom(bArr);
                }
                xc5Var.f414207d = p50Var7;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                p50 p50Var8 = new p50();
                if (bArr2 != null && bArr2.length > 0) {
                    p50Var8.parseFrom(bArr2);
                }
                xc5Var.f414208e = p50Var8;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            p50 p50Var9 = new p50();
            if (bArr3 != null && bArr3.length > 0) {
                p50Var9.parseFrom(bArr3);
            }
            xc5Var.f414209f = p50Var9;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            p50 p50Var = this.f414207d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "original", p50Var, true);
            eVar.d(jSONObject, AssetExtension.SCENE_THUMBNAIL, this.f414208e, true);
            eVar.d(jSONObject, "detail", this.f414209f, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
