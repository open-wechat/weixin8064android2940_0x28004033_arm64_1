package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class zn4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f416244d;

    /* renamed from: e, reason: collision with root package name */
    public String f416245e;

    /* renamed from: f, reason: collision with root package name */
    public String f416246f;

    /* renamed from: g, reason: collision with root package name */
    public String f416247g;

    /* renamed from: h, reason: collision with root package name */
    public String f416248h;

    /* renamed from: i, reason: collision with root package name */
    public String f416249i;

    /* renamed from: m, reason: collision with root package name */
    public String f416250m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f416251n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zn4)) {
            return false;
        }
        zn4 zn4Var = (zn4) fVar;
        return oy0.f.a(this.f416244d, zn4Var.f416244d) && oy0.f.a(this.f416245e, zn4Var.f416245e) && oy0.f.a(this.f416246f, zn4Var.f416246f) && oy0.f.a(this.f416247g, zn4Var.f416247g) && oy0.f.a(this.f416248h, zn4Var.f416248h) && oy0.f.a(this.f416249i, zn4Var.f416249i) && oy0.f.a(this.f416250m, zn4Var.f416250m) && oy0.f.a(Boolean.valueOf(this.f416251n), Boolean.valueOf(zn4Var.f416251n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f416244d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f416245e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f416246f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f416247g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f416248h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f416249i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f416250m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            aVar.a(8, this.f416251n);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f416244d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f416245e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f416246f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f416247g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f416248h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f416249i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            String str14 = this.f416250m;
            if (str14 != null) {
                iJ += gl5.a.j(7, str14);
            }
            return iJ + gl5.a.a(8, this.f416251n);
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
        zn4 zn4Var = (zn4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zn4Var.f416244d = aVar3.k(iIntValue);
                return 0;
            case 2:
                zn4Var.f416245e = aVar3.k(iIntValue);
                return 0;
            case 3:
                zn4Var.f416246f = aVar3.k(iIntValue);
                return 0;
            case 4:
                zn4Var.f416247g = aVar3.k(iIntValue);
                return 0;
            case 5:
                zn4Var.f416248h = aVar3.k(iIntValue);
                return 0;
            case 6:
                zn4Var.f416249i = aVar3.k(iIntValue);
                return 0;
            case 7:
                zn4Var.f416250m = aVar3.k(iIntValue);
                return 0;
            case 8:
                zn4Var.f416251n = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f416244d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_TITLE, str, false);
            eVar.d(jSONObject, "heading", this.f416245e, false);
            eVar.d(jSONObject, "desp", this.f416246f, false);
            eVar.d(jSONObject, "approve_button_wording", this.f416247g, false);
            eVar.d(jSONObject, "reject_button_wording", this.f416248h, false);
            eVar.d(jSONObject, "privacy_agreement_wording", this.f416249i, false);
            eVar.d(jSONObject, "privacy_agreement_url", this.f416250m, false);
            eVar.d(jSONObject, "is_force_archived", Boolean.valueOf(this.f416251n), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
