package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class gt5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400285d;

    /* renamed from: e, reason: collision with root package name */
    public String f400286e;

    /* renamed from: f, reason: collision with root package name */
    public long f400287f;

    /* renamed from: g, reason: collision with root package name */
    public int f400288g;

    /* renamed from: h, reason: collision with root package name */
    public String f400289h;

    /* renamed from: i, reason: collision with root package name */
    public String f400290i;

    /* renamed from: m, reason: collision with root package name */
    public String f400291m;

    /* renamed from: n, reason: collision with root package name */
    public String f400292n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gt5)) {
            return false;
        }
        gt5 gt5Var = (gt5) fVar;
        return oy0.f.a(this.f400285d, gt5Var.f400285d) && oy0.f.a(this.f400286e, gt5Var.f400286e) && oy0.f.a(Long.valueOf(this.f400287f), Long.valueOf(gt5Var.f400287f)) && oy0.f.a(Integer.valueOf(this.f400288g), Integer.valueOf(gt5Var.f400288g)) && oy0.f.a(this.f400289h, gt5Var.f400289h) && oy0.f.a(this.f400290i, gt5Var.f400290i) && oy0.f.a(this.f400291m, gt5Var.f400291m) && oy0.f.a(this.f400292n, gt5Var.f400292n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400285d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400286e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f400287f);
            aVar.e(4, this.f400288g);
            String str3 = this.f400289h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f400290i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f400291m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f400292n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f400285d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f400286e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            int iH = iJ + gl5.a.h(3, this.f400287f) + gl5.a.e(4, this.f400288g);
            String str9 = this.f400289h;
            if (str9 != null) {
                iH += gl5.a.j(5, str9);
            }
            String str10 = this.f400290i;
            if (str10 != null) {
                iH += gl5.a.j(6, str10);
            }
            String str11 = this.f400291m;
            if (str11 != null) {
                iH += gl5.a.j(7, str11);
            }
            String str12 = this.f400292n;
            return str12 != null ? iH + gl5.a.j(8, str12) : iH;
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
        gt5 gt5Var = (gt5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gt5Var.f400285d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gt5Var.f400286e = aVar3.k(iIntValue);
                return 0;
            case 3:
                gt5Var.f400287f = aVar3.i(iIntValue);
                return 0;
            case 4:
                gt5Var.f400288g = aVar3.g(iIntValue);
                return 0;
            case 5:
                gt5Var.f400289h = aVar3.k(iIntValue);
                return 0;
            case 6:
                gt5Var.f400290i = aVar3.k(iIntValue);
                return 0;
            case 7:
                gt5Var.f400291m = aVar3.k(iIntValue);
                return 0;
            case 8:
                gt5Var.f400292n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f400285d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, gl.d4.COL_ID, str, false);
            eVar.d(jSONObject, "wording", this.f400286e, false);
            eVar.d(jSONObject, "category", Long.valueOf(this.f400287f), false);
            eVar.d(jSONObject, "actionType", Integer.valueOf(this.f400288g), false);
            eVar.d(jSONObject, "url", this.f400289h, false);
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f400290i, false);
            eVar.d(jSONObject, "subTitle", this.f400291m, false);
            eVar.d(jSONObject, "icon", this.f400292n, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
