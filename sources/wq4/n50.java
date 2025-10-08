package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class n50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405394d;

    /* renamed from: e, reason: collision with root package name */
    public a46 f405395e;

    /* renamed from: f, reason: collision with root package name */
    public int f405396f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n50)) {
            return false;
        }
        n50 n50Var = (n50) fVar;
        return oy0.f.a(this.f405394d, n50Var.f405394d) && oy0.f.a(this.f405395e, n50Var.f405395e) && oy0.f.a(Integer.valueOf(this.f405396f), Integer.valueOf(n50Var.f405396f));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L88
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto L88
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L88
            r0.<init>(r7)     // Catch: java.lang.Exception -> L88
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> L88
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L88
            if (r1 == 0) goto L88
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> L88
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L88
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L88
            r3 = -530086375(0xffffffffe0678619, float:-6.6732197E19)
            r4 = 2
            r5 = 1
            if (r2 == r3) goto L47
            r3 = 110371416(0x6942258, float:5.5721876E-35)
            if (r2 == r3) goto L3d
            r3 = 1139504965(0x43eb7745, float:470.9318)
            if (r2 == r3) goto L33
            goto L51
        L33:
            java.lang.String r2 = "redDotControl"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L88
            if (r2 == 0) goto L51
            r2 = r4
            goto L52
        L3d:
            java.lang.String r2 = "title"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L88
            if (r2 == 0) goto L51
            r2 = 0
            goto L52
        L47:
            java.lang.String r2 = "subContent"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L88
            if (r2 == 0) goto L51
            r2 = r5
            goto L52
        L51:
            r2 = -1
        L52:
            if (r2 == 0) goto L7f
            if (r2 == r5) goto L66
            if (r2 == r4) goto L59
            goto L11
        L59:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L88
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L88
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L88
            r6.f405396f = r1     // Catch: java.lang.Exception -> L88
            goto L11
        L66:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L88
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L88
            if (r2 == 0) goto L11
            wq4.a46 r2 = new wq4.a46     // Catch: java.lang.Exception -> L88
            r2.<init>()     // Catch: java.lang.Exception -> L88
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L88
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L88
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L88
            r6.f405395e = r2     // Catch: java.lang.Exception -> L88
            goto L11
        L7f:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L88
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L88
            r6.f405394d = r1     // Catch: java.lang.Exception -> L88
            goto L11
        L88:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.n50.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405394d;
            if (str != null) {
                aVar.j(1, str);
            }
            a46 a46Var = this.f405395e;
            if (a46Var != null) {
                aVar.i(2, a46Var.computeSize());
                this.f405395e.writeFields(aVar);
            }
            aVar.e(3, this.f405396f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f405394d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            a46 a46Var2 = this.f405395e;
            if (a46Var2 != null) {
                iJ += gl5.a.i(2, a46Var2.computeSize());
            }
            return iJ + gl5.a.e(3, this.f405396f);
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
        n50 n50Var = (n50) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            n50Var.f405394d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            n50Var.f405396f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            a46 a46Var3 = new a46();
            if (bArr != null && bArr.length > 0) {
                a46Var3.parseFrom(bArr);
            }
            n50Var.f405395e = a46Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f405394d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_TITLE, str, true);
            eVar.d(jSONObject, "subContent", this.f405395e, true);
            eVar.d(jSONObject, "redDotControl", Integer.valueOf(this.f405396f), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
