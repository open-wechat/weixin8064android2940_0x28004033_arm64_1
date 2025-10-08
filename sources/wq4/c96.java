package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class c96 extends com.tencent.mm.protobuf.f {
    public String A;

    /* renamed from: d, reason: collision with root package name */
    public String f396244d;

    /* renamed from: e, reason: collision with root package name */
    public String f396245e;

    /* renamed from: f, reason: collision with root package name */
    public int f396246f;

    /* renamed from: g, reason: collision with root package name */
    public String f396247g;

    /* renamed from: h, reason: collision with root package name */
    public String f396248h;

    /* renamed from: i, reason: collision with root package name */
    public String f396249i;

    /* renamed from: m, reason: collision with root package name */
    public String f396250m;

    /* renamed from: n, reason: collision with root package name */
    public String f396251n;

    /* renamed from: o, reason: collision with root package name */
    public String f396252o;

    /* renamed from: p, reason: collision with root package name */
    public String f396253p;

    /* renamed from: q, reason: collision with root package name */
    public String f396254q;

    /* renamed from: r, reason: collision with root package name */
    public int f396255r;

    /* renamed from: s, reason: collision with root package name */
    public int f396256s;

    /* renamed from: t, reason: collision with root package name */
    public int f396257t;

    /* renamed from: u, reason: collision with root package name */
    public int f396258u;

    /* renamed from: v, reason: collision with root package name */
    public int f396259v;

    /* renamed from: w, reason: collision with root package name */
    public int f396260w;

    /* renamed from: x, reason: collision with root package name */
    public int f396261x;

    /* renamed from: y, reason: collision with root package name */
    public int f396262y;

    /* renamed from: z, reason: collision with root package name */
    public String f396263z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c96)) {
            return false;
        }
        c96 c96Var = (c96) fVar;
        return oy0.f.a(this.f396244d, c96Var.f396244d) && oy0.f.a(this.f396245e, c96Var.f396245e) && oy0.f.a(Integer.valueOf(this.f396246f), Integer.valueOf(c96Var.f396246f)) && oy0.f.a(this.f396247g, c96Var.f396247g) && oy0.f.a(this.f396248h, c96Var.f396248h) && oy0.f.a(this.f396249i, c96Var.f396249i) && oy0.f.a(this.f396250m, c96Var.f396250m) && oy0.f.a(this.f396251n, c96Var.f396251n) && oy0.f.a(this.f396252o, c96Var.f396252o) && oy0.f.a(this.f396253p, c96Var.f396253p) && oy0.f.a(this.f396254q, c96Var.f396254q) && oy0.f.a(Integer.valueOf(this.f396255r), Integer.valueOf(c96Var.f396255r)) && oy0.f.a(Integer.valueOf(this.f396256s), Integer.valueOf(c96Var.f396256s)) && oy0.f.a(Integer.valueOf(this.f396257t), Integer.valueOf(c96Var.f396257t)) && oy0.f.a(Integer.valueOf(this.f396258u), Integer.valueOf(c96Var.f396258u)) && oy0.f.a(Integer.valueOf(this.f396259v), Integer.valueOf(c96Var.f396259v)) && oy0.f.a(Integer.valueOf(this.f396260w), Integer.valueOf(c96Var.f396260w)) && oy0.f.a(Integer.valueOf(this.f396261x), Integer.valueOf(c96Var.f396261x)) && oy0.f.a(Integer.valueOf(this.f396262y), Integer.valueOf(c96Var.f396262y)) && oy0.f.a(this.f396263z, c96Var.f396263z) && oy0.f.a(this.A, c96Var.A);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x011e  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r4) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.c96.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396244d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396245e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f396246f);
            String str3 = this.f396247g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f396248h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f396249i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f396250m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f396251n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f396252o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            String str9 = this.f396253p;
            if (str9 != null) {
                aVar.j(10, str9);
            }
            String str10 = this.f396254q;
            if (str10 != null) {
                aVar.j(11, str10);
            }
            aVar.e(12, this.f396255r);
            aVar.e(13, this.f396256s);
            aVar.e(14, this.f396257t);
            aVar.e(15, this.f396258u);
            aVar.e(16, this.f396259v);
            aVar.e(17, this.f396260w);
            aVar.e(18, this.f396261x);
            aVar.e(19, this.f396262y);
            String str11 = this.f396263z;
            if (str11 != null) {
                aVar.j(20, str11);
            }
            String str12 = this.A;
            if (str12 != null) {
                aVar.j(21, str12);
            }
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f396244d;
            int iJ = str13 != null ? gl5.a.j(1, str13) + 0 : 0;
            String str14 = this.f396245e;
            if (str14 != null) {
                iJ += gl5.a.j(2, str14);
            }
            int iE = iJ + gl5.a.e(3, this.f396246f);
            String str15 = this.f396247g;
            if (str15 != null) {
                iE += gl5.a.j(4, str15);
            }
            String str16 = this.f396248h;
            if (str16 != null) {
                iE += gl5.a.j(5, str16);
            }
            String str17 = this.f396249i;
            if (str17 != null) {
                iE += gl5.a.j(6, str17);
            }
            String str18 = this.f396250m;
            if (str18 != null) {
                iE += gl5.a.j(7, str18);
            }
            String str19 = this.f396251n;
            if (str19 != null) {
                iE += gl5.a.j(8, str19);
            }
            String str20 = this.f396252o;
            if (str20 != null) {
                iE += gl5.a.j(9, str20);
            }
            String str21 = this.f396253p;
            if (str21 != null) {
                iE += gl5.a.j(10, str21);
            }
            String str22 = this.f396254q;
            if (str22 != null) {
                iE += gl5.a.j(11, str22);
            }
            int iE2 = iE + gl5.a.e(12, this.f396255r) + gl5.a.e(13, this.f396256s) + gl5.a.e(14, this.f396257t) + gl5.a.e(15, this.f396258u) + gl5.a.e(16, this.f396259v) + gl5.a.e(17, this.f396260w) + gl5.a.e(18, this.f396261x) + gl5.a.e(19, this.f396262y);
            String str23 = this.f396263z;
            if (str23 != null) {
                iE2 += gl5.a.j(20, str23);
            }
            String str24 = this.A;
            return str24 != null ? iE2 + gl5.a.j(21, str24) : iE2;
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
        c96 c96Var = (c96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                c96Var.f396244d = aVar3.k(iIntValue);
                return 0;
            case 2:
                c96Var.f396245e = aVar3.k(iIntValue);
                return 0;
            case 3:
                c96Var.f396246f = aVar3.g(iIntValue);
                return 0;
            case 4:
                c96Var.f396247g = aVar3.k(iIntValue);
                return 0;
            case 5:
                c96Var.f396248h = aVar3.k(iIntValue);
                return 0;
            case 6:
                c96Var.f396249i = aVar3.k(iIntValue);
                return 0;
            case 7:
                c96Var.f396250m = aVar3.k(iIntValue);
                return 0;
            case 8:
                c96Var.f396251n = aVar3.k(iIntValue);
                return 0;
            case 9:
                c96Var.f396252o = aVar3.k(iIntValue);
                return 0;
            case 10:
                c96Var.f396253p = aVar3.k(iIntValue);
                return 0;
            case 11:
                c96Var.f396254q = aVar3.k(iIntValue);
                return 0;
            case 12:
                c96Var.f396255r = aVar3.g(iIntValue);
                return 0;
            case 13:
                c96Var.f396256s = aVar3.g(iIntValue);
                return 0;
            case 14:
                c96Var.f396257t = aVar3.g(iIntValue);
                return 0;
            case 15:
                c96Var.f396258u = aVar3.g(iIntValue);
                return 0;
            case 16:
                c96Var.f396259v = aVar3.g(iIntValue);
                return 0;
            case 17:
                c96Var.f396260w = aVar3.g(iIntValue);
                return 0;
            case 18:
                c96Var.f396261x = aVar3.g(iIntValue);
                return 0;
            case 19:
                c96Var.f396262y = aVar3.g(iIntValue);
                return 0;
            case 20:
                c96Var.f396263z = aVar3.k(iIntValue);
                return 0;
            case 21:
                c96Var.A = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f396244d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "patchId", str, false);
            eVar.d(jSONObject, "newApkPath", this.f396245e, false);
            eVar.d(jSONObject, "patchSize", Integer.valueOf(this.f396246f), false);
            eVar.d(jSONObject, "newApkMd5", this.f396247g, false);
            eVar.d(jSONObject, "oldApkMd5", this.f396248h, false);
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f396249i, false);
            eVar.d(jSONObject, "msg", this.f396250m, false);
            eVar.d(jSONObject, "okBtn", this.f396251n, false);
            eVar.d(jSONObject, "cancelBtn", this.f396252o, false);
            eVar.d(jSONObject, "cdnUrl", this.f396253p, false);
            eVar.d(jSONObject, "patchMd5", this.f396254q, false);
            eVar.d(jSONObject, AssistantStore.DownloadInfos.DownloadInfoColumns.VERSIONCODE, Integer.valueOf(this.f396255r), false);
            eVar.d(jSONObject, "updateClientVersion", Integer.valueOf(this.f396256s), false);
            eVar.d(jSONObject, "packageType", Integer.valueOf(this.f396257t), false);
            eVar.d(jSONObject, "isShowNotification", Integer.valueOf(this.f396258u), false);
            eVar.d(jSONObject, "isShowRedot", Integer.valueOf(this.f396259v), false);
            eVar.d(jSONObject, "isShowDialog", Integer.valueOf(this.f396260w), false);
            eVar.d(jSONObject, "showDialogMaxTimes", Integer.valueOf(this.f396261x), false);
            eVar.d(jSONObject, "showDialogIntervalTime", Integer.valueOf(this.f396262y), false);
            eVar.d(jSONObject, "downloadingTitle", this.f396263z, false);
            eVar.d(jSONObject, "downloadingMsg", this.A, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
