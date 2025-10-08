package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class vt2 extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;

    /* renamed from: d, reason: collision with root package name */
    public String f412819d;

    /* renamed from: e, reason: collision with root package name */
    public int f412820e;

    /* renamed from: f, reason: collision with root package name */
    public int f412821f;

    /* renamed from: g, reason: collision with root package name */
    public int f412822g;

    /* renamed from: h, reason: collision with root package name */
    public int f412823h;

    /* renamed from: i, reason: collision with root package name */
    public ql6 f412824i;

    /* renamed from: m, reason: collision with root package name */
    public String f412825m;

    /* renamed from: n, reason: collision with root package name */
    public ul5 f412826n;

    /* renamed from: o, reason: collision with root package name */
    public int f412827o;

    /* renamed from: p, reason: collision with root package name */
    public long f412828p;

    /* renamed from: q, reason: collision with root package name */
    public int f412829q;

    /* renamed from: r, reason: collision with root package name */
    public int f412830r;

    /* renamed from: s, reason: collision with root package name */
    public String f412831s;

    /* renamed from: t, reason: collision with root package name */
    public String f412832t;

    /* renamed from: u, reason: collision with root package name */
    public String f412833u;

    /* renamed from: v, reason: collision with root package name */
    public int f412834v;

    /* renamed from: w, reason: collision with root package name */
    public za6 f412835w;

    /* renamed from: x, reason: collision with root package name */
    public v76 f412836x;

    /* renamed from: y, reason: collision with root package name */
    public int f412837y;

    /* renamed from: z, reason: collision with root package name */
    public int f412838z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vt2)) {
            return false;
        }
        vt2 vt2Var = (vt2) fVar;
        return oy0.f.a(this.f412819d, vt2Var.f412819d) && oy0.f.a(Integer.valueOf(this.f412820e), Integer.valueOf(vt2Var.f412820e)) && oy0.f.a(Integer.valueOf(this.f412821f), Integer.valueOf(vt2Var.f412821f)) && oy0.f.a(Integer.valueOf(this.f412822g), Integer.valueOf(vt2Var.f412822g)) && oy0.f.a(Integer.valueOf(this.f412823h), Integer.valueOf(vt2Var.f412823h)) && oy0.f.a(this.f412824i, vt2Var.f412824i) && oy0.f.a(this.f412825m, vt2Var.f412825m) && oy0.f.a(this.f412826n, vt2Var.f412826n) && oy0.f.a(Integer.valueOf(this.f412827o), Integer.valueOf(vt2Var.f412827o)) && oy0.f.a(Long.valueOf(this.f412828p), Long.valueOf(vt2Var.f412828p)) && oy0.f.a(Integer.valueOf(this.f412829q), Integer.valueOf(vt2Var.f412829q)) && oy0.f.a(Integer.valueOf(this.f412830r), Integer.valueOf(vt2Var.f412830r)) && oy0.f.a(this.f412831s, vt2Var.f412831s) && oy0.f.a(this.f412832t, vt2Var.f412832t) && oy0.f.a(this.f412833u, vt2Var.f412833u) && oy0.f.a(Integer.valueOf(this.f412834v), Integer.valueOf(vt2Var.f412834v)) && oy0.f.a(this.f412835w, vt2Var.f412835w) && oy0.f.a(this.f412836x, vt2Var.f412836x) && oy0.f.a(Integer.valueOf(this.f412837y), Integer.valueOf(vt2Var.f412837y)) && oy0.f.a(Integer.valueOf(this.f412838z), Integer.valueOf(vt2Var.f412838z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(vt2Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(vt2Var.B));
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0120  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r4) {
        /*
            Method dump skipped, instructions count: 770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.vt2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412819d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f412820e);
            aVar.e(3, this.f412821f);
            aVar.e(4, this.f412822g);
            aVar.e(5, this.f412823h);
            ql6 ql6Var = this.f412824i;
            if (ql6Var != null) {
                aVar.i(6, ql6Var.computeSize());
                this.f412824i.writeFields(aVar);
            }
            String str2 = this.f412825m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            ul5 ul5Var = this.f412826n;
            if (ul5Var != null) {
                aVar.i(8, ul5Var.computeSize());
                this.f412826n.writeFields(aVar);
            }
            aVar.e(10, this.f412827o);
            aVar.h(11, this.f412828p);
            aVar.e(12, this.f412829q);
            aVar.e(13, this.f412830r);
            String str3 = this.f412831s;
            if (str3 != null) {
                aVar.j(14, str3);
            }
            String str4 = this.f412832t;
            if (str4 != null) {
                aVar.j(15, str4);
            }
            String str5 = this.f412833u;
            if (str5 != null) {
                aVar.j(16, str5);
            }
            aVar.e(17, this.f412834v);
            za6 za6Var = this.f412835w;
            if (za6Var != null) {
                aVar.i(18, za6Var.computeSize());
                this.f412835w.writeFields(aVar);
            }
            v76 v76Var = this.f412836x;
            if (v76Var != null) {
                aVar.i(19, v76Var.computeSize());
                this.f412836x.writeFields(aVar);
            }
            aVar.e(20, this.f412837y);
            aVar.e(21, this.f412838z);
            aVar.e(22, this.A);
            aVar.e(23, this.B);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f412819d;
            int iJ = (str6 != null ? gl5.a.j(1, str6) + 0 : 0) + gl5.a.e(2, this.f412820e) + gl5.a.e(3, this.f412821f) + gl5.a.e(4, this.f412822g) + gl5.a.e(5, this.f412823h);
            ql6 ql6Var2 = this.f412824i;
            if (ql6Var2 != null) {
                iJ += gl5.a.i(6, ql6Var2.computeSize());
            }
            String str7 = this.f412825m;
            if (str7 != null) {
                iJ += gl5.a.j(7, str7);
            }
            ul5 ul5Var2 = this.f412826n;
            if (ul5Var2 != null) {
                iJ += gl5.a.i(8, ul5Var2.computeSize());
            }
            int iE = iJ + gl5.a.e(10, this.f412827o) + gl5.a.h(11, this.f412828p) + gl5.a.e(12, this.f412829q) + gl5.a.e(13, this.f412830r);
            String str8 = this.f412831s;
            if (str8 != null) {
                iE += gl5.a.j(14, str8);
            }
            String str9 = this.f412832t;
            if (str9 != null) {
                iE += gl5.a.j(15, str9);
            }
            String str10 = this.f412833u;
            if (str10 != null) {
                iE += gl5.a.j(16, str10);
            }
            int iE2 = iE + gl5.a.e(17, this.f412834v);
            za6 za6Var2 = this.f412835w;
            if (za6Var2 != null) {
                iE2 += gl5.a.i(18, za6Var2.computeSize());
            }
            v76 v76Var2 = this.f412836x;
            if (v76Var2 != null) {
                iE2 += gl5.a.i(19, v76Var2.computeSize());
            }
            return iE2 + gl5.a.e(20, this.f412837y) + gl5.a.e(21, this.f412838z) + gl5.a.e(22, this.A) + gl5.a.e(23, this.B);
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
        vt2 vt2Var = (vt2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vt2Var.f412819d = aVar3.k(iIntValue);
                return 0;
            case 2:
                vt2Var.f412820e = aVar3.g(iIntValue);
                return 0;
            case 3:
                vt2Var.f412821f = aVar3.g(iIntValue);
                return 0;
            case 4:
                vt2Var.f412822g = aVar3.g(iIntValue);
                return 0;
            case 5:
                vt2Var.f412823h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ql6 ql6Var3 = new ql6();
                    if (bArr != null && bArr.length > 0) {
                        ql6Var3.parseFrom(bArr);
                    }
                    vt2Var.f412824i = ql6Var3;
                }
                return 0;
            case 7:
                vt2Var.f412825m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    ul5 ul5Var3 = new ul5();
                    if (bArr2 != null && bArr2.length > 0) {
                        ul5Var3.parseFrom(bArr2);
                    }
                    vt2Var.f412826n = ul5Var3;
                }
                return 0;
            case 9:
            default:
                return -1;
            case 10:
                vt2Var.f412827o = aVar3.g(iIntValue);
                return 0;
            case 11:
                vt2Var.f412828p = aVar3.i(iIntValue);
                return 0;
            case 12:
                vt2Var.f412829q = aVar3.g(iIntValue);
                return 0;
            case 13:
                vt2Var.f412830r = aVar3.g(iIntValue);
                return 0;
            case 14:
                vt2Var.f412831s = aVar3.k(iIntValue);
                return 0;
            case 15:
                vt2Var.f412832t = aVar3.k(iIntValue);
                return 0;
            case 16:
                vt2Var.f412833u = aVar3.k(iIntValue);
                return 0;
            case 17:
                vt2Var.f412834v = aVar3.g(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    za6 za6Var3 = new za6();
                    if (bArr3 != null && bArr3.length > 0) {
                        za6Var3.parseFrom(bArr3);
                    }
                    vt2Var.f412835w = za6Var3;
                }
                return 0;
            case 19:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    v76 v76Var3 = new v76();
                    if (bArr4 != null && bArr4.length > 0) {
                        v76Var3.parseFrom(bArr4);
                    }
                    vt2Var.f412836x = v76Var3;
                }
                return 0;
            case 20:
                vt2Var.f412837y = aVar3.g(iIntValue);
                return 0;
            case 21:
                vt2Var.f412838z = aVar3.g(iIntValue);
                return 0;
            case 22:
                vt2Var.A = aVar3.g(iIntValue);
                return 0;
            case 23:
                vt2Var.B = aVar3.g(iIntValue);
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f412819d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, gl.d4.COL_ID, str, false);
            eVar.d(jSONObject, "type", Integer.valueOf(this.f412820e), false);
            eVar.d(jSONObject, "sdk_version", Integer.valueOf(this.f412821f), false);
            eVar.d(jSONObject, "usage_count", Integer.valueOf(this.f412822g), false);
            eVar.d(jSONObject, "entrance_source", Integer.valueOf(this.f412823h), false);
            eVar.d(jSONObject, "version_info", this.f412824i, false);
            eVar.d(jSONObject, "music_id", this.f412825m, false);
            eVar.d(jSONObject, "audit_info", this.f412826n, false);
            eVar.d(jSONObject, "camera_position", Integer.valueOf(this.f412827o), false);
            eVar.d(jSONObject, "tmpl_topic_id", Long.valueOf(this.f412828p), false);
            eVar.d(jSONObject, "original_sound_switch", Integer.valueOf(this.f412829q), false);
            eVar.d(jSONObject, "client_camera_position", Integer.valueOf(this.f412830r), false);
            eVar.d(jSONObject, "event_creator_nickname", this.f412831s, false);
            eVar.d(jSONObject, "event_name", this.f412832t, false);
            eVar.d(jSONObject, "follow_object_id", this.f412833u, false);
            eVar.d(jSONObject, "follow_object_check_box", Integer.valueOf(this.f412834v), false);
            eVar.d(jSONObject, "traits_info", this.f412835w, false);
            eVar.d(jSONObject, "music_info", this.f412836x, false);
            eVar.d(jSONObject, "defective_type", Integer.valueOf(this.f412837y), false);
            eVar.d(jSONObject, "is_recommend", Integer.valueOf(this.f412838z), false);
            eVar.d(jSONObject, "non_ugc_identify_result", Integer.valueOf(this.A), false);
            eVar.d(jSONObject, "video_source", Integer.valueOf(this.B), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
