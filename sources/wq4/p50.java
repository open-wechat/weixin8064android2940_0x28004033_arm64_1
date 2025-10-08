package wq4;

import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class p50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407094d;

    /* renamed from: e, reason: collision with root package name */
    public po3 f407095e;

    /* renamed from: f, reason: collision with root package name */
    public ua5 f407096f;

    /* renamed from: g, reason: collision with root package name */
    public o50 f407097g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p50)) {
            return false;
        }
        p50 p50Var = (p50) fVar;
        return oy0.f.a(this.f407094d, p50Var.f407094d) && oy0.f.a(this.f407095e, p50Var.f407095e) && oy0.f.a(this.f407096f, p50Var.f407096f) && oy0.f.a(this.f407097g, p50Var.f407097g);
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
            if (r7 == 0) goto Lb0
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto Lb0
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb0
            r0.<init>(r7)     // Catch: java.lang.Exception -> Lb0
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> Lb0
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> Lb0
            if (r1 == 0) goto Lb0
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> Lb0
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lb0
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Lb0
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r2) {
                case 3226745: goto L46;
                case 3556653: goto L3c;
                case 831275511: goto L32;
                case 1474965877: goto L28;
                default: goto L27;
            }     // Catch: java.lang.Exception -> Lb0
        L27:
            goto L50
        L28:
            java.lang.String r2 = "reddot_pendant"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb0
            if (r2 == 0) goto L50
            r2 = r4
            goto L51
        L32:
            java.lang.String r2 = "content_attr"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb0
            if (r2 == 0) goto L50
            r2 = r3
            goto L51
        L3c:
            java.lang.String r2 = "text"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb0
            if (r2 == 0) goto L50
            r2 = 0
            goto L51
        L46:
            java.lang.String r2 = "icon"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb0
            if (r2 == 0) goto L50
            r2 = r5
            goto L51
        L50:
            r2 = -1
        L51:
            if (r2 == 0) goto La6
            if (r2 == r5) goto L8c
            if (r2 == r4) goto L73
            if (r2 == r3) goto L5a
            goto L11
        L5a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb0
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb0
            if (r2 == 0) goto L11
            wq4.o50 r2 = new wq4.o50     // Catch: java.lang.Exception -> Lb0
            r2.<init>()     // Catch: java.lang.Exception -> Lb0
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lb0
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lb0
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Lb0
            r6.f407097g = r2     // Catch: java.lang.Exception -> Lb0
            goto L11
        L73:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb0
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb0
            if (r2 == 0) goto L11
            wq4.ua5 r2 = new wq4.ua5     // Catch: java.lang.Exception -> Lb0
            r2.<init>()     // Catch: java.lang.Exception -> Lb0
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lb0
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lb0
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Lb0
            r6.f407096f = r2     // Catch: java.lang.Exception -> Lb0
            goto L11
        L8c:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb0
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb0
            if (r2 == 0) goto L11
            wq4.po3 r2 = new wq4.po3     // Catch: java.lang.Exception -> Lb0
            r2.<init>()     // Catch: java.lang.Exception -> Lb0
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lb0
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lb0
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Lb0
            r6.f407095e = r2     // Catch: java.lang.Exception -> Lb0
            goto L11
        La6:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb0
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lb0
            r6.f407094d = r1     // Catch: java.lang.Exception -> Lb0
            goto L11
        Lb0:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.p50.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407094d;
            if (str != null) {
                aVar.j(1, str);
            }
            po3 po3Var = this.f407095e;
            if (po3Var != null) {
                aVar.i(2, po3Var.computeSize());
                this.f407095e.writeFields(aVar);
            }
            ua5 ua5Var = this.f407096f;
            if (ua5Var != null) {
                aVar.i(3, ua5Var.computeSize());
                this.f407096f.writeFields(aVar);
            }
            o50 o50Var = this.f407097g;
            if (o50Var != null) {
                aVar.i(4, o50Var.computeSize());
                this.f407097g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f407094d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            po3 po3Var2 = this.f407095e;
            if (po3Var2 != null) {
                iJ += gl5.a.i(2, po3Var2.computeSize());
            }
            ua5 ua5Var2 = this.f407096f;
            if (ua5Var2 != null) {
                iJ += gl5.a.i(3, ua5Var2.computeSize());
            }
            o50 o50Var2 = this.f407097g;
            return o50Var2 != null ? iJ + gl5.a.i(4, o50Var2.computeSize()) : iJ;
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
        p50 p50Var = (p50) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            p50Var.f407094d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                po3 po3Var3 = new po3();
                if (bArr != null && bArr.length > 0) {
                    po3Var3.parseFrom(bArr);
                }
                p50Var.f407095e = po3Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                ua5 ua5Var3 = new ua5();
                if (bArr2 != null && bArr2.length > 0) {
                    ua5Var3.parseFrom(bArr2);
                }
                p50Var.f407096f = ua5Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            o50 o50Var3 = new o50();
            if (bArr3 != null && bArr3.length > 0) {
                o50Var3.parseFrom(bArr3);
            }
            p50Var.f407097g = o50Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f407094d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, MimeTypes.BASE_TYPE_TEXT, str, true);
            eVar.d(jSONObject, "icon", this.f407095e, true);
            eVar.d(jSONObject, "reddot_pendant", this.f407096f, true);
            eVar.d(jSONObject, "content_attr", this.f407097g, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
