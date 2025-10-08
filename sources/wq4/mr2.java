package wq4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class mr2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405109d;

    /* renamed from: e, reason: collision with root package name */
    public long f405110e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mr2)) {
            return false;
        }
        mr2 mr2Var = (mr2) fVar;
        return oy0.f.a(this.f405109d, mr2Var.f405109d) && oy0.f.a(Long.valueOf(this.f405110e), Long.valueOf(mr2Var.f405110e));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L57
            java.lang.String r0 = ""
            if (r0 != r6) goto L7
            goto L57
        L7:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L57
            r0.<init>(r6)     // Catch: java.lang.Exception -> L57
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L57
        L10:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L57
            if (r1 == 0) goto L57
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L57
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L57
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L57
            r3 = -1636715928(0xffffffff9e71b268, float:-1.2795327E-20)
            r4 = 1
            if (r2 == r3) goto L37
            r3 = 3433509(0x346425, float:4.811371E-39)
            if (r2 == r3) goto L2c
            goto L41
        L2c:
            java.lang.String r2 = "path"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L57
            if (r2 == 0) goto L41
            r2 = 0
            goto L42
        L37:
            java.lang.String r2 = "expose_time"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L57
            if (r2 == 0) goto L41
            r2 = r4
            goto L42
        L41:
            r2 = -1
        L42:
            if (r2 == 0) goto L4e
            if (r2 == r4) goto L47
            goto L10
        L47:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> L57
            r5.f405110e = r1     // Catch: java.lang.Exception -> L57
            goto L10
        L4e:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L57
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L57
            r5.f405109d = r1     // Catch: java.lang.Exception -> L57
            goto L10
        L57:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.mr2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405109d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f405110e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f405109d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f405110e);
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
        mr2 mr2Var = (mr2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mr2Var.f405109d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        mr2Var.f405110e = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f405109d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, ConstantsKinda.INTENT_LITEAPP_PATH, str, true);
            eVar.d(jSONObject, "expose_time", Long.valueOf(this.f405110e), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
