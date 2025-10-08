package wq4;

import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class fa6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398926d;

    /* renamed from: e, reason: collision with root package name */
    public int f398927e;

    /* renamed from: f, reason: collision with root package name */
    public int f398928f;

    /* renamed from: g, reason: collision with root package name */
    public long f398929g;

    /* renamed from: h, reason: collision with root package name */
    public int f398930h;

    /* renamed from: i, reason: collision with root package name */
    public int f398931i;

    /* renamed from: m, reason: collision with root package name */
    public String f398932m;

    /* renamed from: n, reason: collision with root package name */
    public String f398933n;

    /* renamed from: o, reason: collision with root package name */
    public long f398934o;

    /* renamed from: p, reason: collision with root package name */
    public int f398935p;

    /* renamed from: q, reason: collision with root package name */
    public int f398936q;

    /* renamed from: r, reason: collision with root package name */
    public long f398937r;

    /* renamed from: s, reason: collision with root package name */
    public int f398938s;

    /* renamed from: t, reason: collision with root package name */
    public int f398939t;

    /* renamed from: u, reason: collision with root package name */
    public String f398940u;

    /* renamed from: v, reason: collision with root package name */
    public int f398941v;

    /* renamed from: w, reason: collision with root package name */
    public hq2 f398942w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fa6)) {
            return false;
        }
        fa6 fa6Var = (fa6) fVar;
        return oy0.f.a(this.f398926d, fa6Var.f398926d) && oy0.f.a(Integer.valueOf(this.f398927e), Integer.valueOf(fa6Var.f398927e)) && oy0.f.a(Integer.valueOf(this.f398928f), Integer.valueOf(fa6Var.f398928f)) && oy0.f.a(Long.valueOf(this.f398929g), Long.valueOf(fa6Var.f398929g)) && oy0.f.a(Integer.valueOf(this.f398930h), Integer.valueOf(fa6Var.f398930h)) && oy0.f.a(Integer.valueOf(this.f398931i), Integer.valueOf(fa6Var.f398931i)) && oy0.f.a(this.f398932m, fa6Var.f398932m) && oy0.f.a(this.f398933n, fa6Var.f398933n) && oy0.f.a(Long.valueOf(this.f398934o), Long.valueOf(fa6Var.f398934o)) && oy0.f.a(Integer.valueOf(this.f398935p), Integer.valueOf(fa6Var.f398935p)) && oy0.f.a(Integer.valueOf(this.f398936q), Integer.valueOf(fa6Var.f398936q)) && oy0.f.a(Long.valueOf(this.f398937r), Long.valueOf(fa6Var.f398937r)) && oy0.f.a(Integer.valueOf(this.f398938s), Integer.valueOf(fa6Var.f398938s)) && oy0.f.a(Integer.valueOf(this.f398939t), Integer.valueOf(fa6Var.f398939t)) && oy0.f.a(this.f398940u, fa6Var.f398940u) && oy0.f.a(Integer.valueOf(this.f398941v), Integer.valueOf(fa6Var.f398941v)) && oy0.f.a(this.f398942w, fa6Var.f398942w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398926d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f398927e);
            aVar.e(3, this.f398928f);
            aVar.h(4, this.f398929g);
            aVar.e(5, this.f398930h);
            aVar.e(6, this.f398931i);
            String str2 = this.f398932m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f398933n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.h(9, this.f398934o);
            aVar.e(10, this.f398935p);
            aVar.e(11, this.f398936q);
            aVar.h(12, this.f398937r);
            aVar.e(13, this.f398938s);
            aVar.e(14, this.f398939t);
            String str4 = this.f398940u;
            if (str4 != null) {
                aVar.j(15, str4);
            }
            aVar.e(16, this.f398941v);
            hq2 hq2Var = this.f398942w;
            if (hq2Var != null) {
                aVar.i(17, hq2Var.computeSize());
                this.f398942w.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f398926d;
            int iJ = (str5 != null ? gl5.a.j(1, str5) + 0 : 0) + gl5.a.e(2, this.f398927e) + gl5.a.e(3, this.f398928f) + gl5.a.h(4, this.f398929g) + gl5.a.e(5, this.f398930h) + gl5.a.e(6, this.f398931i);
            String str6 = this.f398932m;
            if (str6 != null) {
                iJ += gl5.a.j(7, str6);
            }
            String str7 = this.f398933n;
            if (str7 != null) {
                iJ += gl5.a.j(8, str7);
            }
            int iH = iJ + gl5.a.h(9, this.f398934o) + gl5.a.e(10, this.f398935p) + gl5.a.e(11, this.f398936q) + gl5.a.h(12, this.f398937r) + gl5.a.e(13, this.f398938s) + gl5.a.e(14, this.f398939t);
            String str8 = this.f398940u;
            if (str8 != null) {
                iH += gl5.a.j(15, str8);
            }
            int iE = iH + gl5.a.e(16, this.f398941v);
            hq2 hq2Var2 = this.f398942w;
            return hq2Var2 != null ? iE + gl5.a.i(17, hq2Var2.computeSize()) : iE;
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
        fa6 fa6Var = (fa6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fa6Var.f398926d = aVar3.k(iIntValue);
                return 0;
            case 2:
                fa6Var.f398927e = aVar3.g(iIntValue);
                return 0;
            case 3:
                fa6Var.f398928f = aVar3.g(iIntValue);
                return 0;
            case 4:
                fa6Var.f398929g = aVar3.i(iIntValue);
                return 0;
            case 5:
                fa6Var.f398930h = aVar3.g(iIntValue);
                return 0;
            case 6:
                fa6Var.f398931i = aVar3.g(iIntValue);
                return 0;
            case 7:
                fa6Var.f398932m = aVar3.k(iIntValue);
                return 0;
            case 8:
                fa6Var.f398933n = aVar3.k(iIntValue);
                return 0;
            case 9:
                fa6Var.f398934o = aVar3.i(iIntValue);
                return 0;
            case 10:
                fa6Var.f398935p = aVar3.g(iIntValue);
                return 0;
            case 11:
                fa6Var.f398936q = aVar3.g(iIntValue);
                return 0;
            case 12:
                fa6Var.f398937r = aVar3.i(iIntValue);
                return 0;
            case 13:
                fa6Var.f398938s = aVar3.g(iIntValue);
                return 0;
            case 14:
                fa6Var.f398939t = aVar3.g(iIntValue);
                return 0;
            case 15:
                fa6Var.f398940u = aVar3.k(iIntValue);
                return 0;
            case 16:
                fa6Var.f398941v = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    hq2 hq2Var3 = new hq2();
                    if (bArr != null && bArr.length > 0) {
                        hq2Var3.parseFrom(bArr);
                    }
                    fa6Var.f398942w = hq2Var3;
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
            String str = this.f398926d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "msgId", str, false);
            eVar.d(jSONObject, "entry", Integer.valueOf(this.f398927e), false);
            eVar.d(jSONObject, "clientVer", Integer.valueOf(this.f398928f), false);
            eVar.d(jSONObject, "expireTime", Long.valueOf(this.f398929g), false);
            eVar.d(jSONObject, "h5Version", Integer.valueOf(this.f398930h), false);
            eVar.d(jSONObject, "type", Integer.valueOf(this.f398931i), false);
            eVar.d(jSONObject, MimeTypes.BASE_TYPE_TEXT, this.f398932m, false);
            eVar.d(jSONObject, "icon", this.f398933n, false);
            eVar.d(jSONObject, "showTime", Long.valueOf(this.f398934o), false);
            eVar.d(jSONObject, "discovery", Integer.valueOf(this.f398935p), false);
            eVar.d(jSONObject, "clearFlag", Integer.valueOf(this.f398936q), false);
            eVar.d(jSONObject, "receiveTime", Long.valueOf(this.f398937r), false);
            eVar.d(jSONObject, "showFlag", Integer.valueOf(this.f398938s), false);
            eVar.d(jSONObject, TPReportKeys.Common.COMMON_SEQ, Integer.valueOf(this.f398939t), false);
            eVar.d(jSONObject, "extInfo", this.f398940u, false);
            eVar.d(jSONObject, DownloadInfo.PRIORITY, Integer.valueOf(this.f398941v), false);
            eVar.d(jSONObject, "tipsShowInfo", this.f398942w, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
