package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class s93 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f409709d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f409710e;

    /* renamed from: f, reason: collision with root package name */
    public int f409711f;

    /* renamed from: g, reason: collision with root package name */
    public String f409712g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f409713h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f409714i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public String f409715m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s93)) {
            return false;
        }
        s93 s93Var = (s93) fVar;
        return oy0.f.a(this.BaseRequest, s93Var.BaseRequest) && oy0.f.a(this.f409709d, s93Var.f409709d) && oy0.f.a(this.f409710e, s93Var.f409710e) && oy0.f.a(Integer.valueOf(this.f409711f), Integer.valueOf(s93Var.f409711f)) && oy0.f.a(this.f409712g, s93Var.f409712g) && oy0.f.a(this.f409713h, s93Var.f409713h) && oy0.f.a(this.f409714i, s93Var.f409714i) && oy0.f.a(this.f409715m, s93Var.f409715m);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007a  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.s93.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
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
            String str = this.f409709d;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f409710e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f409711f);
            String str2 = this.f409712g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.g(6, 8, this.f409713h);
            aVar.g(7, 1, this.f409714i);
            String str3 = this.f409715m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f409709d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f409710e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            int iE = i17 + gl5.a.e(4, this.f409711f);
            String str5 = this.f409712g;
            if (str5 != null) {
                iE += gl5.a.j(5, str5);
            }
            int iG = iE + gl5.a.g(6, 8, this.f409713h) + gl5.a.g(7, 1, this.f409714i);
            String str6 = this.f409715m;
            return str6 != null ? iG + gl5.a.j(8, str6) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f409713h.clear();
            this.f409714i.clear();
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
        s93 s93Var = (s93) objArr[1];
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
                    s93Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                s93Var.f409709d = aVar3.k(iIntValue);
                return 0;
            case 3:
                s93Var.f409710e = aVar3.d(iIntValue);
                return 0;
            case 4:
                s93Var.f409711f = aVar3.g(iIntValue);
                return 0;
            case 5:
                s93Var.f409712g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    yv yvVar = new yv();
                    if (bArr3 != null && bArr3.length > 0) {
                        yvVar.parseFrom(bArr3);
                    }
                    s93Var.f409713h.add(yvVar);
                }
                return 0;
            case 7:
                s93Var.f409714i.add(aVar3.k(iIntValue));
                return 0;
            case 8:
                s93Var.f409715m = aVar3.k(iIntValue);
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
            eVar.d(jSONObject, "business", this.f409709d, false);
            eVar.d(jSONObject, "req_spam_info", this.f409710e, false);
            eVar.d(jSONObject, "mobile_type", Integer.valueOf(this.f409711f), false);
            eVar.d(jSONObject, "msgid", this.f409712g, false);
            eVar.d(jSONObject, "channel_token_list", this.f409713h, false);
            eVar.d(jSONObject, "client_ips", this.f409714i, false);
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, this.f409715m, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
