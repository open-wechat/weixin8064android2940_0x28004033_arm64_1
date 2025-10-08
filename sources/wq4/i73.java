package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class i73 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f401390d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401391e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f401392f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f401393g;

    /* renamed from: h, reason: collision with root package name */
    public String f401394h;

    /* renamed from: i, reason: collision with root package name */
    public String f401395i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i73)) {
            return false;
        }
        i73 i73Var = (i73) fVar;
        return oy0.f.a(this.BaseRequest, i73Var.BaseRequest) && oy0.f.a(this.f401390d, i73Var.f401390d) && oy0.f.a(this.f401391e, i73Var.f401391e) && oy0.f.a(this.f401392f, i73Var.f401392f) && oy0.f.a(this.f401393g, i73Var.f401393g) && oy0.f.a(this.f401394h, i73Var.f401394h) && oy0.f.a(this.f401395i, i73Var.f401395i);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.i73.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f401390d;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f401391e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.g(4, 1, this.f401392f);
            String str2 = this.f401393g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f401394h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f401395i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f401390d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f401391e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            int iG = i17 + gl5.a.g(4, 1, this.f401392f);
            String str6 = this.f401393g;
            if (str6 != null) {
                iG += gl5.a.j(5, str6);
            }
            String str7 = this.f401394h;
            if (str7 != null) {
                iG += gl5.a.j(6, str7);
            }
            String str8 = this.f401395i;
            return str8 != null ? iG + gl5.a.j(7, str8) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f401392f.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        i73 i73Var = (i73) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    i73Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                i73Var.f401390d = aVar3.k(iIntValue);
                return 0;
            case 3:
                i73Var.f401391e = aVar3.d(iIntValue);
                return 0;
            case 4:
                i73Var.f401392f.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                i73Var.f401393g = aVar3.k(iIntValue);
                return 0;
            case 6:
                i73Var.f401394h = aVar3.k(iIntValue);
                return 0;
            case 7:
                i73Var.f401395i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jd jdVar = this.BaseRequest;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseRequest", jdVar, false);
            eVar.d(jSONObject, "business", this.f401390d, false);
            eVar.d(jSONObject, "req_spam_info", this.f401391e, false);
            eVar.d(jSONObject, "client_ips", this.f401392f, false);
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, this.f401393g, false);
            eVar.d(jSONObject, "time_zone", this.f401394h, false);
            eVar.d(jSONObject, "real_country", this.f401395i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
