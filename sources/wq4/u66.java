package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class u66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f411372d;

    /* renamed from: e */
    public String f411373e;

    /* renamed from: f */
    public int f411374f;

    /* renamed from: g */
    public String f411375g;

    /* renamed from: h */
    public String f411376h;

    /* renamed from: i */
    public String f411377i;

    /* renamed from: m */
    public final LinkedList f411378m = new LinkedList();

    /* renamed from: n */
    public String f411379n;

    /* renamed from: o */
    public String f411380o;

    /* renamed from: p */
    public int f411381p;

    /* renamed from: q */
    public int f411382q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u66)) {
            return false;
        }
        u66 u66Var = (u66) fVar;
        return oy0.f.a(this.f411372d, u66Var.f411372d) && oy0.f.a(this.f411373e, u66Var.f411373e) && oy0.f.a(Integer.valueOf(this.f411374f), Integer.valueOf(u66Var.f411374f)) && oy0.f.a(this.f411375g, u66Var.f411375g) && oy0.f.a(this.f411376h, u66Var.f411376h) && oy0.f.a(this.f411377i, u66Var.f411377i) && oy0.f.a(this.f411378m, u66Var.f411378m) && oy0.f.a(this.f411379n, u66Var.f411379n) && oy0.f.a(this.f411380o, u66Var.f411380o) && oy0.f.a(Integer.valueOf(this.f411381p), Integer.valueOf(u66Var.f411381p)) && oy0.f.a(Integer.valueOf(this.f411382q), Integer.valueOf(u66Var.f411382q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411378m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411372d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411373e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f411374f);
            String str3 = this.f411375g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f411376h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f411377i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.g(7, 8, linkedList);
            String str6 = this.f411379n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f411380o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            aVar.e(10, this.f411381p);
            aVar.e(11, this.f411382q);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f411372d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f411373e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iE = iJ + gl5.a.e(3, this.f411374f);
            String str10 = this.f411375g;
            if (str10 != null) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f411376h;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            String str12 = this.f411377i;
            if (str12 != null) {
                iE += gl5.a.j(6, str12);
            }
            int iG = iE + gl5.a.g(7, 8, linkedList);
            String str13 = this.f411379n;
            if (str13 != null) {
                iG += gl5.a.j(8, str13);
            }
            String str14 = this.f411380o;
            if (str14 != null) {
                iG += gl5.a.j(9, str14);
            }
            return iG + gl5.a.e(10, this.f411381p) + gl5.a.e(11, this.f411382q);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        u66 u66Var = (u66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                u66Var.f411372d = aVar3.k(iIntValue);
                return 0;
            case 2:
                u66Var.f411373e = aVar3.k(iIntValue);
                return 0;
            case 3:
                u66Var.f411374f = aVar3.g(iIntValue);
                return 0;
            case 4:
                u66Var.f411375g = aVar3.k(iIntValue);
                return 0;
            case 5:
                u66Var.f411376h = aVar3.k(iIntValue);
                return 0;
            case 6:
                u66Var.f411377i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    t20 t20Var = new t20();
                    if (bArr2 != null && bArr2.length > 0) {
                        t20Var.parseFrom(bArr2);
                    }
                    u66Var.f411378m.add(t20Var);
                }
                return 0;
            case 8:
                u66Var.f411379n = aVar3.k(iIntValue);
                return 0;
            case 9:
                u66Var.f411380o = aVar3.k(iIntValue);
                return 0;
            case 10:
                u66Var.f411381p = aVar3.g(iIntValue);
                return 0;
            case 11:
                u66Var.f411382q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f411372d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "searchId", str, false);
            eVar.d(jSONObject, "sessionId", this.f411373e, false);
            eVar.d(jSONObject, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f411374f), false);
            eVar.d(jSONObject, "url", this.f411375g, false);
            eVar.d(jSONObject, "requestId", this.f411376h, false);
            eVar.d(jSONObject, "keyword", this.f411377i, false);
            eVar.d(jSONObject, "extReqParams", this.f411378m, false);
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f411379n, false);
            eVar.d(jSONObject, "talker", this.f411380o, false);
            eVar.d(jSONObject, "enterType", Integer.valueOf(this.f411381p), false);
            eVar.d(jSONObject, "dismissType", Integer.valueOf(this.f411382q), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
