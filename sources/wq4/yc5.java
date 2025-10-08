package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class yc5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415106d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f415107e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public zj3 f415108f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yc5)) {
            return false;
        }
        yc5 yc5Var = (yc5) fVar;
        return oy0.f.a(this.f415106d, yc5Var.f415106d) && oy0.f.a(this.f415107e, yc5Var.f415107e) && oy0.f.a(this.f415108f, yc5Var.f415108f);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r8) throws org.json.JSONException {
        /*
            r7 = this;
            if (r8 == 0) goto Lab
            java.lang.String r0 = ""
            if (r0 != r8) goto L8
            goto Lab
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lab
            r0.<init>(r8)     // Catch: java.lang.Exception -> Lab
            java.util.Iterator r8 = r0.keys()     // Catch: java.lang.Exception -> Lab
        L11:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> Lab
            if (r1 == 0) goto Lab
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Exception -> Lab
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lab
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Lab
            r3 = -842048243(0xffffffffcdcf5d0d, float:-4.3487274E8)
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == r3) goto L48
            r3 = 104993457(0x64212b1, float:3.6501077E-35)
            if (r2 == r3) goto L3e
            r3 = 830678078(0x3183243e, float:3.816722E-9)
            if (r2 == r3) goto L34
            goto L52
        L34:
            java.lang.String r2 = "render_strategy_id"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lab
            if (r2 == 0) goto L52
            r2 = r4
            goto L53
        L3e:
            java.lang.String r2 = "nodes"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lab
            if (r2 == 0) goto L52
            r2 = r6
            goto L53
        L48:
            java.lang.String r2 = "global_attr"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lab
            if (r2 == 0) goto L52
            r2 = r5
            goto L53
        L52:
            r2 = -1
        L53:
            if (r2 == 0) goto La1
            if (r2 == r6) goto L73
            if (r2 == r5) goto L5a
            goto L11
        L5a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lab
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lab
            if (r2 == 0) goto L11
            wq4.zj3 r2 = new wq4.zj3     // Catch: java.lang.Exception -> Lab
            r2.<init>()     // Catch: java.lang.Exception -> Lab
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lab
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lab
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Lab
            r7.f415108f = r2     // Catch: java.lang.Exception -> Lab
            goto L11
        L73:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lab
            boolean r2 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Lab
            if (r2 == 0) goto L11
            org.json.JSONArray r1 = (org.json.JSONArray) r1     // Catch: java.lang.Exception -> Lab
        L7d:
            int r2 = r1.length()     // Catch: java.lang.Exception -> Lab
            if (r4 >= r2) goto L11
            java.lang.Object r2 = r1.get(r4)     // Catch: java.lang.Exception -> Lab
            boolean r3 = r2 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lab
            if (r3 == 0) goto L9e
            java.util.LinkedList r3 = r7.f415107e     // Catch: java.lang.Exception -> Lab
            wq4.zc5 r5 = new wq4.zc5     // Catch: java.lang.Exception -> Lab
            r5.<init>()     // Catch: java.lang.Exception -> Lab
            org.json.JSONObject r2 = (org.json.JSONObject) r2     // Catch: java.lang.Exception -> Lab
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Lab
            r5.fromJson(r2)     // Catch: java.lang.Exception -> Lab
            r3.add(r5)     // Catch: java.lang.Exception -> Lab
        L9e:
            int r4 = r4 + 1
            goto L7d
        La1:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lab
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lab
            r7.f415106d = r1     // Catch: java.lang.Exception -> Lab
            goto L11
        Lab:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.yc5.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415107e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415106d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            zj3 zj3Var = this.f415108f;
            if (zj3Var != null) {
                aVar.i(3, zj3Var.computeSize());
                this.f415108f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f415106d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, linkedList);
            zj3 zj3Var2 = this.f415108f;
            return zj3Var2 != null ? iJ + gl5.a.i(3, zj3Var2.computeSize()) : iJ;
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
        yc5 yc5Var = (yc5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yc5Var.f415106d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                zc5 zc5Var = new zc5();
                if (bArr2 != null && bArr2.length > 0) {
                    zc5Var.parseFrom(bArr2);
                }
                yc5Var.f415107e.add(zc5Var);
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            zj3 zj3Var3 = new zj3();
            if (bArr3 != null && bArr3.length > 0) {
                zj3Var3.parseFrom(bArr3);
            }
            yc5Var.f415108f = zj3Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f415106d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "render_strategy_id", str, true);
            eVar.d(jSONObject, "nodes", this.f415107e, true);
            eVar.d(jSONObject, "global_attr", this.f415108f, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
