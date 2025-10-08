package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class za6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f415900d;

    /* renamed from: e */
    public int f415901e;

    /* renamed from: f */
    public int f415902f;

    /* renamed from: g */
    public int f415903g;

    /* renamed from: h */
    public int f415904h;

    /* renamed from: i */
    public String f415905i;

    /* renamed from: m */
    public String f415906m;

    /* renamed from: n */
    public int f415907n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof za6)) {
            return false;
        }
        za6 za6Var = (za6) fVar;
        return oy0.f.a(Integer.valueOf(this.f415900d), Integer.valueOf(za6Var.f415900d)) && oy0.f.a(Integer.valueOf(this.f415901e), Integer.valueOf(za6Var.f415901e)) && oy0.f.a(Integer.valueOf(this.f415902f), Integer.valueOf(za6Var.f415902f)) && oy0.f.a(Integer.valueOf(this.f415903g), Integer.valueOf(za6Var.f415903g)) && oy0.f.a(Integer.valueOf(this.f415904h), Integer.valueOf(za6Var.f415904h)) && oy0.f.a(this.f415905i, za6Var.f415905i) && oy0.f.a(this.f415906m, za6Var.f415906m) && oy0.f.a(Integer.valueOf(this.f415907n), Integer.valueOf(za6Var.f415907n));
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0075  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r4) {
        /*
            r3 = this;
            if (r4 == 0) goto Le0
            java.lang.String r0 = ""
            if (r0 != r4) goto L8
            goto Le0
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Le0
            r0.<init>(r4)     // Catch: java.lang.Exception -> Le0
            java.util.Iterator r4 = r0.keys()     // Catch: java.lang.Exception -> Le0
        L11:
            boolean r1 = r4.hasNext()     // Catch: java.lang.Exception -> Le0
            if (r1 == 0) goto Le0
            java.lang.Object r1 = r4.next()     // Catch: java.lang.Exception -> Le0
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Le0
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Le0
            switch(r2) {
                case -1060440726: goto L6b;
                case -75725573: goto L61;
                case 530757060: goto L57;
                case 598087849: goto L4d;
                case 929118944: goto L43;
                case 1362967080: goto L39;
                case 1830371750: goto L2f;
                case 2022231724: goto L25;
                default: goto L24;
            }     // Catch: java.lang.Exception -> Le0
        L24:
            goto L75
        L25:
            java.lang.String r2 = "likely_defective"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le0
            if (r2 == 0) goto L75
            r2 = 3
            goto L76
        L2f:
            java.lang.String r2 = "original_check_sum"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le0
            if (r2 == 0) goto L75
            r2 = 5
            goto L76
        L39:
            java.lang.String r2 = "has_3d_layer"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le0
            if (r2 == 0) goto L75
            r2 = 7
            goto L76
        L43:
            java.lang.String r2 = "has_face_sticker"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le0
            if (r2 == 0) goto L75
            r2 = 1
            goto L76
        L4d:
            java.lang.String r2 = "has_overlay_sticker"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le0
            if (r2 == 0) goto L75
            r2 = 2
            goto L76
        L57:
            java.lang.String r2 = "has_storyline_edited"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le0
            if (r2 == 0) goto L75
            r2 = 4
            goto L76
        L61:
            java.lang.String r2 = "calculate_check_sum"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le0
            if (r2 == 0) goto L75
            r2 = 6
            goto L76
        L6b:
            java.lang.String r2 = "face_time_percentage"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le0
            if (r2 == 0) goto L75
            r2 = 0
            goto L76
        L75:
            r2 = -1
        L76:
            switch(r2) {
                case 0: goto Ld2;
                case 1: goto Lc4;
                case 2: goto Lb6;
                case 3: goto La8;
                case 4: goto L9a;
                case 5: goto L90;
                case 6: goto L87;
                case 7: goto L7a;
                default: goto L79;
            }     // Catch: java.lang.Exception -> Le0
        L79:
            goto L11
        L7a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Le0
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> Le0
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> Le0
            r3.f415907n = r1     // Catch: java.lang.Exception -> Le0
            goto L11
        L87:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Le0
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Le0
            r3.f415906m = r1     // Catch: java.lang.Exception -> Le0
            goto L11
        L90:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Le0
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Le0
            r3.f415905i = r1     // Catch: java.lang.Exception -> Le0
            goto L11
        L9a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Le0
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> Le0
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> Le0
            r3.f415904h = r1     // Catch: java.lang.Exception -> Le0
            goto L11
        La8:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Le0
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> Le0
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> Le0
            r3.f415903g = r1     // Catch: java.lang.Exception -> Le0
            goto L11
        Lb6:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Le0
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> Le0
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> Le0
            r3.f415902f = r1     // Catch: java.lang.Exception -> Le0
            goto L11
        Lc4:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Le0
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> Le0
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> Le0
            r3.f415901e = r1     // Catch: java.lang.Exception -> Le0
            goto L11
        Ld2:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Le0
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> Le0
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> Le0
            r3.f415900d = r1     // Catch: java.lang.Exception -> Le0
            goto L11
        Le0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.za6.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415900d);
            aVar.e(2, this.f415901e);
            aVar.e(3, this.f415902f);
            aVar.e(4, this.f415903g);
            aVar.e(5, this.f415904h);
            String str = this.f415905i;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f415906m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f415907n);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415900d) + 0 + gl5.a.e(2, this.f415901e) + gl5.a.e(3, this.f415902f) + gl5.a.e(4, this.f415903g) + gl5.a.e(5, this.f415904h);
            String str3 = this.f415905i;
            if (str3 != null) {
                iE += gl5.a.j(6, str3);
            }
            String str4 = this.f415906m;
            if (str4 != null) {
                iE += gl5.a.j(7, str4);
            }
            return iE + gl5.a.e(8, this.f415907n);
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
        za6 za6Var = (za6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                za6Var.f415900d = aVar3.g(iIntValue);
                return 0;
            case 2:
                za6Var.f415901e = aVar3.g(iIntValue);
                return 0;
            case 3:
                za6Var.f415902f = aVar3.g(iIntValue);
                return 0;
            case 4:
                za6Var.f415903g = aVar3.g(iIntValue);
                return 0;
            case 5:
                za6Var.f415904h = aVar3.g(iIntValue);
                return 0;
            case 6:
                za6Var.f415905i = aVar3.k(iIntValue);
                return 0;
            case 7:
                za6Var.f415906m = aVar3.k(iIntValue);
                return 0;
            case 8:
                za6Var.f415907n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f415900d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "face_time_percentage", numValueOf, false);
            eVar.d(jSONObject, "has_face_sticker", Integer.valueOf(this.f415901e), false);
            eVar.d(jSONObject, "has_overlay_sticker", Integer.valueOf(this.f415902f), false);
            eVar.d(jSONObject, "likely_defective", Integer.valueOf(this.f415903g), false);
            eVar.d(jSONObject, "has_storyline_edited", Integer.valueOf(this.f415904h), false);
            eVar.d(jSONObject, "original_check_sum", this.f415905i, false);
            eVar.d(jSONObject, "calculate_check_sum", this.f415906m, false);
            eVar.d(jSONObject, "has_3d_layer", Integer.valueOf(this.f415907n), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
