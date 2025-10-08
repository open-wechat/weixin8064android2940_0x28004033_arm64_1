package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ua5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f411445d;

    /* renamed from: e, reason: collision with root package name */
    public wo3 f411446e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ua5)) {
            return false;
        }
        ua5 ua5Var = (ua5) fVar;
        return oy0.f.a(Integer.valueOf(this.f411445d), Integer.valueOf(ua5Var.f411445d)) && oy0.f.a(this.f411446e, ua5Var.f411446e);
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
            if (r6 == 0) goto L6c
            java.lang.String r0 = ""
            if (r0 != r6) goto L7
            goto L6c
        L7:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L6c
            r0.<init>(r6)     // Catch: java.lang.Exception -> L6c
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L6c
        L10:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L6c
            if (r1 == 0) goto L6c
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L6c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L6c
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L6c
            r3 = -877823861(0xffffffffcbad788b, float:-2.2737174E7)
            r4 = 1
            if (r2 == r3) goto L36
            r3 = 885259178(0x34c3fbaa, float:3.650469E-7)
            if (r2 == r3) goto L2c
            goto L40
        L2c:
            java.lang.String r2 = "static_icon"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L6c
            if (r2 == 0) goto L40
            r2 = 0
            goto L41
        L36:
            java.lang.String r2 = "image_url"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L6c
            if (r2 == 0) goto L40
            r2 = r4
            goto L41
        L40:
            r2 = -1
        L41:
            if (r2 == 0) goto L5f
            if (r2 == r4) goto L46
            goto L10
        L46:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L6c
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L6c
            if (r2 == 0) goto L10
            wq4.wo3 r2 = new wq4.wo3     // Catch: java.lang.Exception -> L6c
            r2.<init>()     // Catch: java.lang.Exception -> L6c
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L6c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L6c
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L6c
            r5.f411446e = r2     // Catch: java.lang.Exception -> L6c
            goto L10
        L5f:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L6c
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L6c
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L6c
            r5.f411445d = r1     // Catch: java.lang.Exception -> L6c
            goto L10
        L6c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.ua5.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411445d);
            wo3 wo3Var = this.f411446e;
            if (wo3Var != null) {
                aVar.i(2, wo3Var.computeSize());
                this.f411446e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f411445d) + 0;
            wo3 wo3Var2 = this.f411446e;
            return wo3Var2 != null ? iE + gl5.a.i(2, wo3Var2.computeSize()) : iE;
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
        ua5 ua5Var = (ua5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ua5Var.f411445d = aVar3.g(iIntValue);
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
            ua5Var.f411446e = wo3Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f411445d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "static_icon", numValueOf, true);
            eVar.d(jSONObject, "image_url", this.f411446e, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
