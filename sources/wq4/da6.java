package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class da6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397253d;

    /* renamed from: e, reason: collision with root package name */
    public String f397254e;

    /* renamed from: f, reason: collision with root package name */
    public String f397255f;

    /* renamed from: g, reason: collision with root package name */
    public String f397256g;

    /* renamed from: h, reason: collision with root package name */
    public String f397257h;

    /* renamed from: i, reason: collision with root package name */
    public String f397258i;

    /* renamed from: m, reason: collision with root package name */
    public String f397259m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof da6)) {
            return false;
        }
        da6 da6Var = (da6) fVar;
        return oy0.f.a(this.f397253d, da6Var.f397253d) && oy0.f.a(this.f397254e, da6Var.f397254e) && oy0.f.a(this.f397255f, da6Var.f397255f) && oy0.f.a(this.f397256g, da6Var.f397256g) && oy0.f.a(this.f397257h, da6Var.f397257h) && oy0.f.a(this.f397258i, da6Var.f397258i) && oy0.f.a(this.f397259m, da6Var.f397259m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397253d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f397254e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f397255f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f397256g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f397257h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f397258i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f397259m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f397253d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f397254e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f397255f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f397256g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f397257h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f397258i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            String str14 = this.f397259m;
            return str14 != null ? iJ + gl5.a.j(7, str14) : iJ;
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
        da6 da6Var = (da6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                da6Var.f397253d = aVar3.k(iIntValue);
                return 0;
            case 2:
                da6Var.f397254e = aVar3.k(iIntValue);
                return 0;
            case 3:
                da6Var.f397255f = aVar3.k(iIntValue);
                return 0;
            case 4:
                da6Var.f397256g = aVar3.k(iIntValue);
                return 0;
            case 5:
                da6Var.f397257h = aVar3.k(iIntValue);
                return 0;
            case 6:
                da6Var.f397258i = aVar3.k(iIntValue);
                return 0;
            case 7:
                da6Var.f397259m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f397253d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_TITLE, str, false);
            eVar.d(jSONObject, "desc", this.f397254e, false);
            eVar.d(jSONObject, "relativeURL", this.f397255f, false);
            eVar.d(jSONObject, "originalId", this.f397256g, false);
            eVar.d(jSONObject, "weAppName", this.f397257h, false);
            eVar.d(jSONObject, "appId", this.f397258i, false);
            eVar.d(jSONObject, "avatar", this.f397259m, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
