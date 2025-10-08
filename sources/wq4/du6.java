package wq4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class du6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397646d;

    /* renamed from: e, reason: collision with root package name */
    public int f397647e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397648f;

    /* renamed from: g, reason: collision with root package name */
    public String f397649g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof du6)) {
            return false;
        }
        du6 du6Var = (du6) fVar;
        return oy0.f.a(this.f397646d, du6Var.f397646d) && oy0.f.a(Integer.valueOf(this.f397647e), Integer.valueOf(du6Var.f397647e)) && oy0.f.a(this.f397648f, du6Var.f397648f) && oy0.f.a(this.f397649g, du6Var.f397649g);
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
            if (r8 == 0) goto L8f
            java.lang.String r0 = ""
            if (r0 != r8) goto L8
            goto L8f
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L8f
            r0.<init>(r8)     // Catch: java.lang.Exception -> L8f
            java.util.Iterator r8 = r0.keys()     // Catch: java.lang.Exception -> L8f
        L11:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> L8f
            if (r1 == 0) goto L8f
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Exception -> L8f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L8f
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L8f
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r2) {
                case -1815507339: goto L47;
                case -102469055: goto L3d;
                case 3433509: goto L33;
                case 93029116: goto L29;
                default: goto L28;
            }     // Catch: java.lang.Exception -> L8f
        L28:
            goto L51
        L29:
            java.lang.String r2 = "appid"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8f
            if (r2 == 0) goto L51
            r2 = r3
            goto L52
        L33:
            java.lang.String r2 = "path"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8f
            if (r2 == 0) goto L51
            r2 = r4
            goto L52
        L3d:
            java.lang.String r2 = "version_type"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8f
            if (r2 == 0) goto L51
            r2 = r6
            goto L52
        L47:
            java.lang.String r2 = "data_buffer"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8f
            if (r2 == 0) goto L51
            r2 = r5
            goto L52
        L51:
            r2 = -1
        L52:
            if (r2 == 0) goto L86
            if (r2 == r6) goto L79
            if (r2 == r5) goto L64
            if (r2 == r4) goto L5b
            goto L11
        L5b:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L8f
            r7.f397649g = r1     // Catch: java.lang.Exception -> L8f
            goto L11
        L64:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8f
            boolean r2 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> L8f
            if (r2 == 0) goto L11
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L8f
            byte[] r1 = android.util.Base64.decode(r1, r3)     // Catch: java.lang.Exception -> L8f
            com.tencent.mm.protobuf.g r1 = com.tencent.mm.protobuf.g.b(r1)     // Catch: java.lang.Exception -> L8f
            r7.f397648f = r1     // Catch: java.lang.Exception -> L8f
            goto L11
        L79:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8f
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L8f
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L8f
            r7.f397647e = r1     // Catch: java.lang.Exception -> L8f
            goto L11
        L86:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L8f
            r7.f397646d = r1     // Catch: java.lang.Exception -> L8f
            goto L11
        L8f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.du6.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397646d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f397647e);
            com.tencent.mm.protobuf.g gVar = this.f397648f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            String str2 = this.f397649g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f397646d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f397647e);
            com.tencent.mm.protobuf.g gVar2 = this.f397648f;
            if (gVar2 != null) {
                iJ += gl5.a.b(3, gVar2);
            }
            String str4 = this.f397649g;
            return str4 != null ? iJ + gl5.a.j(4, str4) : iJ;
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
        du6 du6Var = (du6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            du6Var.f397646d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            du6Var.f397647e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            du6Var.f397648f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        du6Var.f397649g = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f397646d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "appid", str, true);
            eVar.d(jSONObject, "version_type", Integer.valueOf(this.f397647e), true);
            eVar.d(jSONObject, "data_buffer", this.f397648f, true);
            eVar.d(jSONObject, ConstantsKinda.INTENT_LITEAPP_PATH, this.f397649g, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
