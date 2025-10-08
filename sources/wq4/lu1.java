package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class lu1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404404d;

    /* renamed from: e, reason: collision with root package name */
    public String f404405e;

    /* renamed from: f, reason: collision with root package name */
    public String f404406f;

    /* renamed from: g, reason: collision with root package name */
    public String f404407g;

    /* renamed from: h, reason: collision with root package name */
    public String f404408h;

    /* renamed from: i, reason: collision with root package name */
    public String f404409i;

    /* renamed from: m, reason: collision with root package name */
    public int f404410m;

    /* renamed from: n, reason: collision with root package name */
    public int f404411n;

    /* renamed from: o, reason: collision with root package name */
    public String f404412o;

    /* renamed from: p, reason: collision with root package name */
    public mu1 f404413p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lu1)) {
            return false;
        }
        lu1 lu1Var = (lu1) fVar;
        return oy0.f.a(Integer.valueOf(this.f404404d), Integer.valueOf(lu1Var.f404404d)) && oy0.f.a(this.f404405e, lu1Var.f404405e) && oy0.f.a(this.f404406f, lu1Var.f404406f) && oy0.f.a(this.f404407g, lu1Var.f404407g) && oy0.f.a(this.f404408h, lu1Var.f404408h) && oy0.f.a(this.f404409i, lu1Var.f404409i) && oy0.f.a(Integer.valueOf(this.f404410m), Integer.valueOf(lu1Var.f404410m)) && oy0.f.a(Integer.valueOf(this.f404411n), Integer.valueOf(lu1Var.f404411n)) && oy0.f.a(this.f404412o, lu1Var.f404412o) && oy0.f.a(this.f404413p, lu1Var.f404413p);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008e  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r4) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.lu1.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404404d);
            String str = this.f404405e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f404406f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f404407g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f404408h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f404409i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f404410m);
            aVar.e(8, this.f404411n);
            String str6 = this.f404412o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            mu1 mu1Var = this.f404413p;
            if (mu1Var != null) {
                aVar.i(10, mu1Var.computeSize());
                this.f404413p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404404d) + 0;
            String str7 = this.f404405e;
            if (str7 != null) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f404406f;
            if (str8 != null) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f404407g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f404408h;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f404409i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            int iE2 = iE + gl5.a.e(7, this.f404410m) + gl5.a.e(8, this.f404411n);
            String str12 = this.f404412o;
            if (str12 != null) {
                iE2 += gl5.a.j(9, str12);
            }
            mu1 mu1Var2 = this.f404413p;
            return mu1Var2 != null ? iE2 + gl5.a.i(10, mu1Var2.computeSize()) : iE2;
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
        lu1 lu1Var = (lu1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lu1Var.f404404d = aVar3.g(iIntValue);
                return 0;
            case 2:
                lu1Var.f404405e = aVar3.k(iIntValue);
                return 0;
            case 3:
                lu1Var.f404406f = aVar3.k(iIntValue);
                return 0;
            case 4:
                lu1Var.f404407g = aVar3.k(iIntValue);
                return 0;
            case 5:
                lu1Var.f404408h = aVar3.k(iIntValue);
                return 0;
            case 6:
                lu1Var.f404409i = aVar3.k(iIntValue);
                return 0;
            case 7:
                lu1Var.f404410m = aVar3.g(iIntValue);
                return 0;
            case 8:
                lu1Var.f404411n = aVar3.g(iIntValue);
                return 0;
            case 9:
                lu1Var.f404412o = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    mu1 mu1Var3 = new mu1();
                    if (bArr != null && bArr.length > 0) {
                        mu1Var3.parseFrom(bArr);
                    }
                    lu1Var.f404413p = mu1Var3;
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f404404d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "type", numValueOf, true);
            eVar.d(jSONObject, "icon_name", this.f404405e, true);
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f404406f, true);
            eVar.d(jSONObject, "content", this.f404407g, true);
            eVar.d(jSONObject, "button_title", this.f404408h, true);
            eVar.d(jSONObject, "icon_url", this.f404409i, true);
            eVar.d(jSONObject, "show_placement", Integer.valueOf(this.f404410m), true);
            eVar.d(jSONObject, "ui_style", Integer.valueOf(this.f404411n), true);
            eVar.d(jSONObject, "short_content", this.f404412o, true);
            eVar.d(jSONObject, "alert_info", this.f404413p, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
