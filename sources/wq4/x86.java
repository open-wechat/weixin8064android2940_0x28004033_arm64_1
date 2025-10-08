package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class x86 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414101d;

    /* renamed from: e, reason: collision with root package name */
    public String f414102e;

    /* renamed from: f, reason: collision with root package name */
    public int f414103f;

    /* renamed from: g, reason: collision with root package name */
    public String f414104g;

    /* renamed from: h, reason: collision with root package name */
    public int f414105h;

    /* renamed from: i, reason: collision with root package name */
    public String f414106i;

    /* renamed from: m, reason: collision with root package name */
    public int f414107m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f414108n;

    /* renamed from: o, reason: collision with root package name */
    public du6 f414109o;

    /* renamed from: p, reason: collision with root package name */
    public long f414110p;

    /* renamed from: q, reason: collision with root package name */
    public int f414111q;

    /* renamed from: r, reason: collision with root package name */
    public y86 f414112r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x86)) {
            return false;
        }
        x86 x86Var = (x86) fVar;
        return oy0.f.a(this.f414101d, x86Var.f414101d) && oy0.f.a(this.f414102e, x86Var.f414102e) && oy0.f.a(Integer.valueOf(this.f414103f), Integer.valueOf(x86Var.f414103f)) && oy0.f.a(this.f414104g, x86Var.f414104g) && oy0.f.a(Integer.valueOf(this.f414105h), Integer.valueOf(x86Var.f414105h)) && oy0.f.a(this.f414106i, x86Var.f414106i) && oy0.f.a(Integer.valueOf(this.f414107m), Integer.valueOf(x86Var.f414107m)) && oy0.f.a(Boolean.valueOf(this.f414108n), Boolean.valueOf(x86Var.f414108n)) && oy0.f.a(this.f414109o, x86Var.f414109o) && oy0.f.a(Long.valueOf(this.f414110p), Long.valueOf(x86Var.f414110p)) && oy0.f.a(Integer.valueOf(this.f414111q), Integer.valueOf(x86Var.f414111q)) && oy0.f.a(this.f414112r, x86Var.f414112r);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00a4  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r4) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.x86.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414101d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f414102e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f414103f);
            String str3 = this.f414104g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f414105h);
            String str4 = this.f414106i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f414107m);
            aVar.a(8, this.f414108n);
            du6 du6Var = this.f414109o;
            if (du6Var != null) {
                aVar.i(9, du6Var.computeSize());
                this.f414109o.writeFields(aVar);
            }
            aVar.h(10, this.f414110p);
            aVar.e(11, this.f414111q);
            y86 y86Var = this.f414112r;
            if (y86Var != null) {
                aVar.i(12, y86Var.computeSize());
                this.f414112r.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f414101d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f414102e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f414103f);
            String str7 = this.f414104g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            int iE2 = iE + gl5.a.e(5, this.f414105h);
            String str8 = this.f414106i;
            if (str8 != null) {
                iE2 += gl5.a.j(6, str8);
            }
            int iE3 = iE2 + gl5.a.e(7, this.f414107m) + gl5.a.a(8, this.f414108n);
            du6 du6Var2 = this.f414109o;
            if (du6Var2 != null) {
                iE3 += gl5.a.i(9, du6Var2.computeSize());
            }
            int iH = iE3 + gl5.a.h(10, this.f414110p) + gl5.a.e(11, this.f414111q);
            y86 y86Var2 = this.f414112r;
            return y86Var2 != null ? iH + gl5.a.i(12, y86Var2.computeSize()) : iH;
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
        x86 x86Var = (x86) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                x86Var.f414101d = aVar3.k(iIntValue);
                return 0;
            case 2:
                x86Var.f414102e = aVar3.k(iIntValue);
                return 0;
            case 3:
                x86Var.f414103f = aVar3.g(iIntValue);
                return 0;
            case 4:
                x86Var.f414104g = aVar3.k(iIntValue);
                return 0;
            case 5:
                x86Var.f414105h = aVar3.g(iIntValue);
                return 0;
            case 6:
                x86Var.f414106i = aVar3.k(iIntValue);
                return 0;
            case 7:
                x86Var.f414107m = aVar3.g(iIntValue);
                return 0;
            case 8:
                x86Var.f414108n = aVar3.c(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    du6 du6Var3 = new du6();
                    if (bArr != null && bArr.length > 0) {
                        du6Var3.parseFrom(bArr);
                    }
                    x86Var.f414109o = du6Var3;
                }
                return 0;
            case 10:
                x86Var.f414110p = aVar3.i(iIntValue);
                return 0;
            case 11:
                x86Var.f414111q = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    y86 y86Var3 = new y86();
                    if (bArr2 != null && bArr2.length > 0) {
                        y86Var3.parseFrom(bArr2);
                    }
                    x86Var.f414112r = y86Var3;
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
            String str = this.f414101d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "bizusername", str, true);
            eVar.d(jSONObject, "logo_url", this.f414102e, true);
            eVar.d(jSONObject, "weight", Integer.valueOf(this.f414103f), true);
            eVar.d(jSONObject, "finder_feed_export_id", this.f414104g, true);
            eVar.d(jSONObject, "refresh_interval", Integer.valueOf(this.f414105h), true);
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f414106i, true);
            eVar.d(jSONObject, "live_scene", Integer.valueOf(this.f414107m), true);
            eVar.d(jSONObject, "use_weapp", Boolean.valueOf(this.f414108n), true);
            eVar.d(jSONObject, "weapp_data", this.f414109o, true);
            eVar.d(jSONObject, "finder_green_dot_time_stamp", Long.valueOf(this.f414110p), true);
            eVar.d(jSONObject, "flag", Integer.valueOf(this.f414111q), true);
            eVar.d(jSONObject, "finder_info", this.f414112r, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
