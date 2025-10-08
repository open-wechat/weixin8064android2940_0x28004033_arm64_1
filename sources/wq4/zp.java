package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class zp extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f416281d;

    /* renamed from: e */
    public int f416282e;

    /* renamed from: f */
    public int f416283f;

    /* renamed from: g */
    public int f416284g;

    /* renamed from: h */
    public int f416285h;

    /* renamed from: m */
    public String f416287m;

    /* renamed from: n */
    public nh5 f416288n;

    /* renamed from: o */
    public int f416289o;

    /* renamed from: p */
    public int f416290p;

    /* renamed from: t */
    public int f416294t;

    /* renamed from: u */
    public int f416295u;

    /* renamed from: v */
    public int f416296v;

    /* renamed from: w */
    public nh5 f416297w;

    /* renamed from: i */
    public final LinkedList f416286i = new LinkedList();

    /* renamed from: q */
    public final LinkedList f416291q = new LinkedList();

    /* renamed from: r */
    public final LinkedList f416292r = new LinkedList();

    /* renamed from: s */
    public final LinkedList f416293s = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zp)) {
            return false;
        }
        zp zpVar = (zp) fVar;
        return oy0.f.a(Integer.valueOf(this.f416281d), Integer.valueOf(zpVar.f416281d)) && oy0.f.a(Integer.valueOf(this.f416282e), Integer.valueOf(zpVar.f416282e)) && oy0.f.a(Integer.valueOf(this.f416283f), Integer.valueOf(zpVar.f416283f)) && oy0.f.a(Integer.valueOf(this.f416284g), Integer.valueOf(zpVar.f416284g)) && oy0.f.a(Integer.valueOf(this.f416285h), Integer.valueOf(zpVar.f416285h)) && oy0.f.a(this.f416286i, zpVar.f416286i) && oy0.f.a(this.f416287m, zpVar.f416287m) && oy0.f.a(this.f416288n, zpVar.f416288n) && oy0.f.a(Integer.valueOf(this.f416289o), Integer.valueOf(zpVar.f416289o)) && oy0.f.a(Integer.valueOf(this.f416290p), Integer.valueOf(zpVar.f416290p)) && oy0.f.a(this.f416291q, zpVar.f416291q) && oy0.f.a(this.f416292r, zpVar.f416292r) && oy0.f.a(this.f416293s, zpVar.f416293s) && oy0.f.a(Integer.valueOf(this.f416294t), Integer.valueOf(zpVar.f416294t)) && oy0.f.a(Integer.valueOf(this.f416295u), Integer.valueOf(zpVar.f416295u)) && oy0.f.a(Integer.valueOf(this.f416296v), Integer.valueOf(zpVar.f416296v)) && oy0.f.a(this.f416297w, zpVar.f416297w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f416293s;
        LinkedList linkedList2 = this.f416292r;
        LinkedList linkedList3 = this.f416291q;
        LinkedList linkedList4 = this.f416286i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f416281d);
            aVar.e(2, this.f416282e);
            aVar.e(3, this.f416283f);
            aVar.e(4, this.f416284g);
            aVar.e(5, this.f416285h);
            aVar.g(6, 8, linkedList4);
            String str = this.f416287m;
            if (str != null) {
                aVar.j(7, str);
            }
            nh5 nh5Var = this.f416288n;
            if (nh5Var != null) {
                aVar.i(8, nh5Var.computeSize());
                this.f416288n.writeFields(aVar);
            }
            aVar.e(9, this.f416289o);
            aVar.e(10, this.f416290p);
            aVar.g(11, 8, linkedList3);
            aVar.g(12, 8, linkedList2);
            aVar.g(13, 8, linkedList);
            aVar.e(14, this.f416294t);
            aVar.e(15, this.f416295u);
            aVar.e(16, this.f416296v);
            nh5 nh5Var2 = this.f416297w;
            if (nh5Var2 != null) {
                aVar.i(17, nh5Var2.computeSize());
                this.f416297w.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f416281d) + 0 + gl5.a.e(2, this.f416282e) + gl5.a.e(3, this.f416283f) + gl5.a.e(4, this.f416284g) + gl5.a.e(5, this.f416285h) + gl5.a.g(6, 8, linkedList4);
            String str2 = this.f416287m;
            if (str2 != null) {
                iE += gl5.a.j(7, str2);
            }
            nh5 nh5Var3 = this.f416288n;
            if (nh5Var3 != null) {
                iE += gl5.a.i(8, nh5Var3.computeSize());
            }
            int iE2 = iE + gl5.a.e(9, this.f416289o) + gl5.a.e(10, this.f416290p) + gl5.a.g(11, 8, linkedList3) + gl5.a.g(12, 8, linkedList2) + gl5.a.g(13, 8, linkedList) + gl5.a.e(14, this.f416294t) + gl5.a.e(15, this.f416295u) + gl5.a.e(16, this.f416296v);
            nh5 nh5Var4 = this.f416297w;
            return nh5Var4 != null ? iE2 + gl5.a.i(17, nh5Var4.computeSize()) : iE2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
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
        zp zpVar = (zp) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zpVar.f416281d = aVar3.g(iIntValue);
                return 0;
            case 2:
                zpVar.f416282e = aVar3.g(iIntValue);
                return 0;
            case 3:
                zpVar.f416283f = aVar3.g(iIntValue);
                return 0;
            case 4:
                zpVar.f416284g = aVar3.g(iIntValue);
                return 0;
            case 5:
                zpVar.f416285h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    oh5 oh5Var = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var.b(bArr2);
                    }
                    zpVar.f416286i.add(oh5Var);
                }
                return 0;
            case 7:
                zpVar.f416287m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    nh5 nh5Var5 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var5.b(bArr3);
                    }
                    zpVar.f416288n = nh5Var5;
                }
                return 0;
            case 9:
                zpVar.f416289o = aVar3.g(iIntValue);
                return 0;
            case 10:
                zpVar.f416290p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    oh5 oh5Var2 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var2.b(bArr4);
                    }
                    zpVar.f416291q.add(oh5Var2);
                }
                return 0;
            case 12:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    aq aqVar = new aq();
                    if (bArr5 != null && bArr5.length > 0) {
                        aqVar.parseFrom(bArr5);
                    }
                    zpVar.f416292r.add(aqVar);
                }
                return 0;
            case 13:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    aq aqVar2 = new aq();
                    if (bArr6 != null && bArr6.length > 0) {
                        aqVar2.parseFrom(bArr6);
                    }
                    zpVar.f416293s.add(aqVar2);
                }
                return 0;
            case 14:
                zpVar.f416294t = aVar3.g(iIntValue);
                return 0;
            case 15:
                zpVar.f416295u = aVar3.g(iIntValue);
                return 0;
            case 16:
                zpVar.f416296v = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    nh5 nh5Var6 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var6.b(bArr7);
                    }
                    zpVar.f416297w = nh5Var6;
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
            Integer numValueOf = Integer.valueOf(this.f416281d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Ver", numValueOf, false);
            eVar.d(jSONObject, "Uin", Integer.valueOf(this.f416282e), false);
            eVar.d(jSONObject, "ExpireTime", Integer.valueOf(this.f416283f), false);
            eVar.d(jSONObject, "FrontID", Integer.valueOf(this.f416284g), false);
            eVar.d(jSONObject, "FrontIPCount", Integer.valueOf(this.f416285h), false);
            eVar.d(jSONObject, "FrontIPList", this.f416286i, false);
            eVar.d(jSONObject, "ZoneDomain", this.f416287m, false);
            eVar.d(jSONObject, "AuthKey", this.f416288n, false);
            eVar.d(jSONObject, "ZoneID", Integer.valueOf(this.f416289o), false);
            eVar.d(jSONObject, "ZoneIPCount", Integer.valueOf(this.f416290p), false);
            eVar.d(jSONObject, "ZoneIPList", this.f416291q, false);
            eVar.d(jSONObject, "FrontIPPortList", this.f416292r, false);
            eVar.d(jSONObject, "ZoneIPPortList", this.f416293s, false);
            eVar.d(jSONObject, "FrontIPPortCount", Integer.valueOf(this.f416294t), false);
            eVar.d(jSONObject, "ZoneIPPortCount", Integer.valueOf(this.f416295u), false);
            eVar.d(jSONObject, "FakeUin", Integer.valueOf(this.f416296v), false);
            eVar.d(jSONObject, "NewAuthKey", this.f416297w, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
