package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class ef0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f398150d;

    /* renamed from: e */
    public String f398151e;

    /* renamed from: f */
    public int f398152f;

    /* renamed from: g */
    public String f398153g;

    /* renamed from: h */
    public String f398154h;

    /* renamed from: i */
    public String f398155i;

    /* renamed from: m */
    public final LinkedList f398156m = new LinkedList();

    /* renamed from: n */
    public String f398157n;

    /* renamed from: o */
    public String f398158o;

    /* renamed from: p */
    public String f398159p;

    /* renamed from: q */
    public int f398160q;

    /* renamed from: r */
    public int f398161r;

    /* renamed from: s */
    public int f398162s;

    /* renamed from: t */
    public int f398163t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ef0)) {
            return false;
        }
        ef0 ef0Var = (ef0) fVar;
        return oy0.f.a(this.f398150d, ef0Var.f398150d) && oy0.f.a(this.f398151e, ef0Var.f398151e) && oy0.f.a(Integer.valueOf(this.f398152f), Integer.valueOf(ef0Var.f398152f)) && oy0.f.a(this.f398153g, ef0Var.f398153g) && oy0.f.a(this.f398154h, ef0Var.f398154h) && oy0.f.a(this.f398155i, ef0Var.f398155i) && oy0.f.a(this.f398156m, ef0Var.f398156m) && oy0.f.a(this.f398157n, ef0Var.f398157n) && oy0.f.a(this.f398158o, ef0Var.f398158o) && oy0.f.a(this.f398159p, ef0Var.f398159p) && oy0.f.a(Integer.valueOf(this.f398160q), Integer.valueOf(ef0Var.f398160q)) && oy0.f.a(Integer.valueOf(this.f398161r), Integer.valueOf(ef0Var.f398161r)) && oy0.f.a(Integer.valueOf(this.f398162s), Integer.valueOf(ef0Var.f398162s)) && oy0.f.a(Integer.valueOf(this.f398163t), Integer.valueOf(ef0Var.f398163t));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398156m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398150d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398151e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f398152f);
            String str3 = this.f398153g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f398154h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f398155i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.g(7, 8, linkedList);
            String str6 = this.f398157n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f398158o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f398159p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            aVar.e(11, this.f398160q);
            aVar.e(12, this.f398161r);
            aVar.e(13, this.f398162s);
            aVar.e(14, this.f398163t);
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f398150d;
            int iJ = str9 != null ? gl5.a.j(1, str9) + 0 : 0;
            String str10 = this.f398151e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            int iE = iJ + gl5.a.e(3, this.f398152f);
            String str11 = this.f398153g;
            if (str11 != null) {
                iE += gl5.a.j(4, str11);
            }
            String str12 = this.f398154h;
            if (str12 != null) {
                iE += gl5.a.j(5, str12);
            }
            String str13 = this.f398155i;
            if (str13 != null) {
                iE += gl5.a.j(6, str13);
            }
            int iG = iE + gl5.a.g(7, 8, linkedList);
            String str14 = this.f398157n;
            if (str14 != null) {
                iG += gl5.a.j(8, str14);
            }
            String str15 = this.f398158o;
            if (str15 != null) {
                iG += gl5.a.j(9, str15);
            }
            String str16 = this.f398159p;
            if (str16 != null) {
                iG += gl5.a.j(10, str16);
            }
            return iG + gl5.a.e(11, this.f398160q) + gl5.a.e(12, this.f398161r) + gl5.a.e(13, this.f398162s) + gl5.a.e(14, this.f398163t);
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
        ef0 ef0Var = (ef0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ef0Var.f398150d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ef0Var.f398151e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ef0Var.f398152f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ef0Var.f398153g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ef0Var.f398154h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ef0Var.f398155i = aVar3.k(iIntValue);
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
                    ef0Var.f398156m.add(t20Var);
                }
                return 0;
            case 8:
                ef0Var.f398157n = aVar3.k(iIntValue);
                return 0;
            case 9:
                ef0Var.f398158o = aVar3.k(iIntValue);
                return 0;
            case 10:
                ef0Var.f398159p = aVar3.k(iIntValue);
                return 0;
            case 11:
                ef0Var.f398160q = aVar3.g(iIntValue);
                return 0;
            case 12:
                ef0Var.f398161r = aVar3.g(iIntValue);
                return 0;
            case 13:
                ef0Var.f398162s = aVar3.g(iIntValue);
                return 0;
            case 14:
                ef0Var.f398163t = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f398150d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "searchId", str, false);
            eVar.d(jSONObject, "sessionId", this.f398151e, false);
            eVar.d(jSONObject, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f398152f), false);
            eVar.d(jSONObject, "url", this.f398153g, false);
            eVar.d(jSONObject, "requestId", this.f398154h, false);
            eVar.d(jSONObject, "keyword", this.f398155i, false);
            eVar.d(jSONObject, "extReqParams", this.f398156m, false);
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f398157n, false);
            eVar.d(jSONObject, "talker", this.f398158o, false);
            eVar.d(jSONObject, "toSendText", this.f398159p, false);
            eVar.d(jSONObject, "enterScene", Integer.valueOf(this.f398160q), false);
            eVar.d(jSONObject, "needShowKeyboard", Integer.valueOf(this.f398161r), false);
            eVar.d(jSONObject, "forceDarkMode", Integer.valueOf(this.f398162s), false);
            eVar.d(jSONObject, "hideJumpMoreEntrance", Integer.valueOf(this.f398163t), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
