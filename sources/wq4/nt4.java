package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class nt4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405993d;

    /* renamed from: e, reason: collision with root package name */
    public sv3 f405994e;

    /* renamed from: f, reason: collision with root package name */
    public String f405995f;

    /* renamed from: g, reason: collision with root package name */
    public String f405996g;

    /* renamed from: h, reason: collision with root package name */
    public String f405997h;

    /* renamed from: i, reason: collision with root package name */
    public int f405998i;

    /* renamed from: m, reason: collision with root package name */
    public int f405999m;

    /* renamed from: n, reason: collision with root package name */
    public int f406000n;

    /* renamed from: o, reason: collision with root package name */
    public int f406001o;

    /* renamed from: p, reason: collision with root package name */
    public int f406002p;

    /* renamed from: q, reason: collision with root package name */
    public m00 f406003q;

    /* renamed from: r, reason: collision with root package name */
    public int f406004r;

    /* renamed from: s, reason: collision with root package name */
    public int f406005s;

    /* renamed from: t, reason: collision with root package name */
    public d10 f406006t;

    /* renamed from: w, reason: collision with root package name */
    public oj5 f406009w;

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f406007u = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public LinkedList f406008v = new LinkedList();

    /* renamed from: x, reason: collision with root package name */
    public LinkedList f406010x = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nt4)) {
            return false;
        }
        nt4 nt4Var = (nt4) fVar;
        return oy0.f.a(this.f405993d, nt4Var.f405993d) && oy0.f.a(this.f405994e, nt4Var.f405994e) && oy0.f.a(this.f405995f, nt4Var.f405995f) && oy0.f.a(this.f405996g, nt4Var.f405996g) && oy0.f.a(this.f405997h, nt4Var.f405997h) && oy0.f.a(Integer.valueOf(this.f405998i), Integer.valueOf(nt4Var.f405998i)) && oy0.f.a(Integer.valueOf(this.f405999m), Integer.valueOf(nt4Var.f405999m)) && oy0.f.a(Integer.valueOf(this.f406000n), Integer.valueOf(nt4Var.f406000n)) && oy0.f.a(Integer.valueOf(this.f406001o), Integer.valueOf(nt4Var.f406001o)) && oy0.f.a(Integer.valueOf(this.f406002p), Integer.valueOf(nt4Var.f406002p)) && oy0.f.a(this.f406003q, nt4Var.f406003q) && oy0.f.a(Integer.valueOf(this.f406004r), Integer.valueOf(nt4Var.f406004r)) && oy0.f.a(Integer.valueOf(this.f406005s), Integer.valueOf(nt4Var.f406005s)) && oy0.f.a(this.f406006t, nt4Var.f406006t) && oy0.f.a(this.f406007u, nt4Var.f406007u) && oy0.f.a(this.f406008v, nt4Var.f406008v) && oy0.f.a(this.f406009w, nt4Var.f406009w) && oy0.f.a(this.f406010x, nt4Var.f406010x);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406007u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405993d;
            if (str != null) {
                aVar.j(1, str);
            }
            sv3 sv3Var = this.f405994e;
            if (sv3Var != null) {
                aVar.i(2, sv3Var.computeSize());
                this.f405994e.writeFields(aVar);
            }
            String str2 = this.f405995f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f405996g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f405997h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f405998i);
            aVar.e(7, this.f405999m);
            aVar.e(8, this.f406000n);
            aVar.e(9, this.f406001o);
            aVar.e(10, this.f406002p);
            m00 m00Var = this.f406003q;
            if (m00Var != null) {
                aVar.i(11, m00Var.computeSize());
                this.f406003q.writeFields(aVar);
            }
            aVar.e(12, this.f406004r);
            aVar.e(13, this.f406005s);
            d10 d10Var = this.f406006t;
            if (d10Var != null) {
                aVar.i(14, d10Var.computeSize());
                this.f406006t.writeFields(aVar);
            }
            aVar.g(15, 8, linkedList);
            aVar.g(16, 8, this.f406008v);
            oj5 oj5Var = this.f406009w;
            if (oj5Var != null) {
                aVar.i(17, oj5Var.computeSize());
                this.f406009w.writeFields(aVar);
            }
            aVar.g(18, 8, this.f406010x);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f405993d;
            int iJ = str5 != null ? gl5.a.j(1, str5) + 0 : 0;
            sv3 sv3Var2 = this.f405994e;
            if (sv3Var2 != null) {
                iJ += gl5.a.i(2, sv3Var2.computeSize());
            }
            String str6 = this.f405995f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            String str7 = this.f405996g;
            if (str7 != null) {
                iJ += gl5.a.j(4, str7);
            }
            String str8 = this.f405997h;
            if (str8 != null) {
                iJ += gl5.a.j(5, str8);
            }
            int iE = iJ + gl5.a.e(6, this.f405998i) + gl5.a.e(7, this.f405999m) + gl5.a.e(8, this.f406000n) + gl5.a.e(9, this.f406001o) + gl5.a.e(10, this.f406002p);
            m00 m00Var2 = this.f406003q;
            if (m00Var2 != null) {
                iE += gl5.a.i(11, m00Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(12, this.f406004r) + gl5.a.e(13, this.f406005s);
            d10 d10Var2 = this.f406006t;
            if (d10Var2 != null) {
                iE2 += gl5.a.i(14, d10Var2.computeSize());
            }
            int iG = iE2 + gl5.a.g(15, 8, linkedList) + gl5.a.g(16, 8, this.f406008v);
            oj5 oj5Var2 = this.f406009w;
            if (oj5Var2 != null) {
                iG += gl5.a.i(17, oj5Var2.computeSize());
            }
            return iG + gl5.a.g(18, 8, this.f406010x);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f406008v.clear();
            this.f406010x.clear();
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
        nt4 nt4Var = (nt4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nt4Var.f405993d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    sv3 sv3Var3 = new sv3();
                    if (bArr2 != null && bArr2.length > 0) {
                        sv3Var3.parseFrom(bArr2);
                    }
                    nt4Var.f405994e = sv3Var3;
                }
                return 0;
            case 3:
                nt4Var.f405995f = aVar3.k(iIntValue);
                return 0;
            case 4:
                nt4Var.f405996g = aVar3.k(iIntValue);
                return 0;
            case 5:
                nt4Var.f405997h = aVar3.k(iIntValue);
                return 0;
            case 6:
                nt4Var.f405998i = aVar3.g(iIntValue);
                return 0;
            case 7:
                nt4Var.f405999m = aVar3.g(iIntValue);
                return 0;
            case 8:
                nt4Var.f406000n = aVar3.g(iIntValue);
                return 0;
            case 9:
                nt4Var.f406001o = aVar3.g(iIntValue);
                return 0;
            case 10:
                nt4Var.f406002p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    m00 m00Var3 = new m00();
                    if (bArr3 != null && bArr3.length > 0) {
                        m00Var3.parseFrom(bArr3);
                    }
                    nt4Var.f406003q = m00Var3;
                }
                return 0;
            case 12:
                nt4Var.f406004r = aVar3.g(iIntValue);
                return 0;
            case 13:
                nt4Var.f406005s = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    d10 d10Var3 = new d10();
                    if (bArr4 != null && bArr4.length > 0) {
                        d10Var3.parseFrom(bArr4);
                    }
                    nt4Var.f406006t = d10Var3;
                }
                return 0;
            case 15:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    t20 t20Var = new t20();
                    if (bArr5 != null && bArr5.length > 0) {
                        t20Var.parseFrom(bArr5);
                    }
                    nt4Var.f406007u.add(t20Var);
                }
                return 0;
            case 16:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    oj5 oj5Var3 = new oj5();
                    if (bArr6 != null && bArr6.length > 0) {
                        oj5Var3.parseFrom(bArr6);
                    }
                    nt4Var.f406008v.add(oj5Var3);
                }
                return 0;
            case 17:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    oj5 oj5Var4 = new oj5();
                    if (bArr7 != null && bArr7.length > 0) {
                        oj5Var4.parseFrom(bArr7);
                    }
                    nt4Var.f406009w = oj5Var4;
                }
                return 0;
            case 18:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    y46 y46Var = new y46();
                    if (bArr8 != null && bArr8.length > 0) {
                        y46Var.parseFrom(bArr8);
                    }
                    nt4Var.f406010x.add(y46Var);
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
            String str = this.f405993d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Query", str, false);
            eVar.d(jSONObject, "Location", this.f405994e, false);
            eVar.d(jSONObject, "SessionId", this.f405995f, false);
            eVar.d(jSONObject, "RequestId", this.f405996g, false);
            eVar.d(jSONObject, "Source", this.f405997h, false);
            eVar.d(jSONObject, "PardusSwitch", Integer.valueOf(this.f405998i), false);
            eVar.d(jSONObject, "H5Version", Integer.valueOf(this.f405999m), false);
            eVar.d(jSONObject, "DarkMode", Integer.valueOf(this.f406000n), false);
            eVar.d(jSONObject, "Scene", Integer.valueOf(this.f406001o), false);
            eVar.d(jSONObject, "BusinessType", Integer.valueOf(this.f406002p), false);
            eVar.d(jSONObject, "ChildMode", this.f406003q, false);
            eVar.d(jSONObject, "WebSearchH5Version", Integer.valueOf(this.f406004r), false);
            eVar.d(jSONObject, "ActionType", Integer.valueOf(this.f406005s), false);
            eVar.d(jSONObject, "ClickContext", this.f406006t, false);
            eVar.d(jSONObject, "ExtReqParams", this.f406007u, false);
            eVar.d(jSONObject, "SearchClickHistory", this.f406008v, false);
            eVar.d(jSONObject, "PrefixLocalClickInfo", this.f406009w, false);
            eVar.d(jSONObject, "SugPrefixSequence", this.f406010x, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
