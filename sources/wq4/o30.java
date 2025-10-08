package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class o30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406216d;

    /* renamed from: e, reason: collision with root package name */
    public wc5 f406217e;

    /* renamed from: f, reason: collision with root package name */
    public int f406218f;

    /* renamed from: g, reason: collision with root package name */
    public int f406219g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o30)) {
            return false;
        }
        o30 o30Var = (o30) fVar;
        return oy0.f.a(Integer.valueOf(this.f406216d), Integer.valueOf(o30Var.f406216d)) && oy0.f.a(this.f406217e, o30Var.f406217e) && oy0.f.a(Integer.valueOf(this.f406218f), Integer.valueOf(o30Var.f406218f)) && oy0.f.a(Integer.valueOf(this.f406219g), Integer.valueOf(o30Var.f406219g));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L9c
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto L9c
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L9c
            r0.<init>(r7)     // Catch: java.lang.Exception -> L9c
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> L9c
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L9c
            if (r1 == 0) goto L9c
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> L9c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L9c
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L9c
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r2) {
                case -128421636: goto L46;
                case 3321844: goto L3c;
                case 3530753: goto L32;
                case 94842723: goto L28;
                default: goto L27;
            }     // Catch: java.lang.Exception -> L9c
        L27:
            goto L51
        L28:
            java.lang.String r2 = "color"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L9c
            if (r2 == 0) goto L51
            r2 = r5
            goto L52
        L32:
            java.lang.String r2 = "size"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L9c
            if (r2 == 0) goto L51
            r2 = 0
            goto L52
        L3c:
            java.lang.String r2 = "line"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L9c
            if (r2 == 0) goto L51
            r2 = r4
            goto L52
        L46:
            java.lang.String r2 = "vertical_align"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L9c
            if (r2 == 0) goto L51
            r2 = r3
            goto L52
        L51:
            r2 = -1
        L52:
            if (r2 == 0) goto L8e
            if (r2 == r5) goto L75
            if (r2 == r4) goto L68
            if (r2 == r3) goto L5b
            goto L11
        L5b:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L9c
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L9c
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L9c
            r6.f406219g = r1     // Catch: java.lang.Exception -> L9c
            goto L11
        L68:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L9c
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L9c
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L9c
            r6.f406218f = r1     // Catch: java.lang.Exception -> L9c
            goto L11
        L75:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L9c
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L9c
            if (r2 == 0) goto L11
            wq4.wc5 r2 = new wq4.wc5     // Catch: java.lang.Exception -> L9c
            r2.<init>()     // Catch: java.lang.Exception -> L9c
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L9c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L9c
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L9c
            r6.f406217e = r2     // Catch: java.lang.Exception -> L9c
            goto L11
        L8e:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L9c
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L9c
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L9c
            r6.f406216d = r1     // Catch: java.lang.Exception -> L9c
            goto L11
        L9c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.o30.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406216d);
            wc5 wc5Var = this.f406217e;
            if (wc5Var != null) {
                aVar.i(2, wc5Var.computeSize());
                this.f406217e.writeFields(aVar);
            }
            aVar.e(3, this.f406218f);
            aVar.e(4, this.f406219g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406216d) + 0;
            wc5 wc5Var2 = this.f406217e;
            if (wc5Var2 != null) {
                iE += gl5.a.i(2, wc5Var2.computeSize());
            }
            return iE + gl5.a.e(3, this.f406218f) + gl5.a.e(4, this.f406219g);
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
        o30 o30Var = (o30) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            o30Var.f406216d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                o30Var.f406218f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            o30Var.f406219g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            wc5 wc5Var3 = new wc5();
            if (bArr != null && bArr.length > 0) {
                wc5Var3.parseFrom(bArr);
            }
            o30Var.f406217e = wc5Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f406216d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "size", numValueOf, true);
            eVar.d(jSONObject, "color", this.f406217e, true);
            eVar.d(jSONObject, "line", Integer.valueOf(this.f406218f), true);
            eVar.d(jSONObject, "vertical_align", Integer.valueOf(this.f406219g), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
