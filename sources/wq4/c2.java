package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class c2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f396087d;

    /* renamed from: e, reason: collision with root package name */
    public long f396088e;

    /* renamed from: f, reason: collision with root package name */
    public float f396089f;

    /* renamed from: g, reason: collision with root package name */
    public long f396090g;

    /* renamed from: h, reason: collision with root package name */
    public long f396091h;

    /* renamed from: i, reason: collision with root package name */
    public i2 f396092i;

    /* renamed from: m, reason: collision with root package name */
    public long f396093m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) fVar;
        return oy0.f.a(Long.valueOf(this.f396087d), Long.valueOf(c2Var.f396087d)) && oy0.f.a(Long.valueOf(this.f396088e), Long.valueOf(c2Var.f396088e)) && oy0.f.a(Float.valueOf(this.f396089f), Float.valueOf(c2Var.f396089f)) && oy0.f.a(Long.valueOf(this.f396090g), Long.valueOf(c2Var.f396090g)) && oy0.f.a(Long.valueOf(this.f396091h), Long.valueOf(c2Var.f396091h)) && oy0.f.a(this.f396092i, c2Var.f396092i) && oy0.f.a(Long.valueOf(this.f396093m), Long.valueOf(c2Var.f396093m));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r4) {
        /*
            r3 = this;
            if (r4 == 0) goto Lbf
            java.lang.String r0 = ""
            if (r0 != r4) goto L8
            goto Lbf
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lbf
            r0.<init>(r4)     // Catch: java.lang.Exception -> Lbf
            java.util.Iterator r4 = r0.keys()     // Catch: java.lang.Exception -> Lbf
        L11:
            boolean r1 = r4.hasNext()     // Catch: java.lang.Exception -> Lbf
            if (r1 == 0) goto Lbf
            java.lang.Object r1 = r4.next()     // Catch: java.lang.Exception -> Lbf
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lbf
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Lbf
            switch(r2) {
                case -1607243192: goto L66;
                case -1072839914: goto L5c;
                case 3560248: goto L51;
                case 91555442: goto L46;
                case 420524750: goto L3b;
                case 1112015495: goto L30;
                case 1405936373: goto L25;
                default: goto L24;
            }     // Catch: java.lang.Exception -> Lbf
        L24:
            goto L70
        L25:
            java.lang.String r2 = "minDisplayInterval"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lbf
            if (r2 == 0) goto L70
            r2 = 4
            goto L71
        L30:
            java.lang.String r2 = "maxDisplayTimesPerDay"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lbf
            if (r2 == 0) goto L70
            r2 = 3
            goto L71
        L3b:
            java.lang.String r2 = "maasEventType"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lbf
            if (r2 == 0) goto L70
            r2 = 6
            goto L71
        L46:
            java.lang.String r2 = "maxDisplayDuration"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lbf
            if (r2 == 0) goto L70
            r2 = 2
            goto L71
        L51:
            java.lang.String r2 = "tips"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lbf
            if (r2 == 0) goto L70
            r2 = 5
            goto L71
        L5c:
            java.lang.String r2 = "beginTime"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lbf
            if (r2 == 0) goto L70
            r2 = 0
            goto L71
        L66:
            java.lang.String r2 = "endTime"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lbf
            if (r2 == 0) goto L70
            r2 = 1
            goto L71
        L70:
            r2 = -1
        L71:
            switch(r2) {
                case 0: goto Lb7;
                case 1: goto Laf;
                case 2: goto La6;
                case 3: goto L9e;
                case 4: goto L96;
                case 5: goto L7c;
                case 6: goto L75;
                default: goto L74;
            }     // Catch: java.lang.Exception -> Lbf
        L74:
            goto L11
        L75:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Lbf
            r3.f396093m = r1     // Catch: java.lang.Exception -> Lbf
            goto L11
        L7c:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lbf
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lbf
            if (r2 == 0) goto L11
            wq4.i2 r2 = new wq4.i2     // Catch: java.lang.Exception -> Lbf
            r2.<init>()     // Catch: java.lang.Exception -> Lbf
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lbf
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lbf
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Lbf
            r3.f396092i = r2     // Catch: java.lang.Exception -> Lbf
            goto L11
        L96:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Lbf
            r3.f396091h = r1     // Catch: java.lang.Exception -> Lbf
            goto L11
        L9e:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Lbf
            r3.f396090g = r1     // Catch: java.lang.Exception -> Lbf
            goto L11
        La6:
            double r1 = r0.optDouble(r1)     // Catch: java.lang.Exception -> Lbf
            float r1 = (float) r1     // Catch: java.lang.Exception -> Lbf
            r3.f396089f = r1     // Catch: java.lang.Exception -> Lbf
            goto L11
        Laf:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Lbf
            r3.f396088e = r1     // Catch: java.lang.Exception -> Lbf
            goto L11
        Lb7:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Lbf
            r3.f396087d = r1     // Catch: java.lang.Exception -> Lbf
            goto L11
        Lbf:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.c2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f396087d);
            aVar.h(2, this.f396088e);
            aVar.d(3, this.f396089f);
            aVar.h(4, this.f396090g);
            aVar.h(5, this.f396091h);
            i2 i2Var = this.f396092i;
            if (i2Var != null) {
                aVar.i(6, i2Var.computeSize());
                this.f396092i.writeFields(aVar);
            }
            aVar.h(7, this.f396093m);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f396087d) + 0 + gl5.a.h(2, this.f396088e) + gl5.a.d(3, this.f396089f) + gl5.a.h(4, this.f396090g) + gl5.a.h(5, this.f396091h);
            i2 i2Var2 = this.f396092i;
            if (i2Var2 != null) {
                iH += gl5.a.i(6, i2Var2.computeSize());
            }
            return iH + gl5.a.h(7, this.f396093m);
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
        c2 c2Var = (c2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                c2Var.f396087d = aVar3.i(iIntValue);
                return 0;
            case 2:
                c2Var.f396088e = aVar3.i(iIntValue);
                return 0;
            case 3:
                c2Var.f396089f = aVar3.f(iIntValue);
                return 0;
            case 4:
                c2Var.f396090g = aVar3.i(iIntValue);
                return 0;
            case 5:
                c2Var.f396091h = aVar3.i(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    i2 i2Var3 = new i2();
                    if (bArr != null && bArr.length > 0) {
                        i2Var3.parseFrom(bArr);
                    }
                    c2Var.f396092i = i2Var3;
                }
                return 0;
            case 7:
                c2Var.f396093m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f396087d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "beginTime", lValueOf, false);
            eVar.d(jSONObject, "endTime", Long.valueOf(this.f396088e), false);
            eVar.d(jSONObject, "maxDisplayDuration", Float.valueOf(this.f396089f), false);
            eVar.d(jSONObject, "maxDisplayTimesPerDay", Long.valueOf(this.f396090g), false);
            eVar.d(jSONObject, "minDisplayInterval", Long.valueOf(this.f396091h), false);
            eVar.d(jSONObject, "tips", this.f396092i, false);
            eVar.d(jSONObject, "maasEventType", Long.valueOf(this.f396093m), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
