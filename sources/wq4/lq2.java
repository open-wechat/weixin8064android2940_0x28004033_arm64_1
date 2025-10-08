package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class lq2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f404318d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public zj3 f404319e;

    /* renamed from: f, reason: collision with root package name */
    public zj3 f404320f;

    /* renamed from: g, reason: collision with root package name */
    public vf4 f404321g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lq2)) {
            return false;
        }
        lq2 lq2Var = (lq2) fVar;
        return oy0.f.a(this.f404318d, lq2Var.f404318d) && oy0.f.a(this.f404319e, lq2Var.f404319e) && oy0.f.a(this.f404320f, lq2Var.f404320f) && oy0.f.a(this.f404321g, lq2Var.f404321g);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r8) throws org.json.JSONException {
        /*
            r7 = this;
            if (r8 == 0) goto Ld5
            java.lang.String r0 = ""
            if (r0 != r8) goto L8
            goto Ld5
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Ld5
            r0.<init>(r8)     // Catch: java.lang.Exception -> Ld5
            java.util.Iterator r8 = r0.keys()     // Catch: java.lang.Exception -> Ld5
        L11:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> Ld5
            if (r1 == 0) goto Ld5
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Exception -> Ld5
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Ld5
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Ld5
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r2) {
                case -382202216: goto L47;
                case 104993457: goto L3d;
                case 405921849: goto L33;
                case 759428452: goto L29;
                default: goto L28;
            }     // Catch: java.lang.Exception -> Ld5
        L28:
            goto L51
        L29:
            java.lang.String r2 = "thumbnail_attr"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Ld5
            if (r2 == 0) goto L51
            r2 = r5
            goto L52
        L33:
            java.lang.String r2 = "multi_level_dsl_render"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Ld5
            if (r2 == 0) goto L51
            r2 = r4
            goto L52
        L3d:
            java.lang.String r2 = "nodes"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Ld5
            if (r2 == 0) goto L51
            r2 = r3
            goto L52
        L47:
            java.lang.String r2 = "orignal_attr"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Ld5
            if (r2 == 0) goto L51
            r2 = r6
            goto L52
        L51:
            r2 = -1
        L52:
            if (r2 == 0) goto La7
            if (r2 == r6) goto L8d
            if (r2 == r5) goto L74
            if (r2 == r4) goto L5b
            goto L11
        L5b:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Ld5
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Ld5
            if (r2 == 0) goto L11
            wq4.vf4 r2 = new wq4.vf4     // Catch: java.lang.Exception -> Ld5
            r2.<init>()     // Catch: java.lang.Exception -> Ld5
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Ld5
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Ld5
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Ld5
            r7.f404321g = r2     // Catch: java.lang.Exception -> Ld5
            goto L11
        L74:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Ld5
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Ld5
            if (r2 == 0) goto L11
            wq4.zj3 r2 = new wq4.zj3     // Catch: java.lang.Exception -> Ld5
            r2.<init>()     // Catch: java.lang.Exception -> Ld5
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Ld5
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Ld5
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Ld5
            r7.f404320f = r2     // Catch: java.lang.Exception -> Ld5
            goto L11
        L8d:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Ld5
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Ld5
            if (r2 == 0) goto L11
            wq4.zj3 r2 = new wq4.zj3     // Catch: java.lang.Exception -> Ld5
            r2.<init>()     // Catch: java.lang.Exception -> Ld5
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Ld5
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Ld5
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Ld5
            r7.f404319e = r2     // Catch: java.lang.Exception -> Ld5
            goto L11
        La7:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Ld5
            boolean r2 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Ld5
            if (r2 == 0) goto L11
            org.json.JSONArray r1 = (org.json.JSONArray) r1     // Catch: java.lang.Exception -> Ld5
        Lb1:
            int r2 = r1.length()     // Catch: java.lang.Exception -> Ld5
            if (r3 >= r2) goto L11
            java.lang.Object r2 = r1.get(r3)     // Catch: java.lang.Exception -> Ld5
            boolean r4 = r2 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Ld5
            if (r4 == 0) goto Ld2
            java.util.LinkedList r4 = r7.f404318d     // Catch: java.lang.Exception -> Ld5
            wq4.zc5 r5 = new wq4.zc5     // Catch: java.lang.Exception -> Ld5
            r5.<init>()     // Catch: java.lang.Exception -> Ld5
            org.json.JSONObject r2 = (org.json.JSONObject) r2     // Catch: java.lang.Exception -> Ld5
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Ld5
            r5.fromJson(r2)     // Catch: java.lang.Exception -> Ld5
            r4.add(r5)     // Catch: java.lang.Exception -> Ld5
        Ld2:
            int r3 = r3 + 1
            goto Lb1
        Ld5:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.lq2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f404318d);
            zj3 zj3Var = this.f404319e;
            if (zj3Var != null) {
                aVar.i(2, zj3Var.computeSize());
                this.f404319e.writeFields(aVar);
            }
            zj3 zj3Var2 = this.f404320f;
            if (zj3Var2 != null) {
                aVar.i(3, zj3Var2.computeSize());
                this.f404320f.writeFields(aVar);
            }
            vf4 vf4Var = this.f404321g;
            if (vf4Var != null) {
                aVar.i(4, vf4Var.computeSize());
                this.f404321g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f404318d) + 0;
            zj3 zj3Var3 = this.f404319e;
            if (zj3Var3 != null) {
                iG += gl5.a.i(2, zj3Var3.computeSize());
            }
            zj3 zj3Var4 = this.f404320f;
            if (zj3Var4 != null) {
                iG += gl5.a.i(3, zj3Var4.computeSize());
            }
            vf4 vf4Var2 = this.f404321g;
            return vf4Var2 != null ? iG + gl5.a.i(4, vf4Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f404318d.clear();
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
        lq2 lq2Var = (lq2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                zc5 zc5Var = new zc5();
                if (bArr2 != null && bArr2.length > 0) {
                    zc5Var.parseFrom(bArr2);
                }
                lq2Var.f404318d.add(zc5Var);
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                zj3 zj3Var5 = new zj3();
                if (bArr3 != null && bArr3.length > 0) {
                    zj3Var5.parseFrom(bArr3);
                }
                lq2Var.f404319e = zj3Var5;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                zj3 zj3Var6 = new zj3();
                if (bArr4 != null && bArr4.length > 0) {
                    zj3Var6.parseFrom(bArr4);
                }
                lq2Var.f404320f = zj3Var6;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i26 = 0; i26 < size4; i26++) {
            byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
            vf4 vf4Var3 = new vf4();
            if (bArr5 != null && bArr5.length > 0) {
                vf4Var3.parseFrom(bArr5);
            }
            lq2Var.f404321g = vf4Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            LinkedList linkedList = this.f404318d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "nodes", linkedList, true);
            eVar.d(jSONObject, "orignal_attr", this.f404319e, true);
            eVar.d(jSONObject, "thumbnail_attr", this.f404320f, true);
            eVar.d(jSONObject, "multi_level_dsl_render", this.f404321g, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
