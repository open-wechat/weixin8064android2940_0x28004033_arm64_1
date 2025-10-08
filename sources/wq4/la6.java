package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class la6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403910d;

    /* renamed from: e, reason: collision with root package name */
    public String f403911e;

    /* renamed from: f, reason: collision with root package name */
    public String f403912f;

    /* renamed from: g, reason: collision with root package name */
    public String f403913g;

    /* renamed from: h, reason: collision with root package name */
    public gt5 f403914h;

    /* renamed from: i, reason: collision with root package name */
    public long f403915i;

    /* renamed from: m, reason: collision with root package name */
    public String f403916m;

    /* renamed from: n, reason: collision with root package name */
    public int f403917n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f403918o;

    /* renamed from: p, reason: collision with root package name */
    public int f403919p;

    /* renamed from: q, reason: collision with root package name */
    public String f403920q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f403921r = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public LinkedList f403922s = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof la6)) {
            return false;
        }
        la6 la6Var = (la6) fVar;
        return oy0.f.a(this.f403910d, la6Var.f403910d) && oy0.f.a(this.f403911e, la6Var.f403911e) && oy0.f.a(this.f403912f, la6Var.f403912f) && oy0.f.a(this.f403913g, la6Var.f403913g) && oy0.f.a(this.f403914h, la6Var.f403914h) && oy0.f.a(Long.valueOf(this.f403915i), Long.valueOf(la6Var.f403915i)) && oy0.f.a(this.f403916m, la6Var.f403916m) && oy0.f.a(Integer.valueOf(this.f403917n), Integer.valueOf(la6Var.f403917n)) && oy0.f.a(Boolean.valueOf(this.f403918o), Boolean.valueOf(la6Var.f403918o)) && oy0.f.a(Integer.valueOf(this.f403919p), Integer.valueOf(la6Var.f403919p)) && oy0.f.a(this.f403920q, la6Var.f403920q) && oy0.f.a(this.f403921r, la6Var.f403921r) && oy0.f.a(this.f403922s, la6Var.f403922s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403921r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403910d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403911e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f403912f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f403913g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            gt5 gt5Var = this.f403914h;
            if (gt5Var != null) {
                aVar.i(5, gt5Var.computeSize());
                this.f403914h.writeFields(aVar);
            }
            aVar.h(6, this.f403915i);
            String str5 = this.f403916m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f403917n);
            aVar.a(9, this.f403918o);
            aVar.e(10, this.f403919p);
            String str6 = this.f403920q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.g(12, 8, linkedList);
            aVar.g(13, 8, this.f403922s);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f403910d;
            int iJ = str7 != null ? gl5.a.j(1, str7) + 0 : 0;
            String str8 = this.f403911e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f403912f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f403913g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            gt5 gt5Var2 = this.f403914h;
            if (gt5Var2 != null) {
                iJ += gl5.a.i(5, gt5Var2.computeSize());
            }
            int iH = iJ + gl5.a.h(6, this.f403915i);
            String str11 = this.f403916m;
            if (str11 != null) {
                iH += gl5.a.j(7, str11);
            }
            int iE = iH + gl5.a.e(8, this.f403917n) + gl5.a.a(9, this.f403918o) + gl5.a.e(10, this.f403919p);
            String str12 = this.f403920q;
            if (str12 != null) {
                iE += gl5.a.j(11, str12);
            }
            return iE + gl5.a.g(12, 8, linkedList) + gl5.a.g(13, 8, this.f403922s);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f403922s.clear();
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
        la6 la6Var = (la6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                la6Var.f403910d = aVar3.k(iIntValue);
                return 0;
            case 2:
                la6Var.f403911e = aVar3.k(iIntValue);
                return 0;
            case 3:
                la6Var.f403912f = aVar3.k(iIntValue);
                return 0;
            case 4:
                la6Var.f403913g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    gt5 gt5Var3 = new gt5();
                    if (bArr2 != null && bArr2.length > 0) {
                        gt5Var3.parseFrom(bArr2);
                    }
                    la6Var.f403914h = gt5Var3;
                }
                return 0;
            case 6:
                la6Var.f403915i = aVar3.i(iIntValue);
                return 0;
            case 7:
                la6Var.f403916m = aVar3.k(iIntValue);
                return 0;
            case 8:
                la6Var.f403917n = aVar3.g(iIntValue);
                return 0;
            case 9:
                la6Var.f403918o = aVar3.c(iIntValue);
                return 0;
            case 10:
                la6Var.f403919p = aVar3.g(iIntValue);
                return 0;
            case 11:
                la6Var.f403920q = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ma6 ma6Var = new ma6();
                    if (bArr3 != null && bArr3.length > 0) {
                        ma6Var.parseFrom(bArr3);
                    }
                    la6Var.f403921r.add(ma6Var);
                }
                return 0;
            case 13:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    t20 t20Var = new t20();
                    if (bArr4 != null && bArr4.length > 0) {
                        t20Var.parseFrom(bArr4);
                    }
                    la6Var.f403922s.add(t20Var);
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f403910d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "relevantVid", str, false);
            eVar.d(jSONObject, "relevantExpand", this.f403911e, false);
            eVar.d(jSONObject, "relevantPreSearchId", this.f403912f, false);
            eVar.d(jSONObject, "relevantSharedOpenID", this.f403913g, false);
            eVar.d(jSONObject, "clickTag", this.f403914h, false);
            eVar.d(jSONObject, "recCategory", Long.valueOf(this.f403915i), false);
            eVar.d(jSONObject, "contextId", this.f403916m, false);
            eVar.d(jSONObject, "offset", Integer.valueOf(this.f403917n), false);
            eVar.d(jSONObject, "isSinglePage", Boolean.valueOf(this.f403918o), false);
            eVar.d(jSONObject, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f403919p), false);
            eVar.d(jSONObject, "keyword", this.f403920q, false);
            eVar.d(jSONObject, "cacheVideoList", this.f403921r, false);
            eVar.d(jSONObject, "extReqParams", this.f403922s, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
