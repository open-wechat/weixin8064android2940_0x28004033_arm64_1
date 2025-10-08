package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class hh2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public dt5 f400792d;

    /* renamed from: e, reason: collision with root package name */
    public dt5 f400793e;

    /* renamed from: f, reason: collision with root package name */
    public long f400794f;

    /* renamed from: g, reason: collision with root package name */
    public fh2 f400795g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hh2)) {
            return false;
        }
        hh2 hh2Var = (hh2) fVar;
        return oy0.f.a(this.f400792d, hh2Var.f400792d) && oy0.f.a(this.f400793e, hh2Var.f400793e) && oy0.f.a(Long.valueOf(this.f400794f), Long.valueOf(hh2Var.f400794f)) && oy0.f.a(this.f400795g, hh2Var.f400795g);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) {
        /*
            r6 = this;
            if (r7 == 0) goto Lae
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto Lae
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lae
            r0.<init>(r7)     // Catch: java.lang.Exception -> Lae
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> Lae
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> Lae
            if (r1 == 0) goto Lae
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> Lae
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lae
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Lae
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r2) {
                case -2069530047: goto L46;
                case -1215479629: goto L3c;
                case 1663305917: goto L32;
                case 1794168423: goto L28;
                default: goto L27;
            }     // Catch: java.lang.Exception -> Lae
        L27:
            goto L50
        L28:
            java.lang.String r2 = "display_timing"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lae
            if (r2 == 0) goto L50
            r2 = r3
            goto L51
        L32:
            java.lang.String r2 = "bubble_show_info"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lae
            if (r2 == 0) goto L50
            r2 = r5
            goto L51
        L3c:
            java.lang.String r2 = "display_tab_flag"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lae
            if (r2 == 0) goto L50
            r2 = r4
            goto L51
        L46:
            java.lang.String r2 = "card_show_info"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lae
            if (r2 == 0) goto L50
            r2 = 0
            goto L51
        L50:
            r2 = -1
        L51:
            if (r2 == 0) goto L94
            if (r2 == r5) goto L7a
            if (r2 == r4) goto L73
            if (r2 == r3) goto L5a
            goto L11
        L5a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lae
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lae
            if (r2 == 0) goto L11
            wq4.fh2 r2 = new wq4.fh2     // Catch: java.lang.Exception -> Lae
            r2.<init>()     // Catch: java.lang.Exception -> Lae
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lae
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lae
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Lae
            r6.f400795g = r2     // Catch: java.lang.Exception -> Lae
            goto L11
        L73:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Lae
            r6.f400794f = r1     // Catch: java.lang.Exception -> Lae
            goto L11
        L7a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lae
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lae
            if (r2 == 0) goto L11
            wq4.dt5 r2 = new wq4.dt5     // Catch: java.lang.Exception -> Lae
            r2.<init>()     // Catch: java.lang.Exception -> Lae
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lae
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lae
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Lae
            r6.f400793e = r2     // Catch: java.lang.Exception -> Lae
            goto L11
        L94:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lae
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lae
            if (r2 == 0) goto L11
            wq4.dt5 r2 = new wq4.dt5     // Catch: java.lang.Exception -> Lae
            r2.<init>()     // Catch: java.lang.Exception -> Lae
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lae
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lae
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Lae
            r6.f400792d = r2     // Catch: java.lang.Exception -> Lae
            goto L11
        Lae:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.hh2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            dt5 dt5Var = this.f400792d;
            if (dt5Var != null) {
                aVar.i(1, dt5Var.computeSize());
                this.f400792d.writeFields(aVar);
            }
            dt5 dt5Var2 = this.f400793e;
            if (dt5Var2 != null) {
                aVar.i(2, dt5Var2.computeSize());
                this.f400793e.writeFields(aVar);
            }
            aVar.h(3, this.f400794f);
            fh2 fh2Var = this.f400795g;
            if (fh2Var != null) {
                aVar.i(4, fh2Var.computeSize());
                this.f400795g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            dt5 dt5Var3 = this.f400792d;
            int i17 = dt5Var3 != null ? 0 + gl5.a.i(1, dt5Var3.computeSize()) : 0;
            dt5 dt5Var4 = this.f400793e;
            if (dt5Var4 != null) {
                i17 += gl5.a.i(2, dt5Var4.computeSize());
            }
            int iH = i17 + gl5.a.h(3, this.f400794f);
            fh2 fh2Var2 = this.f400795g;
            return fh2Var2 != null ? iH + gl5.a.i(4, fh2Var2.computeSize()) : iH;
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
        hh2 hh2Var = (hh2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                dt5 dt5Var5 = new dt5();
                if (bArr != null && bArr.length > 0) {
                    dt5Var5.parseFrom(bArr);
                }
                hh2Var.f400792d = dt5Var5;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                dt5 dt5Var6 = new dt5();
                if (bArr2 != null && bArr2.length > 0) {
                    dt5Var6.parseFrom(bArr2);
                }
                hh2Var.f400793e = dt5Var6;
            }
            return 0;
        }
        if (iIntValue == 3) {
            hh2Var.f400794f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            fh2 fh2Var3 = new fh2();
            if (bArr3 != null && bArr3.length > 0) {
                fh2Var3.parseFrom(bArr3);
            }
            hh2Var.f400795g = fh2Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            dt5 dt5Var = this.f400792d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "card_show_info", dt5Var, true);
            eVar.d(jSONObject, "bubble_show_info", this.f400793e, true);
            eVar.d(jSONObject, "display_tab_flag", Long.valueOf(this.f400794f), true);
            eVar.d(jSONObject, "display_timing", this.f400795g, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
