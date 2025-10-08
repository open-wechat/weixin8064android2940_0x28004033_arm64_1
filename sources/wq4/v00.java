package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class v00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f412134d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f412135e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f412136f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f412137g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v00)) {
            return false;
        }
        v00 v00Var = (v00) fVar;
        return oy0.f.a(Boolean.valueOf(this.f412134d), Boolean.valueOf(v00Var.f412134d)) && oy0.f.a(this.f412135e, v00Var.f412135e) && oy0.f.a(this.f412136f, v00Var.f412136f) && oy0.f.a(this.f412137g, v00Var.f412137g);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r8) {
        /*
            r7 = this;
            if (r8 == 0) goto Le3
            java.lang.String r0 = ""
            if (r0 != r8) goto L8
            goto Le3
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Le3
            r0.<init>(r8)     // Catch: java.lang.Exception -> Le3
            java.util.Iterator r8 = r0.keys()     // Catch: java.lang.Exception -> Le3
        L11:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> Le3
            if (r1 == 0) goto Le3
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Exception -> Le3
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Le3
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Le3
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            switch(r2) {
                case -1354792126: goto L47;
                case -1298848381: goto L3d;
                case -1220066020: goto L33;
                case 64241494: goto L29;
                default: goto L28;
            }     // Catch: java.lang.Exception -> Le3
        L28:
            goto L51
        L29:
            java.lang.String r2 = "clear_tab_type"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le3
            if (r2 == 0) goto L51
            r2 = r6
            goto L52
        L33:
            java.lang.String r2 = "clear_ctrl_type"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le3
            if (r2 == 0) goto L51
            r2 = r4
            goto L52
        L3d:
            java.lang.String r2 = "enable"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le3
            if (r2 == 0) goto L51
            r2 = r5
            goto L52
        L47:
            java.lang.String r2 = "config"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le3
            if (r2 == 0) goto L51
            r2 = r3
            goto L52
        L51:
            r2 = -1
        L52:
            if (r2 == 0) goto Ld5
            if (r2 == r6) goto Laf
            if (r2 == r4) goto L89
            if (r2 == r3) goto L5b
            goto L11
        L5b:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Le3
            boolean r2 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Le3
            if (r2 == 0) goto L11
            org.json.JSONArray r1 = (org.json.JSONArray) r1     // Catch: java.lang.Exception -> Le3
        L65:
            int r2 = r1.length()     // Catch: java.lang.Exception -> Le3
            if (r5 >= r2) goto L11
            java.lang.Object r2 = r1.get(r5)     // Catch: java.lang.Exception -> Le3
            boolean r3 = r2 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Le3
            if (r3 == 0) goto L86
            java.util.LinkedList r3 = r7.f412137g     // Catch: java.lang.Exception -> Le3
            wq4.u00 r4 = new wq4.u00     // Catch: java.lang.Exception -> Le3
            r4.<init>()     // Catch: java.lang.Exception -> Le3
            org.json.JSONObject r2 = (org.json.JSONObject) r2     // Catch: java.lang.Exception -> Le3
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Le3
            r4.fromJson(r2)     // Catch: java.lang.Exception -> Le3
            r3.add(r4)     // Catch: java.lang.Exception -> Le3
        L86:
            int r5 = r5 + 1
            goto L65
        L89:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Le3
            boolean r2 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Le3
            if (r2 == 0) goto L11
            org.json.JSONArray r1 = (org.json.JSONArray) r1     // Catch: java.lang.Exception -> Le3
        L93:
            int r2 = r1.length()     // Catch: java.lang.Exception -> Le3
            if (r5 >= r2) goto L11
            java.util.LinkedList r2 = r7.f412136f     // Catch: java.lang.Exception -> Le3
            java.lang.Object r3 = r1.get(r5)     // Catch: java.lang.Exception -> Le3
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Exception -> Le3
            int r3 = r3.intValue()     // Catch: java.lang.Exception -> Le3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> Le3
            r2.add(r3)     // Catch: java.lang.Exception -> Le3
            int r5 = r5 + 1
            goto L93
        Laf:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Le3
            boolean r2 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Exception -> Le3
            if (r2 == 0) goto L11
            org.json.JSONArray r1 = (org.json.JSONArray) r1     // Catch: java.lang.Exception -> Le3
        Lb9:
            int r2 = r1.length()     // Catch: java.lang.Exception -> Le3
            if (r5 >= r2) goto L11
            java.util.LinkedList r2 = r7.f412135e     // Catch: java.lang.Exception -> Le3
            java.lang.Object r3 = r1.get(r5)     // Catch: java.lang.Exception -> Le3
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Exception -> Le3
            int r3 = r3.intValue()     // Catch: java.lang.Exception -> Le3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> Le3
            r2.add(r3)     // Catch: java.lang.Exception -> Le3
            int r5 = r5 + 1
            goto Lb9
        Ld5:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Le3
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Exception -> Le3
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Exception -> Le3
            r7.f412134d = r1     // Catch: java.lang.Exception -> Le3
            goto L11
        Le3:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.v00.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412137g;
        LinkedList linkedList2 = this.f412136f;
        LinkedList linkedList3 = this.f412135e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f412134d);
            aVar.g(2, 2, linkedList3);
            aVar.g(3, 2, linkedList2);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f412134d) + 0 + gl5.a.g(2, 2, linkedList3) + gl5.a.g(3, 2, linkedList2) + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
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
        v00 v00Var = (v00) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            v00Var.f412134d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            v00Var.f412135e.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue == 3) {
            v00Var.f412136f.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            u00 u00Var = new u00();
            if (bArr2 != null && bArr2.length > 0) {
                u00Var.parseFrom(bArr2);
            }
            v00Var.f412137g.add(u00Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean boolValueOf = Boolean.valueOf(this.f412134d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "enable", boolValueOf, true);
            eVar.d(jSONObject, "clear_tab_type", this.f412135e, true);
            eVar.d(jSONObject, "clear_ctrl_type", this.f412136f, true);
            eVar.d(jSONObject, "config", this.f412137g, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
