package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class hq2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f400960d;

    /* renamed from: e */
    public kr2 f400961e;

    /* renamed from: f */
    public int f400962f;

    /* renamed from: g */
    public long f400963g;

    /* renamed from: h */
    public String f400964h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hq2)) {
            return false;
        }
        hq2 hq2Var = (hq2) fVar;
        return oy0.f.a(Integer.valueOf(this.f400960d), Integer.valueOf(hq2Var.f400960d)) && oy0.f.a(this.f400961e, hq2Var.f400961e) && oy0.f.a(Integer.valueOf(this.f400962f), Integer.valueOf(hq2Var.f400962f)) && oy0.f.a(Long.valueOf(this.f400963g), Long.valueOf(hq2Var.f400963g)) && oy0.f.a(this.f400964h, hq2Var.f400964h);
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x005b  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r8) {
        /*
            r7 = this;
            if (r8 == 0) goto Lac
            java.lang.String r0 = ""
            if (r0 != r8) goto L8
            goto Lac
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lac
            r0.<init>(r8)     // Catch: java.lang.Exception -> Lac
            java.util.Iterator r8 = r0.keys()     // Catch: java.lang.Exception -> Lac
        L11:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> Lac
            if (r1 == 0) goto Lac
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Exception -> Lac
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lac
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Lac
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r2) {
                case -1903650640: goto L51;
                case -1310739582: goto L47;
                case -883261635: goto L3d;
                case 266611646: goto L33;
                case 497087130: goto L29;
                default: goto L28;
            }     // Catch: java.lang.Exception -> Lac
        L28:
            goto L5b
        L29:
            java.lang.String r2 = "show_reddot"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lac
            if (r2 == 0) goto L5b
            r2 = 0
            goto L5c
        L33:
            java.lang.String r2 = "tab_tips_object_id"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lac
            if (r2 == 0) goto L5b
            r2 = r4
            goto L5c
        L3d:
            java.lang.String r2 = "show_seconds"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lac
            if (r2 == 0) goto L5b
            r2 = r5
            goto L5c
        L47:
            java.lang.String r2 = "tips_id"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lac
            if (r2 == 0) goto L5b
            r2 = r3
            goto L5c
        L51:
            java.lang.String r2 = "show_info"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lac
            if (r2 == 0) goto L5b
            r2 = r6
            goto L5c
        L5b:
            r2 = -1
        L5c:
            if (r2 == 0) goto L9e
            if (r2 == r6) goto L84
            if (r2 == r5) goto L77
            if (r2 == r4) goto L70
            if (r2 == r3) goto L67
            goto L11
        L67:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lac
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lac
            r7.f400964h = r1     // Catch: java.lang.Exception -> Lac
            goto L11
        L70:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Lac
            r7.f400963g = r1     // Catch: java.lang.Exception -> Lac
            goto L11
        L77:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lac
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> Lac
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> Lac
            r7.f400962f = r1     // Catch: java.lang.Exception -> Lac
            goto L11
        L84:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lac
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lac
            if (r2 == 0) goto L11
            wq4.kr2 r2 = new wq4.kr2     // Catch: java.lang.Exception -> Lac
            r2.<init>()     // Catch: java.lang.Exception -> Lac
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lac
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lac
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Lac
            r7.f400961e = r2     // Catch: java.lang.Exception -> Lac
            goto L11
        L9e:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lac
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> Lac
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> Lac
            r7.f400960d = r1     // Catch: java.lang.Exception -> Lac
            goto L11
        Lac:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.hq2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f400960d);
            kr2 kr2Var = this.f400961e;
            if (kr2Var != null) {
                aVar.i(2, kr2Var.computeSize());
                this.f400961e.writeFields(aVar);
            }
            aVar.e(3, this.f400962f);
            aVar.h(4, this.f400963g);
            String str = this.f400964h;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f400960d) + 0;
            kr2 kr2Var2 = this.f400961e;
            if (kr2Var2 != null) {
                iE += gl5.a.i(2, kr2Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(3, this.f400962f) + gl5.a.h(4, this.f400963g);
            String str2 = this.f400964h;
            return str2 != null ? iE2 + gl5.a.j(5, str2) : iE2;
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
        hq2 hq2Var = (hq2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hq2Var.f400960d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                hq2Var.f400962f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                hq2Var.f400963g = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            hq2Var.f400964h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            kr2 kr2Var3 = new kr2();
            if (bArr != null && bArr.length > 0) {
                kr2Var3.parseFrom(bArr);
            }
            hq2Var.f400961e = kr2Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f400960d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "show_reddot", numValueOf, true);
            eVar.d(jSONObject, "show_info", this.f400961e, true);
            eVar.d(jSONObject, "show_seconds", Integer.valueOf(this.f400962f), true);
            eVar.d(jSONObject, "tab_tips_object_id", Long.valueOf(this.f400963g), true);
            eVar.d(jSONObject, "tips_id", this.f400964h, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
